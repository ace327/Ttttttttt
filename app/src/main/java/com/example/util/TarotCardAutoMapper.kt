package com.example.util

import android.content.Context
import android.net.Uri
import android.provider.OpenableColumns

data class CardImageMatchInput(
    val uriString: String,
    val fileName: String,
    val fullPath: String
)

object TarotCardAutoMapper {

    fun getFileNameAndPathFromUri(context: Context, uri: Uri): CardImageMatchInput {
        var fileName = ""
        var fullPath = uri.toString()

        if (uri.scheme == "content") {
            try {
                context.contentResolver.query(uri, null, null, null, null)?.use { cursor ->
                    val nameIndex = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME)
                    if (nameIndex != -1 && cursor.moveToFirst()) {
                        fileName = cursor.getString(nameIndex) ?: ""
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        if (fileName.isBlank()) {
            fileName = uri.lastPathSegment ?: uri.toString()
        }

        val decodedPath = Uri.decode(uri.toString()).lowercase()

        return CardImageMatchInput(
            uriString = uri.toString(),
            fileName = fileName,
            fullPath = decodedPath
        )
    }

    /**
     * Matches a list of inputs (files/URIs) to the 78 standard Tarot card names.
     * Returns Map<CardName, UriString>
     */
    fun autoMapCards(inputs: List<CardImageMatchInput>): Map<String, String> {
        val resultMap = mutableMapOf<String, String>()

        for (input in inputs) {
            val matchedCardName = findMatchingCardName(input)
            if (matchedCardName != null) {
                resultMap[matchedCardName] = input.uriString
            }
        }

        return resultMap
    }

    fun findMatchingCardName(input: CardImageMatchInput): String? {
        val fn = input.fileName.lowercase().trim()
        val path = input.fullPath.lowercase().trim()
        val combined = "$path/$fn"

        // Strip extension (.png, .jpg, .jpeg, .webp)
        val cleanName = if (fn.contains(".")) fn.substringBeforeLast(".") else fn

        // 1. Identify Suit / Category keywords from path/filename
        val isMajor = combined.contains("major") || combined.contains("trumps") || combined.contains("arcana")
        val isPentacles = combined.contains("disk") || combined.contains("pentacle") || combined.contains("coin") || combined.contains("denier")
        val isCups = combined.contains("cup") || combined.contains("chalice") || combined.contains("coupe")
        val isSwords = combined.contains("sword") || combined.contains("epee") || combined.contains("espada")
        val isWands = combined.contains("wand") || combined.contains("baton") || combined.contains("staff") || combined.contains("stave") || combined.contains("rod")

        // 2. If Major Arcana folder
        if (isMajor) {
            val majorMatch = matchMajorArcana(cleanName)
            if (majorMatch != null) return majorMatch
        }

        // 3. Minor Arcana Suits by folder keyword
        if (isPentacles) {
            val match = matchMinorRank(cleanName, "Pentacles")
            if (match != null) return match
        }
        if (isCups) {
            val match = matchMinorRank(cleanName, "Cups")
            if (match != null) return match
        }
        if (isSwords) {
            val match = matchMinorRank(cleanName, "Swords")
            if (match != null) return match
        }
        if (isWands) {
            val match = matchMinorRank(cleanName, "Wands")
            if (match != null) return match
        }

        // 4. Fallback: Check if major arcana matches without explicit folder
        val majorFallback = matchMajorArcana(cleanName)
        if (majorFallback != null) return majorFallback

        // 5. Fallback: Search for suit in filename itself
        val suitInName = when {
            fn.contains("pentacle") || fn.contains("disk") || fn.contains("coin") -> "Pentacles"
            fn.contains("cup") -> "Cups"
            fn.contains("sword") -> "Swords"
            fn.contains("wand") || fn.contains("baton") -> "Wands"
            else -> null
        }
        if (suitInName != null) {
            val match = matchMinorRank(cleanName, suitInName)
            if (match != null) return match
        }

        // 6. Direct full card name match
        return matchByFullNames(cleanName)
    }

    private fun matchMinorRank(cleanName: String, suitName: String): String? {
        val normalized = cleanName.lowercase().trim()

        val rankStr = when (normalized) {
            "01", "1", "ace" -> "Ace"
            "02", "2", "two" -> "Two"
            "03", "3", "three" -> "Three"
            "04", "4", "four" -> "Four"
            "05", "5", "five" -> "Five"
            "06", "6", "six" -> "Six"
            "07", "7", "seven" -> "Seven"
            "08", "8", "eight" -> "Eight"
            "09", "9", "nine" -> "Nine"
            "10", "ten" -> "Ten"
            "ps", "pa", "pr", "page", "princess" -> "Page"
            "kn", "knight", "prince" -> "Knight"
            "qu", "queen" -> "Queen"
            "ki", "king" -> "King"
            else -> {
                when {
                    normalized.startsWith("01") || normalized.endsWith("01") -> "Ace"
                    normalized.startsWith("02") || normalized.endsWith("02") -> "Two"
                    normalized.startsWith("03") || normalized.endsWith("03") -> "Three"
                    normalized.startsWith("04") || normalized.endsWith("04") -> "Four"
                    normalized.startsWith("05") || normalized.endsWith("05") -> "Five"
                    normalized.startsWith("06") || normalized.endsWith("06") -> "Six"
                    normalized.startsWith("07") || normalized.endsWith("07") -> "Seven"
                    normalized.startsWith("08") || normalized.endsWith("08") -> "Eight"
                    normalized.startsWith("09") || normalized.endsWith("09") -> "Nine"
                    normalized.startsWith("10") || normalized.endsWith("10") -> "Ten"
                    normalized.contains("page") || normalized == "ps" || normalized == "pa" -> "Page"
                    normalized.contains("knight") || normalized == "kn" -> "Knight"
                    normalized.contains("queen") || normalized == "qu" -> "Queen"
                    normalized.contains("king") || normalized == "ki" -> "King"
                    else -> null
                }
            }
        } ?: return null

        return "$rankStr of $suitName"
    }

    private fun matchMajorArcana(cleanName: String): String? {
        val normalized = cleanName.lowercase().trim()

        val majorMap = mapOf(
            "00" to "The Fool", "0" to "The Fool", "fool" to "The Fool",
            "01" to "The Magician", "1" to "The Magician", "magician" to "The Magician",
            "02" to "The High Priestess", "2" to "The High Priestess", "priestess" to "The High Priestess",
            "03" to "The Empress", "3" to "The Empress", "empress" to "The Empress",
            "04" to "The Emperor", "4" to "The Emperor", "emperor" to "The Emperor",
            "05" to "The Hierophant", "5" to "The Hierophant", "hierophant" to "The Hierophant", "pope" to "The Hierophant",
            "06" to "The Lovers", "6" to "The Lovers", "lovers" to "The Lovers",
            "07" to "The Chariot", "7" to "The Chariot", "chariot" to "The Chariot",
            "08" to "Strength", "8" to "Strength", "strength" to "Strength",
            "09" to "The Hermit", "9" to "The Hermit", "hermit" to "The Hermit",
            "10" to "Wheel of Fortune", "wheel" to "Wheel of Fortune",
            "11" to "Justice", "justice" to "Justice",
            "12" to "The Hanged Man", "hanged" to "The Hanged Man",
            "13" to "Death", "death" to "Death",
            "14" to "Temperance", "temperance" to "Temperance",
            "15" to "The Devil", "devil" to "The Devil",
            "16" to "The Tower", "tower" to "The Tower",
            "17" to "The Star", "star" to "The Star",
            "18" to "The Moon", "moon" to "The Moon",
            "19" to "The Sun", "sun" to "The Sun",
            "20" to "Judgement", "judgment" to "Judgement",
            "21" to "The World", "world" to "The World"
        )

        if (majorMap.containsKey(normalized)) {
            return majorMap[normalized]
        }

        for ((key, value) in majorMap) {
            if (normalized == key || normalized.startsWith(key) || normalized.endsWith(key)) {
                return value
            }
        }

        return null
    }

    private fun matchByFullNames(cleanName: String): String? {
        val all78CardNames = listOf(
            // Pentacles
            "Ace of Pentacles", "Two of Pentacles", "Three of Pentacles", "Four of Pentacles",
            "Five of Pentacles", "Six of Pentacles", "Seven of Pentacles", "Eight of Pentacles",
            "Nine of Pentacles", "Ten of Pentacles", "Page of Pentacles", "Knight of Pentacles",
            "Queen of Pentacles", "King of Pentacles",
            // Cups
            "Ace of Cups", "Two of Cups", "Three of Cups", "Four of Cups",
            "Five of Cups", "Six of Cups", "Seven of Cups", "Eight of Cups",
            "Nine of Cups", "Ten of Cups", "Page of Cups", "Knight of Cups",
            "Queen of Cups", "King of Cups",
            // Swords
            "Ace of Swords", "Two of Swords", "Three of Swords", "Four of Swords",
            "Five of Swords", "Six of Swords", "Seven of Swords", "Eight of Swords",
            "Nine of Swords", "Ten of Swords", "Page of Swords", "Knight of Swords",
            "Queen of Swords", "King of Swords",
            // Wands
            "Ace of Wands", "Two of Wands", "Three of Wands", "Four of Wands",
            "Five of Wands", "Six of Wands", "Seven of Wands", "Eight of Wands",
            "Nine of Wands", "Ten of Wands", "Page of Wands", "Knight of Wands",
            "Queen of Wands", "King of Wands",
            // Majors
            "The Fool", "The Magician", "The High Priestess", "The Empress", "The Emperor",
            "The Hierophant", "The Lovers", "The Chariot", "Strength", "The Hermit",
            "Wheel of Fortune", "Justice", "The Hanged Man", "Death", "Temperance",
            "The Devil", "The Tower", "The Star", "The Moon", "The Sun", "Judgement", "The World"
        )

        val normalizedInput = cleanName.replace("_", " ").replace("-", " ")
        for (cardName in all78CardNames) {
            if (normalizedInput.equals(cardName, ignoreCase = true) ||
                normalizedInput.contains(cardName, ignoreCase = true)
            ) {
                return cardName
            }
        }
        return null
    }
}
