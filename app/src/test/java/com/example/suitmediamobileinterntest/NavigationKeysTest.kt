package com.example.suitmediamobileinterntest

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class NavigationKeysTest {

    @Test
    fun `second activity extra keys are non blank and distinct`() {
        assertTrue(SecondActivity.EXTRA_NAME.isNotBlank())
        assertTrue(SecondActivity.EXTRA_SELECTED_USER_NAME.isNotBlank())
        assertEquals("extra_name", SecondActivity.EXTRA_NAME)
        assertEquals("extra_selected_user_name", SecondActivity.EXTRA_SELECTED_USER_NAME)
    }
}