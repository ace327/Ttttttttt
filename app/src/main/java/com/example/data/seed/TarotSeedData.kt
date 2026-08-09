package com.example.data.seed

import com.example.data.db.CardEntity
import com.example.data.db.DeckEntity

object TarotSeedData {

    val DEFAULT_DECK = DeckEntity(
        id = 1L,
        name = "Rider–Waite–Smith",
        author = "Arthur Edward Waite & Pamela Colman Smith",
        description = "The classic and iconic 78-card Tarot deck illustrated in 1909.",
        isDefault = true,
        coverImageUrl = null
    )

    fun getDefaultCards(deckId: Long = 1L): List<CardEntity> {
        val list = mutableListOf<CardEntity>()

        // --- PENTACLES SUIT (14 Cards) ---
        val pentaclesData = listOf(
            Triple("Ace of Pentacles", "Ace", "Opportunity, prosperity, new financial or physical beginning, material abundance."),
            Triple("Two of Pentacles", "Two", "Balance, adaptability, time management, prioritizing resources."),
            Triple("Three of Pentacles", "Three", "Teamwork, collaboration, craftsmanship, building solid foundations."),
            Triple("Four of Pentacles", "Four", "Security, frugality, conservation, holding on to wealth or boundaries."),
            Triple("Five of Pentacles", "Five", "Hardship, financial loss, isolation, temporary adversity, seeking support."),
            Triple("Six of Pentacles", "Six", "Generosity, charity, sharing wealth, giving and receiving support."),
            Triple("Seven of Pentacles", "Seven", "Long-term view, perseverance, investment, waiting for harvest."),
            Triple("Eight of Pentacles", "Eight", "Apprenticeship, skill development, mastery, diligence, detail work."),
            Triple("Nine of Pentacles", "Nine", "Abundance, luxury, self-reliance, financial independence, refined taste."),
            Triple("Ten of Pentacles", "Ten", "Wealth, legacy, family security, long-term success, inheritance."),
            Triple("Page of Pentacles", "Page", "Manifestation, financial opportunity, ambition, learning new skills."),
            Triple("Knight of Pentacles", "Knight", "Efficiency, hard work, responsibility, routine, steadfast progress."),
            Triple("Queen of Pentacles", "Queen", "Nurturing, practical warmth, resourcefulness, financial security."),
            Triple("King of Pentacles", "King", "Wealth, leadership, security, discipline, business acumen.")
        )

        pentaclesData.forEachIndexed { index, (name, rankTitle, upright) ->
            list.add(
                CardEntity(
                    deckId = deckId,
                    name = name,
                    rankNumber = index + 1,
                    suit = "PENTACLES",
                    rankTitle = rankTitle,
                    uprightMeaning = upright,
                    reversedMeaning = "Reversed: Mismanagement, lack of progress, instability, greed, or ungrounded energy.",
                    description = "The $name belongs to the Pentacles suit, governed by the Earth element. It reflects tangible wealth, career, physical body, manifestation, and material security.",
                    keywords = "Earth, Wealth, Material, Prosperity, $rankTitle",
                    element = "Earth"
                )
            )
        }

        // --- MAJOR ARCANA (22 Cards) ---
        val majorData = listOf(
            Triple("The Fool", "0", "New beginnings, innocence, spontaneity, leap of faith, free spirit."),
            Triple("The Magician", "I", "Manifestation, resourcefulness, power, inspired action, skill."),
            Triple("The High Priestess", "II", "Intuition, sacred knowledge, subconscious, mystery, inner voice."),
            Triple("The Empress", "III", "Femininity, beauty, nature, nurturing, abundance, creativity."),
            Triple("The Emperor", "IV", "Authority, structure, control, leadership, stability, order."),
            Triple("The Hierophant", "V", "Spiritual wisdom, tradition, belief systems, conformity, guidance."),
            Triple("The Lovers", "VI", "Love, harmony, relationships, values alignment, choices."),
            Triple("The Chariot", "VII", "Willpower, determination, victory, focus, overcoming obstacles."),
            Triple("Strength", "VIII", "Inner strength, courage, persuasion, patience, compassion."),
            Triple("The Hermit", "IX", "Soul-searching, introspection, solitude, inner guidance, wisdom."),
            Triple("Wheel of Fortune", "X", "Good luck, destiny, change, karma, life cycles, turning point."),
            Triple("Justice", "XI", "Fairness, truth, cause and effect, law, integrity, accountability."),
            Triple("The Hanged Man", "XII", "Surrender, letting go, new perspective, pause, enlightenment."),
            Triple("Death", "XIII", "Endings, transformation, transition, letting go of the old, rebirth."),
            Triple("Temperance", "XIV", "Balance, moderation, patience, purpose, inner harmony."),
            Triple("The Devil", "XV", "Attachment, shadow self, restriction, illusion, materiality."),
            Triple("The Tower", "XVI", "Sudden upheaval, revelation, awakening, breaking foundations, truth."),
            Triple("The Star", "XVII", "Hope, faith, renewal, inspiration, serenity, divine guidance."),
            Triple("The Moon", "XVIII", "Illusion, fear, anxiety, intuition, subconscious, mystery."),
            Triple("The Sun", "XIX", "Joy, success, warmth, positivity, vitality, celebration."),
            Triple("Judgement", "XX", "Reflection, reckoning, rebirth, inner calling, absolution."),
            Triple("The World", "XXI", "Completion, integration, accomplishment, travel, wholeness.")
        )

        majorData.forEachIndexed { index, (name, rankTitle, upright) ->
            list.add(
                CardEntity(
                    deckId = deckId,
                    name = name,
                    rankNumber = index,
                    suit = "MAJOR",
                    rankTitle = rankTitle,
                    uprightMeaning = upright,
                    reversedMeaning = "Reversed: Hesitation, blocked energy, inner lessons required, delays, resistance to change.",
                    description = "$name represents a major archetype and spiritual milestone along the Fool's Journey through the Major Arcana.",
                    keywords = "Major Arcana, Archetype, Spiritual, Journey, $name",
                    element = "Spirit"
                )
            )
        }

        // --- SWORDS SUIT (14 Cards) ---
        val swordsData = listOf(
            Triple("Ace of Swords", "Ace", "Breakthrough, mental clarity, sharp mind, truth, new perspective."),
            Triple("Two of Swords", "Two", "Difficult decisions, stalemate, avoidance, weighing options."),
            Triple("Three of Swords", "Three", "Heartbreak, emotional pain, sorrow, grief, needed release."),
            Triple("Four of Swords", "Four", "Rest, contemplation, mental recovery, sanctuary, stillness."),
            Triple("Five of Swords", "Five", "Conflict, tension, winning at all costs, unaligned victory."),
            Triple("Six of Swords", "Six", "Transition, moving forward, leaving trouble behind, healing journey."),
            Triple("Seven of Swords", "Seven", "Strategy, stealth, independence, secret planning, resourcefulness."),
            Triple("Eight of Swords", "Eight", "Self-imposed restriction, limiting beliefs, trapped feeling."),
            Triple("Nine of Swords", "Nine", "Anxiety, worry, sleepless nights, mental anguish, overthinking."),
            Triple("Ten of Swords", "Ten", "Painful ending, deep transformation, rock bottom, new dawn."),
            Triple("Page of Swords", "Page", "Curiosity, new ideas, mental agility, truth seeker, communication."),
            Triple("Knight of Swords", "Knight", "Ambition, decisive action, fast pace, driven, direct communication."),
            Triple("Queen of Swords", "Queen", "Clear boundaries, intellectual honesty, perceptive, independent."),
            Triple("King of Swords", "King", "Mental clarity, truth, authority, ethical judgment, wisdom.")
        )

        swordsData.forEachIndexed { index, (name, rankTitle, upright) ->
            list.add(
                CardEntity(
                    deckId = deckId,
                    name = name,
                    rankNumber = index + 1,
                    suit = "SWORDS",
                    rankTitle = rankTitle,
                    uprightMeaning = upright,
                    reversedMeaning = "Reversed: Confusion, harsh words, mental burnout, deception, or unwillingness to see truth.",
                    description = "The $name belongs to the Swords suit, governed by the Air element. It rules intellect, truth, communication, thoughts, and conflict.",
                    keywords = "Air, Mind, Intellect, Truth, Communication",
                    element = "Air"
                )
            )
        }

        // --- CUPS SUIT (14 Cards) ---
        val cupsData = listOf(
            Triple("Ace of Cups", "Ace", "Emotional awakening, unconditional love, intuition, compassion, new bond."),
            Triple("Two of Cups", "Two", "Unified partnership, mutual attraction, connection, friendship, harmony."),
            Triple("Three of Cups", "Three", "Celebration, friendship, community, joy, collaboration."),
            Triple("Four of Cups", "Four", "Apathy, contemplation, reevaluation, overlooked opportunities."),
            Triple("Five of Cups", "Five", "Regret, loss, grief over past, turning around to see remaining blessings."),
            Triple("Six of Cups", "Six", "Nostalgia, childhood memories, innocence, reunion, joy."),
            Triple("Seven of Cups", "Seven", "Choices, imagination, daydreams, options, searching for clarity."),
            Triple("Eight of Cups", "Eight", "Disillusionment, walking away, seeking deeper spiritual meaning."),
            Triple("Nine of Cups", "Nine", "Contentment, satisfaction, wish granted, emotional fulfillment."),
            Triple("Ten of Cups", "Ten", "Divine love, family harmony, emotional bliss, peace, happy home."),
            Triple("Page of Cups", "Page", "Creative inspiration, intuitive message, sensitivity, curiosity."),
            Triple("Knight of Cups", "Knight", "Romance, charm, imagination, following heart's calling."),
            Triple("Queen of Cups", "Queen", "Compassion, emotional depth, intuitive warmth, safe harbor."),
            Triple("King of Cups", "King", "Emotional balance, wisdom, diplomatic heart, calm presence")
        )

        cupsData.forEachIndexed { index, (name, rankTitle, upright) ->
            list.add(
                CardEntity(
                    deckId = deckId,
                    name = name,
                    rankNumber = index + 1,
                    suit = "CUPS",
                    rankTitle = rankTitle,
                    uprightMeaning = upright,
                    reversedMeaning = "Reversed: Emotional instability, blocked feelings, moodiness, or relationship disharmony.",
                    description = "The $name belongs to the Cups suit, governed by the Water element. It rules emotions, love, intuition, and spiritual connections.",
                    keywords = "Water, Emotion, Love, Intuition, Connection",
                    element = "Water"
                )
            )
        }

        // --- WANDS SUIT (14 Cards) ---
        val wandsData = listOf(
            Triple("Ace of Wands", "Ace", "Inspiration, spark of passion, creative power, new enthusiasm."),
            Triple("Two of Wands", "Two", "Future planning, expansion, making decisions, leaving comfort zone."),
            Triple("Three of Wands", "Three", "Progress, foresight, expanding horizons, momentum, travel."),
            Triple("Four of Wands", "Four", "Homecoming, celebration, harmony, milestone achieved, community."),
            Triple("Five of Wands", "Five", "Friendly competition, rivalry, brainstorming, tension, clash of ideas."),
            Triple("Six of Wands", "Six", "Success, public recognition, victory, pride, self-confidence."),
            Triple("Seven of Wands", "Seven", "Perseverance, standing your ground, defending convictions, courage."),
            Triple("Eight of Wands", "Eight", "Swift action, rapid movement, alignment, quick news, travel."),
            Triple("Nine of Wands", "Nine", "Resilience, stamina, courage, last push, persistent strength."),
            Triple("Ten of Wands", "Ten", "Burden, heavy responsibility, stress, perseverance near finish line."),
            Triple("Page of Wands", "Page", "Enthusiasm, creative potential, exploration, bold spirit."),
            Triple("Knight of Wands", "Knight", "Energy, passion, adventurous action, impulse, fearlessness."),
            Triple("Queen of Wands", "Queen", "Charisma, confidence, fiery warmth, courage, magnetic presence."),
            Triple("King of Wands", "King", "Natural leader, vision, entrepreneurship, bold inspiration.")
        )

        wandsData.forEachIndexed { index, (name, rankTitle, upright) ->
            list.add(
                CardEntity(
                    deckId = deckId,
                    name = name,
                    rankNumber = index + 1,
                    suit = "WANDS",
                    rankTitle = rankTitle,
                    uprightMeaning = upright,
                    reversedMeaning = "Reversed: Lack of direction, delayed action, burnout, misplaced energy, impatience.",
                    description = "The $name belongs to the Wands suit, governed by the Fire element. It rules passion, inspiration, creative drive, and willpower.",
                    keywords = "Fire, Passion, Action, Creativity, Willpower",
                    element = "Fire"
                )
            )
        }

        return list
    }
}
