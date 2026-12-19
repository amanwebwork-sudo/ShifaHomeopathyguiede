package com.example

import com.example.data.model.BodySystem
import com.example.data.model.ClassicalSource
import com.example.data.model.MmpVolume
import com.example.data.model.RemedyOrigin
import com.example.data.repository.HomeopathyRepository
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class HomeopathyRepositoryTest {

    @Test
    fun catalogHas162UniqueRemediesAcrossAllClassicalSources() {
        val all = HomeopathyRepository.allRemedies
        assertEquals(162, all.size)
        assertEquals(all.size, all.map { it.id }.distinct().size)

        assertEquals(67, HomeopathyRepository.materiaMedicaPuraRemedies.size)
        assertEquals(30, HomeopathyRepository.chronicDiseasesList.size)
        assertEquals(48, HomeopathyRepository.boerickeAllenList.size)
        assertEquals(12, HomeopathyRepository.tissueSalts.size)

        val volumesCovered = HomeopathyRepository.materiaMedicaPuraRemedies
            .mapNotNull { it.mmpVolume }
            .toSet()
        assertEquals(MmpVolume.entries.toSet(), volumesCovered)
    }

    @Test
    fun romanUrduAndUrduScriptSearchFindRelevantRemedies() {
        val feverMatches = HomeopathyRepository.searchRemedies("bukhar")
        assertTrue(feverMatches.any { it.id == "aconite" })
        assertTrue(feverMatches.any { it.id == "belladonna" })

        val urduFeverMatches = HomeopathyRepository.searchRemedies("بخار")
        assertTrue(urduFeverMatches.any { it.id == "aconite" })
        assertTrue(urduFeverMatches.any { it.id == "belladonna" })

        val injuryMatches = HomeopathyRepository.searchRemedies("chot")
        assertTrue(injuryMatches.any { it.id == "arnica" })
    }

    @Test
    fun mmpVolumeFilterReturnsVolumeRemedies() {
        val vol4 = HomeopathyRepository.searchRemedies(
            query = "",
            mmpOnly = true,
            mmpVolumeFilter = MmpVolume.VOL_4
        )
        assertTrue(vol4.isNotEmpty())
        assertTrue(vol4.all { it.mmpVolume == MmpVolume.VOL_4 })
    }

    @Test
    fun classicalSourceFilterReturnsEachCollection() {
        val chronic = HomeopathyRepository.searchRemedies(
            query = "",
            sourceFilter = ClassicalSource.CHRONIC_DISEASES
        )
        assertEquals(30, chronic.size)
        assertTrue(chronic.all { it.effectiveSource == ClassicalSource.CHRONIC_DISEASES })

        val boericke = HomeopathyRepository.searchRemedies(
            query = "",
            sourceFilter = ClassicalSource.BOERICKE_ALLEN
        )
        assertEquals(48, boericke.size)
        assertTrue(boericke.all { it.effectiveSource == ClassicalSource.BOERICKE_ALLEN })
    }

    @Test
    fun repertoryCoversAllBodySystemsAndValidRemedyIds() {
        val systemsCovered = HomeopathyRepository.repertory.map { it.system }.toSet()
        assertEquals(BodySystem.entries.toSet(), systemsCovered)

        HomeopathyRepository.repertory.forEach { entry ->
            entry.matches.forEach { match ->
                assertNotNull(
                    "Missing remedy ${match.remedyId} in repertory ${entry.id}",
                    HomeopathyRepository.getRemedyById(match.remedyId)
                )
            }
        }
    }

    @Test
    fun originFilterFiltersTissueSalts() {
        val salts = HomeopathyRepository.searchRemedies("", originFilter = RemedyOrigin.TISSUE_SALT)
        assertEquals(12, salts.size)
    }
}
