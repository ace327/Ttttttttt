package com.example.data.seed

data class TarotSpread(
    val name: String,
    val category: String,
    val cardCount: Int,
    val description: String = "Provides deep spiritual guidance and clarity for your journey.",
    val likesCount: Int = 3,
    val heartsCount: Int = 42,
    val positions: List<String> = emptyList()
)

object SpreadData {
    val categories = listOf(
        "3-Card Spreads",
        "Week, Month & Moon",
        "Love & Relationships",
        "Finances",
        "Career & Business",
        "Health",
        "Open & Misc",
        "Life & Special Topics"
    )

    val ALL_SPREADS = listOf(
        // 1. 3-Card Spreads
        TarotSpread("Release – Receive – Hold Onto", "3-Card Spreads", 3, "Identifies what to let go of, what to welcome, and what to anchor.", 5, 64, listOf("Release", "Receive", "Hold Onto")),
        TarotSpread("Situation – Challenge – Resolution", "3-Card Spreads", 3, "Clarifies your current scenario, the main hurdle, and the key to resolving it.", 8, 89, listOf("Situation", "Challenge", "Resolution")),
        TarotSpread("Strength – Weakness – Advice", "3-Card Spreads", 3, "Highlights your core advantage, blindspot, and actionable spiritual advice.", 4, 51, listOf("Strength", "Weakness", "Advice")),
        TarotSpread("Body – Mind – Spirit", "3-Card Spreads", 3, "A holistic check-in on your physical energy, mental clarity, and spiritual alignment.", 12, 120, listOf("Body", "Mind", "Spirit")),
        TarotSpread("Past – Present – Future", "3-Card Spreads", 3, "Gives insight into past influences, present situation, and future trajectory.", 24, 310, listOf("Past", "Present", "Future")),
        TarotSpread("Head – Heart – Spirit", "3-Card Spreads", 3, "Explores what you think, what you feel deep down, and what your soul desires.", 9, 78, listOf("Head", "Heart", "Spirit")),
        TarotSpread("Problem – Do This – Not This", "3-Card Spreads", 3, "Direct guidance on a pressing problem, recommended action, and what to avoid.", 15, 145, listOf("Problem", "Do This", "Not This")),
        TarotSpread("You – Path – Potential", "3-Card Spreads", 3, "Reveals your current energy, the road you are walking, and your highest potential.", 7, 82, listOf("You", "Path", "Potential")),
        TarotSpread("Morning – Afternoon – Evening", "3-Card Spreads", 3, "A daily snapshot to prepare and navigate through morning, afternoon, and night.", 6, 45, listOf("Morning", "Afternoon", "Evening")),
        TarotSpread("Stop – Start – Continue", "3-Card Spreads", 3, "Helps refine your habits by highlighting what to stop doing, start doing, and continue.", 11, 102, listOf("Stop", "Start", "Continue")),
        TarotSpread("Situation – Lesson – Advice", "3-Card Spreads", 3, "Unpacks why a situation is occurring, its cosmic lesson, and practical next steps.", 3, 38, listOf("Situation", "Lesson", "Advice")),
        TarotSpread("The Result of a Job Interview", "3-Card Spreads", 3, "Evaluates your preparation, the vibe during the interview, and the likely outcome.", 10, 95, listOf("Preparation", "Interview Vibe", "Likely Outcome")),
        TarotSpread("Stay or Leave Work?", "3-Card Spreads", 3, "Compares the future path of staying in your current job versus leaving for new horizons.", 14, 160, listOf("Current Work", "If You Stay", "If You Leave")),

        // 2. Week, Month & Moon Phases
        TarotSpread("Week Ahead", "Week, Month & Moon", 7, "Outlines key events, emotional atmosphere, and opportunities for the upcoming 7 days.", 18, 210, listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun")),
        TarotSpread("New Year Ahead", "Week, Month & Moon", 12, "Reflects on major themes and guidance month by month for the coming year.", 35, 450, (1..12).map { "Month $it" }),
        TarotSpread("Month Ahead", "Week, Month & Moon", 9, "Comprehensive forecast covering career, love, finances, health, and core lessons.", 21, 280, listOf("Overall Energy", "Career", "Love", "Finances", "Health", "Key Obstacle", "Key Blessing", "Wisdom", "Outcome")),
        TarotSpread("Week-by-Day", "Week, Month & Moon", 8, "Gives daily guidance and highlights for the entire week plus an overall weekly theme.", 12, 115, listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun", "Weekly Theme")),
        TarotSpread("Week-by-Day (Planets)", "Week, Month & Moon", 7, "Planetary insights shaping each day of the week from Moon Monday to Sun Sunday.", 8, 92, listOf("Moon (Mon)", "Mars (Tue)", "Mercury (Wed)", "Jupiter (Thu)", "Venus (Fri)", "Saturn (Sat)", "Sun (Sun)")),
        TarotSpread("New Moon", "Week, Month & Moon", 6, "Harness new moon energy to set intentions, release blockages, and manifest goals.", 16, 175, listOf("Current Phase", "Intention Seed", "Blockage to Release", "Action Step", "Divine Alignment", "Manifestation Outcome")),
        TarotSpread("Full Moon", "Week, Month & Moon", 6, "Illuminates peak energy, harvest, gratitude, and what subconscious patterns to release.", 19, 230, listOf("Illumination", "Peak Energy", "Harvest & Gratitude", "What to Let Go", "Subconscious Lesson", "Next Cycle Path")),
        TarotSpread("Year-by-Month", "Week, Month & Moon", 12, "Highlights key events and energetic shifts month by month through the entire year.", 27, 340, listOf("Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec")),
        TarotSpread("The Zodiac Sign", "Week, Month & Moon", 7, "Astrological insights for drive, grounding, mind, emotions, and cosmic synthesis.", 11, 130, listOf("Aries (Drive)", "Taurus (Grounding)", "Gemini (Mind)", "Cancer (Emotions)", "Leo (Spirit)", "Virgo (Harvest)", "Cosmic Synthesis")),

        // 3. Love & Relationships
        TarotSpread("The Next Lover", "Love & Relationships", 5, "Uncovers traits, meeting circumstances, and potential of your upcoming romantic bond.", 22, 290, listOf("Their Personality", "Where You Met", "Relationship Vibe", "Challenges", "Potential")),
        TarotSpread("The New Partner", "Love & Relationships", 5, "Evaluates mutual contributions, connection, and long-term trajectory.", 17, 210, listOf("What They Bring", "What You Bring", "Core Connection", "Potential Pitfall", "Future Trajectory")),
        TarotSpread("The Relationship", "Love & Relationships", 5, "Deep dive into both partners' energy, current connection, and hurdles.", 30, 380, listOf("You", "Them", "Current Bond", "Obstacle", "Shared Potential")),
        TarotSpread("No Contact", "Love & Relationships", 5, "Gives insight into silence, true feelings, healing focus, and reconnect potential.", 28, 360, listOf("Their Silence Meaning", "Their True Feelings", "Your Healing Focus", "Will They Reconnect?", "Advice")),
        TarotSpread("Will He/She Contact You?", "Love & Relationships", 5, "Reveals thoughts, feelings, external influences, and likelihood of outreach.", 34, 420, listOf("Their Current Thoughts", "Their Feelings", "External Influences", "Likelihood of Outreach", "Best Action")),
        TarotSpread("How Your Partner Feels About You?", "Love & Relationships", 5, "Surface thoughts versus deep emotional desires and fears.", 29, 370, listOf("Surface Thoughts", "Deep Heart Feelings", "What They Desire", "Fears & Doubts", "Next Step")),
        TarotSpread("Will Your Partner Come Back?", "Love & Relationships", 7, "Analyzes root cause of separation, current space, unresolved energy, and return chances.", 19, 240, listOf("Root Cause of Separation", "Their Current Space", "Your Current Space", "Unresolved Energy", "Chance of Return", "Key Lesson", "Outcome")),
        TarotSpread("Is He/She the One?", "Love & Relationships", 8, "Explores soul connection, mutual values, compatibility, and divine purpose.", 41, 510, listOf("Soul Connection", "Mutual Values", "Emotional Alignment", "Long-Term Compatibility", "Challenges", "Growth Together", "Divine Purpose", "Final Verdict")),
        TarotSpread("The Future Husband", "Love & Relationships", 7, "Character traits, career, meeting story, chemistry, and timeline energy.", 38, 480, listOf("His Character", "His Career/Passions", "How You Will Meet", "Initial Impression", "Core Chemistry", "Shared Destiny", "Timeline Energy")),

        // 4. Finances
        TarotSpread("The Loan", "Finances", 6, "Assesses repayment capacity, financial health, risks, and outcome.", 8, 95, listOf("Current Financial Health", "Need for Loan", "Repayment Capacity", "Risks Involved", "Alternative Options", "Final Outcome")),
        TarotSpread("The Debts", "Finances", 7, "Root causes, hidden resources, habits to adjust, and roadmap to freedom.", 12, 140, listOf("Root of Debt", "Current Pressure", "Hidden Resources", "Habits to Change", "Action Plan", "Timeline to Freedom", "Financial Wisdom")),
        TarotSpread("Where to Borrow Money From?", "Finances", 6, "Compares formal loans, family, savings, and alternative routes.", 6, 80, listOf("Bank/Formal Loans", "Family/Friends", "Personal Savings", "Alternative Sources", "Best Route", "Potential Trap")),
        TarotSpread("Unexpected Loss of Money", "Finances", 5, "Cause, immediate impact, mitigation steps, and recovery path.", 9, 110, listOf("Cause of Loss", "Immediate Impact", "Mitigation Step", "Lesson Learned", "Recovery Path")),
        TarotSpread("Should I Lend Money to Someone?", "Finances", 6, "Evaluates borrower intentions, repayment likelihood, and risk.", 14, 160, listOf("Their Intentions", "Ability to Repay", "Impact on Relationship", "Financial Risk", "Advice", "Final Recommendation")),
        TarotSpread("Unexpected Money", "Finances", 7, "Windfall source, wise usage, tax/obligations, and growth potential.", 18, 220, listOf("Source of Windfall", "Size/Impact", "How to Use Wisely", "Taxes/Obligations", "Financial Growth", "What to Avoid", "Overall Blessing")),
        TarotSpread("The Unexpected Inheritance", "Finances", 4, "Gift nature, family dynamics, management, and future impact.", 7, 85, listOf("Nature of Gift", "Family Dynamics", "Practical Management", "Future Impact")),
        TarotSpread("The Win", "Finances", 6, "Financial opportunity karma, action required, and pitfalls to avoid.", 15, 190, listOf("Current Karma/Luck", "Financial Opportunity", "Action Required", "Potential Windfall", "Pitfalls to Avoid", "Long-Term Stability")),
        TarotSpread("The Investment", "Finances", 9, "Market vibes, short vs long-term returns, risk factors, and expert decision.", 20, 260, listOf("Opportunity", "Market Vibe", "Short-Term Return", "Long-Term Return", "Risk Factor", "Management Needed", "Hidden Factors", "Expert Advice", "Final Decision")),

        // 5. Career & Business
        TarotSpread("The First Day in a New Job", "Career & Business", 5, "Company vibe, team dynamics, immediate goals, and success factors.", 11, 130, listOf("Company Vibe", "Team Dynamics", "Immediate Goal", "Potential Challenge", "Key Success Factor")),
        TarotSpread("Atmosphere at Work", "Career & Business", 7, "Management style, colleague relations, politics, and future comfort.", 15, 180, listOf("Overall Environment", "Management Style", "Colleague Relations", "Stress Factors", "Hidden Politics", "Personal Comfort", "Future Atmosphere")),
        TarotSpread("The New Job", "Career & Business", 8, "Role fit, culture, financial growth, work-life balance, and long-term prospects.", 23, 290, listOf("The Role", "Company Culture", "Financial Growth", "Work-Life Balance", "Learning Opportunities", "Challenges", "Long-Term Prospects", "Verdict")),
        TarotSpread("Your Own Business", "Career & Business", 8, "Strengths, demand, feasibility, marketing, operations, and growth.", 31, 390, listOf("Business Idea Strengths", "Market Demand", "Financial Feasibility", "Marketing & Reach", "Operational Challenges", "Growth Potential", "Key Strategy", "Overall Viability")),
        TarotSpread("The Company's Development", "Career & Business", 11, "Multi-stage breakdown of business evolution and milestone focus.", 10, 120, (1..11).map { "Stage $it" }),
        TarotSpread("Enemies at Work", "Career & Business", 5, "Motivations, workplace tactics, protection steps, and outcome.", 16, 210, listOf("Their Motivations", "Their Tactics", "Your Vulnerability", "How to Protect Yourself", "Outcome")),
        TarotSpread("The Change of Profession", "Career & Business", 9, "Current ceiling, new field potential, skill transferability, and retraining.", 19, 250, listOf("Current Career Ceiling", "New Field Potential", "Skill Transferability", "Financial Adjustment", "Retraining Needed", "Family Support", "Initial Hurdles", "Long-Term Satisfaction", "Next Step")),
        TarotSpread("Negative Atmosphere at Work", "Career & Business", 5, "Source of toxicity, personal impact, coping mechanisms, and solutions.", 13, 160, listOf("Source of Toxicity", "How It Affects You", "What You Can Change", "What Is Beyond Control", "Best Coping Strategy")),
        TarotSpread("Problems at Work", "Career & Business", 5, "Root problems, contributing factors, team role, and resolution.", 14, 170, listOf("Root Problem", "Contributing Factors", "Your Role", "Manager/Team Role", "Resolution Path")),
        TarotSpread("The Rumors at Work", "Career & Business", 5, "Gossip origin, truth level, reputation impact, and handling strategy.", 12, 150, listOf("Origin of Gossip", "Truth Level", "Impact on Reputation", "How to Handle It", "Long-Term Effect")),
        TarotSpread("How Gossip Affects Your Image", "Career & Business", 5, "Current standing, gossip influence, colleague perception, and restoration.", 9, 110, listOf("Current Reputation", "Gossip Influence", "Colleagues Perception", "Corrective Action", "Restored Status")),

        // 6. Health
        TarotSpread("My Health", "Health", 9, "Holistic assessment across physical, mental, emotional, and spiritual energies.", 25, 310, listOf("Physical Energy", "Mental Wellbeing", "Emotional State", "Spiritual Balance", "Diet/Nutrition", "Sleep/Rest", "Stress Level", "Prevention Focus", "Holistic Guidance")),
        TarotSpread("The Stress", "Health", 7, "Primary triggers, body/mind response, release activities, and peace.", 18, 220, listOf("Primary Trigger", "Body Reaction", "Mind Response", "Hidden Source", "Release Activity", "Support System", "Peace Outcome")),
        TarotSpread("The Therapy", "Health", 7, "Inner state, healing focus, breakthrough potential, and self-care.", 14, 175, listOf("Current Inner State", "Core Issue to Heal", "Therapeutic Focus", "Breakthrough Potential", "Resistance", "Self-Care Practice", "Healing Path")),
        TarotSpread("The Stagnation (Depression)", "Health", 9, "Lifting the fog, root causes, emotional blockages, and steps forward.", 21, 270, listOf("Current Fog", "Underlying Cause", "Emotional Blockage", "Physical Habit", "Spiritual Message", "Small Step Forward", "Helpful Resource", "Inner Light", "Renewed Energy")),
        TarotSpread("The Anxiety", "Health", 5, "Fear triggers, illusion vs reality, grounding exercises, and calm.", 19, 240, listOf("Fear Trigger", "Illusion vs Reality", "Grounding Technique", "Calming Influence", "Reassurance")),
        TarotSpread("The Cure", "Health", 6, "Body needs, mind resets, emotional cleanses, and restorative practices.", 13, 160, listOf("Body Need", "Mind Reset", "Emotional Cleanse", "Restorative Practice", "Environment Adjustment", "Vitality Renewal")),
        TarotSpread("The Diet", "Health", 6, "Relationship to food, nourishment deficits, healthy habits, and vitality.", 10, 130, listOf("Current Relationship to Food", "Nourishment Deficit", "Habits to Cut", "Healthy Additions", "Body Energy", "Mindful Eating")),

        // 7. Open & Misc
        TarotSpread("7 Cards", "Open & Misc", 7, "Free-flow 7 card spread for open intuitive inquiry.", 12, 140, (1..7).map { "Insight $it" }),
        TarotSpread("5 Cards", "Open & Misc", 5, "Versatile 5 card guidance spread.", 15, 180, (1..5).map { "Card $it" }),
        TarotSpread("The Purchase", "Open & Misc", 6, "Desire vs need, item quality, financial impact, and decision.", 9, 110, listOf("Desire/Need", "Item Quality", "Financial Impact", "Alternative Choice", "Utility & Joy", "Final Decision")),
        TarotSpread("The Project", "Open & Misc", 5, "Inspiration, preparation, execution, obstacles, and completion.", 17, 210, listOf("Concept & Inspiration", "Resource Preparation", "Execution Phase", "Overcoming Obstacles", "Final Completion")),
        TarotSpread("The Success", "Open & Misc", 7, "Goal alignment, efforts, barriers, milestones, and reward.", 24, 300, listOf("Goal Alignment", "Effort Needed", "Internal Barriers", "External Boosts", "Milestones", "Reward", "Legacy")),
        TarotSpread("The Tarot Reader", "Open & Misc", 7, "Intuitive channeling, deck synergy, querent bond, and growth.", 16, 200, listOf("Intuitive Channel", "Deck Synergy", "Querent Connection", "Blindspots", "Ethical Boundary", "Growth Area", "Highest Guidance")),
        TarotSpread("The Dreams", "Open & Misc", 8, "Subconscious symbols, waking life parallels, hidden warnings, and messages.", 18, 230, listOf("Dream Setting", "Core Symbol", "Subconscious Emotion", "Waking Life Parallel", "Hidden Warning", "Suppressed Desire", "Message from Spirit", "Integration")),
        TarotSpread("The Addiction", "Open & Misc", 5, "Craving triggers, emotional voids, life impact, and recovery roadmap.", 11, 140, listOf("The Craving/Trigger", "Root Emotional Void", "Impact on Life", "Source of Strength", "Road to Recovery")),

        // 8. Life & Special Topics
        TarotSpread("The Change of Apartment", "Life & Special Topics", 6, "Current space, relocation reasons, new home vibe, and moving process.", 13, 160, listOf("Current Living Space", "Reason for Moving", "New Location Vibe", "Financial Aspects", "Moving Process", "Happiness in New Home")),
        TarotSpread("My Birthday Wish", "Life & Special Topics", 10, "Ten birthday blessings and spiritual guidance for the year ahead.", 26, 330, (1..10).map { "Birthday Blessing $it" }),
        TarotSpread("Spread for Dog Lovers", "Life & Special Topics", 11, "Deep pet connection, companionship lessons, and spiritual bond.", 19, 240, (1..11).map { "Pet Connection $it" }),
        TarotSpread("The Artistic Abilities", "Life & Special Topics", 9, "Creative spark, mediums, style, inner critic, and mastery path.", 22, 280, listOf("Creative Spark", "Favored Medium", "Expression Style", "Inner Critic", "Source of Inspiration", "Collaboration", "Public Reception", "Artistic Potential", "Mastery Path")),
        TarotSpread("The Literary Debut", "Life & Special Topics", 7, "Story core, writing flow, publishing vibes, audience, and journey.", 15, 190, listOf("Story Core", "Writing Flow", "Editing Process", "Publisher Vibe", "Audience Connection", "Impact & Reviews", "Writer's Journey"))
    )
}
