package com.example.data.repository

import com.example.data.model.AilmentRepertoryEntry
import com.example.data.model.BodySystem
import com.example.data.model.ClassicalSource
import com.example.data.model.FirstAidScenario
import com.example.data.model.HomeopathyRemedy
import com.example.data.model.MmpVolume
import com.example.data.model.PotencyGuideItem
import com.example.data.model.RemedyOrigin

object HomeopathyRepository {
    val allRemedies: List<HomeopathyRemedy> = (
        polychrestRemedies +
            mmpVol1To3Remedies +
            mmpVol4To6Remedies +
            chronicDiseasesRemedies +
            boerickeAllenRemedies +
            additionalAndTissueSaltRemedies
        ).sortedBy { it.name }

    val materiaMedicaPuraRemedies: List<HomeopathyRemedy> =
        allRemedies.filter { it.mmpVolume != null }

    val chronicDiseasesList: List<HomeopathyRemedy> =
        allRemedies.filter { it.effectiveSource == ClassicalSource.CHRONIC_DISEASES }

    val boerickeAllenList: List<HomeopathyRemedy> =
        allRemedies.filter { it.effectiveSource == ClassicalSource.BOERICKE_ALLEN }

    val repertory: List<AilmentRepertoryEntry> = repertoryEntries

    val potencyGuide: List<PotencyGuideItem> = potencyGuideItems

    val firstAidList: List<FirstAidScenario> = firstAidScenarios

    val tissueSalts: List<HomeopathyRemedy> = allRemedies
        .filter { it.isTissueSalt }
        .sortedBy { it.tissueSaltNumber?.removePrefix("#")?.toIntOrNull() ?: 99 }

    val firstAidRemedies: List<HomeopathyRemedy> = allRemedies.filter { it.isFirstAid }

    fun getRemedyById(id: String): HomeopathyRemedy? = allRemedies.find { it.id == id }

    fun searchRemedies(
        query: String,
        originFilter: RemedyOrigin? = null,
        systemFilter: BodySystem? = null,
        mmpOnly: Boolean = false,
        mmpVolumeFilter: MmpVolume? = null,
        sourceFilter: ClassicalSource? = null
    ): List<HomeopathyRemedy> {
        val q = query.trim().lowercase()
        return allRemedies.filter { remedy ->
            val matchesOrigin = originFilter == null || remedy.origin == originFilter
            val matchesSystem = systemFilter == null || systemFilter in remedy.systems
            val matchesMmp = !mmpOnly || remedy.mmpVolume != null
            val matchesVol = mmpVolumeFilter == null || remedy.mmpVolume == mmpVolumeFilter
            val matchesSource = sourceFilter == null || remedy.effectiveSource == sourceFilter
            val matchesQuery = if (q.isEmpty()) {
                true
            } else {
                remedy.name.lowercase().contains(q) ||
                    remedy.nameUrduScript.contains(q) ||
                    remedy.commonName.lowercase().contains(q) ||
                    remedy.latinName.lowercase().contains(q) ||
                    remedy.romanUrduSummary.lowercase().contains(q) ||
                    remedy.keynoteEn.lowercase().contains(q) ||
                    remedy.keynoteUrdu.lowercase().contains(q) ||
                    remedy.keynoteUrduScript.contains(q) ||
                    remedy.primarySymptomsEn.any { it.lowercase().contains(q) } ||
                    remedy.primarySymptomsUrdu.any { it.lowercase().contains(q) } ||
                    remedy.searchKeywords.any { it.lowercase().contains(q) }
            }
            matchesOrigin && matchesSystem && matchesMmp && matchesVol && matchesSource && matchesQuery
        }
    }

    fun searchRepertory(query: String, systemFilter: BodySystem? = null): List<AilmentRepertoryEntry> {
        val q = query.trim().lowercase()
        return repertory.filter { entry ->
            val matchesSystem = systemFilter == null || entry.system == systemFilter
            val matchesQuery = if (q.isEmpty()) {
                true
            } else {
                entry.titleEn.lowercase().contains(q) ||
                    entry.titleUrdu.lowercase().contains(q) ||
                    entry.titleUrduScript.contains(q) ||
                    entry.summaryEn.lowercase().contains(q) ||
                    entry.summaryUrdu.lowercase().contains(q) ||
                    entry.matches.any { match ->
                        match.indicationEn.lowercase().contains(q) ||
                            match.indicationUrdu.lowercase().contains(q) ||
                            (getRemedyById(match.remedyId)?.name?.lowercase()?.contains(q) == true)
                    }
            }
            matchesSystem && matchesQuery
        }
    }
}
