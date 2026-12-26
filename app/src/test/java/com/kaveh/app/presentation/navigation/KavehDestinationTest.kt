package com.kaveh.app.presentation.navigation

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Test

class KavehDestinationTest {

    @Test
    fun bottomTabs_containsAllFiveMainDestinations_andNoneAreNull() {
        val bottomTabs = KavehDestination.bottomTabs

        assertEquals(5, bottomTabs.size)
        bottomTabs.forEach { tab ->
            assertNotNull(tab)
            assertNotNull(tab.route)
        }
    }
}
