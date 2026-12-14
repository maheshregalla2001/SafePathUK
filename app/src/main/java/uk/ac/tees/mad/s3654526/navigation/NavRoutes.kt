package uk.ac.tees.mad.s3654526.navigation

object NavRoutes {
    const val SPLASH = "splash"
    const val HOME = "home"
    const val AREA_DETAIL = "area?placeId={placeId}"
    const val ABOUT = "about"
    const val SAVED = "saved"

    fun area(placeId: Long = 0) = "area?placeId=$placeId"
}
