package com.example.suitmediamobileinterntest

object PalindromeChecker {
    fun isPalindrome(input: String): Boolean {
        // mengubah input menjadi huruf kecil dan menghilangkan spasi dan/atau tanda baca
        val normalized = input.lowercase().replace("[^a-z0-9]".toRegex(), "")

        if (normalized.isEmpty()) return false

        // membandingkan input yang sudah dinormalisasi dengan kebalikannya
        return normalized == normalized.reversed()
    }
}