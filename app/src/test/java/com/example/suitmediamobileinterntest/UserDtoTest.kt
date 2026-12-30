package com.example.suitmediamobileinterntest

import org.junit.Assert.assertEquals
import org.junit.Test

class UserDtoTest {

    @Test
    fun `fullName combines first and last name`() {
        val user = UserDto(
            id = 7,
            email = "michael.lawson@reqres.in",
            firstName = "Michael",
            lastName = "Lawson",
            avatar = "https://reqres.in/img/faces/7-image.jpg"
        )

        assertEquals("Michael Lawson", user.fullName)
    }

    @Test
    fun `fullName trims extra leading and trailing spaces`() {
        val user = UserDto(
            id = 8,
            email = "lindsay.ferguson@reqres.in",
            firstName = "  Lindsay ",
            lastName = " Ferguson  ",
            avatar = "https://reqres.in/img/faces/8-image.jpg"
        )

        assertEquals("Lindsay   Ferguson", user.fullName)
        assertEquals("Lindsay Ferguson", user.fullName.replace(Regex("\\s+"), " "))
    }

    @Test
    fun `fullName handles blank last name`() {
        val user = UserDto(
            id = 9,
            email = "tobias@reqres.in",
            firstName = "Tobias",
            lastName = "",
            avatar = ""
        )

        assertEquals("Tobias", user.fullName)
    }
}