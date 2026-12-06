package com.example.ui.navigation

object Routes {
    const val HOME = "home"
    const val HAHNEMANN_MMP = "hahnemann_mmp"
    const val MATERIA_MEDICA = "materia_medica"
    const val REPERTORY = "repertory"
    const val POTENCY_GUIDE = "potency_guide"
    const val FIRST_AID = "first_aid"
    const val TISSUE_SALTS = "tissue_salts"
    const val FAVORITES = "favorites"
    const val DISCLAIMER = "disclaimer"
    const val REMEDY_DETAIL = "remedy/{remedyId}"

    fun remedyDetail(remedyId: String): String = "remedy/$remedyId"
}
