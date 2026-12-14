package uk.ac.tees.mad.s3654526

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import uk.ac.tees.mad.s3654526.data.CachedCrime
import uk.ac.tees.mad.s3654526.data.cleanPostcode
import uk.ac.tees.mad.s3654526.data.countByType
import uk.ac.tees.mad.s3654526.data.isPostcode
import uk.ac.tees.mad.s3654526.data.niceName

class CrimeRulesTest {

    private fun crime(category: String) =
        CachedCrime(postcode = "TS13BA", category = category, street = "Albert Road", month = "2026-10")

    @Test
    fun cleanPostcode_removesSpacesAndUppercases() {
        assertEquals("TS13BA", cleanPostcode(" ts1 3ba "))
    }

    @Test
    fun isPostcode_acceptsRealShapes() {
        assertTrue(isPostcode("TS13BA"))
        assertTrue(isPostcode("M11AE"))
        assertTrue(isPostcode("SW1A1AA"))
    }

    @Test
    fun isPostcode_rejectsWrongShapes() {
        assertFalse(isPostcode(""))
        assertFalse(isPostcode("ZZ99"))
        assertFalse(isPostcode("12345"))
        assertFalse(isPostcode("TS1 3BA; DROP TABLE"))
    }

    @Test
    fun countByType_putsBiggestFirst() {
        val crimes = listOf(crime("burglary"), crime("drugs"), crime("drugs"))
        assertEquals(listOf("drugs" to 2, "burglary" to 1), countByType(crimes))
    }

    @Test
    fun countByType_emptyListGivesEmptyList() {
        assertTrue(countByType(emptyList()).isEmpty())
    }

    @Test
    fun niceName_makesCategoryReadable() {
        assertEquals("Anti social behaviour", niceName("anti-social-behaviour"))
    }
}
