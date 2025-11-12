package com.example.anagramchecker

object AnagramUtils {

    /**
     * Normalize text by:
     * - removing spaces and punctuation
     * - using canonical lowercased form
     * - collapsing Unicode combining marks (basic)
     */
    fun normalize(s: String): String {
        // Remove non-letter/digit characters, lowercase. Keep Unicode letters/digits.
        val filtered = s
            .toLowerCase()
            .replace(Regex("[^\\p{L}\\p{Nd}]"), "")
        return filtered
    }

    /**
     * Simple check using character frequency map.
     * Returns true if a and b are anagrams (after normalization).
     */
    fun areAnagrams(a: String, b: String): Boolean {
        val na = normalize(a)
        val nb = normalize(b)
        if (na.isEmpty() && nb.isEmpty()) return true
        if (na.length != nb.length) return false

        val freq = IntArray(256) // fallback for common ASCII. Use map for full Unicode.
        val freqMap = mutableMapOf<Char, Int>()

        // For robust Unicode we use map
        for (c in na) freqMap[c] = freqMap.getOrDefault(c, 0) + 1
        for (c in nb) {
            val count = freqMap.getOrDefault(c, 0)
            if (count == 0) return false
            freqMap[c] = count - 1
        }
        return freqMap.values.all { it == 0 }
    }
}
