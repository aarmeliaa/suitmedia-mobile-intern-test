package com.example.suitmediamobileinterntest

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class PalindromeCheckerTest {

    @Test
    fun `valid palindromes from brief return true`() {
        assertTrue(PalindromeChecker.isPalindrome("kasur rusak"))
        assertTrue(PalindromeChecker.isPalindrome("step on no pets"))
        assertTrue(PalindromeChecker.isPalindrome("put it up"))
    }

    @Test
    fun `non palindrome returns false`() {
        assertFalse(PalindromeChecker.isPalindrome("suitmedia"))
        assertFalse(PalindromeChecker.isPalindrome("android kotlin"))
    }

    @Test
    fun `mixed case and punctuation are handled`() {
        assertTrue(PalindromeChecker.isPalindrome("A man, a plan, a canal: Panama"))
        assertFalse(PalindromeChecker.isPalindrome(""))
        assertFalse(PalindromeChecker.isPalindrome("   "))
    }
}