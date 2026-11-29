package com.fronz.infeel.model

/**
 * The emotion wheels. Each wheel is based on a published feeling wheel
 * (see README for sources); the app ships the Infeel wheel (Willcox' wheel
 * plus "Unsure") and further wheels are registered in [wheels] below.
 *
 * Feel free to edit the words - this file is the single source of truth.
 */
data class Emotion(val name: String, val color: Long)

/** One emotion wheel: a core ring plus two drill-down rings (keyed by English name). */
data class EmotionWheel(
    val id: String,
    val cores: List<Emotion>,
    val level2: Map<String, List<String>>,
    val level3: Map<String, List<String>>,
)

/** The app's own wheel: Gloria Willcox' Feeling Wheel plus "Unsure". */
val infeelWheel = EmotionWheel(
    id = "infeel",
    cores = listOf(
        Emotion("Unsure", 0xFF9AA5B1),
        Emotion("Fearful", 0xFF7D3AC1),
        Emotion("Angry", 0xFFE2493B),
        Emotion("Disgusted", 0xFF3E9B4F),
        Emotion("Sad", 0xFF4C7DE0),
        Emotion("Happy", 0xFFFFD53D),
        Emotion("Surprised", 0xFFFF9130),
        Emotion("Bad", 0xFFA59073),
    ),
    level2 = mapOf(
        // Unsure
        "Unsure" to listOf("Confused", "Embarrassed", "Hesitant"),
        // Fearful
        "Fearful" to listOf("Scared", "Anxious", "Insecure", "Weak", "Rejected", "Threatened"),
        // Angry
        "Angry" to listOf("Let down", "Humiliated", "Bitter", "Mad", "Aggressive", "Frustrated", "Distant", "Critical"),
        // Disgusted
        "Disgusted" to listOf("Disapproving", "Disappointed", "Awful", "Repelled"),
        // Sad
        "Sad" to listOf("Hurt", "Depressed", "Guilty", "Despair", "Vulnerable", "Lonely"),
        // Happy
        "Happy" to listOf(
            "Optimistic", "Trusting", "Peaceful", "Powerful", "Accepted",
            "Proud", "Interested", "Content", "Playful",
        ),
        // Surprised
        "Surprised" to listOf("Excited", "Amazed", "Confused", "Startled"),
        // Bad
        "Bad" to listOf("Tired", "Stressed", "Busy", "Bored"),
    ),
    level3 = mapOf(
        // Unsure
        // "Confused" is shared between Unsure and Surprised, so the children are merged.
        "Confused" to listOf("Disillusioned", "Perplexed", "Mixed up", "Curious"),
        "Hesitant" to listOf("Sceptical", "Reserved", "Reluctant"),
        // Fearful
        "Scared" to listOf("Helpless", "Frightened"),
        "Anxious" to listOf("Overwhelmed", "Worried"),
        "Insecure" to listOf("Inadequate", "Inferior"),
        "Weak" to listOf("Worthless", "Insignificant"),
        "Rejected" to listOf("Excluded", "Persecuted"),
        "Threatened" to listOf("Nervous", "Exposed"),
        // Angry
        "Let down" to listOf("Betrayed", "Resentful"),
        "Humiliated" to listOf("Disrespected", "Ridiculed"),
        "Bitter" to listOf("Indignant", "Violated"),
        "Mad" to listOf("Furious", "Jealous"),
        "Aggressive" to listOf("Provoked", "Hostile"),
        "Frustrated" to listOf("Infuriated", "Annoyed"),
        "Distant" to listOf("Withdrawn", "Numb"),
        "Critical" to listOf("Skeptical", "Dismissive"),
        // Disgusted
        "Disapproving" to listOf("Judgemental", "Embarrassed"),
        "Disappointed" to listOf("Appalled", "Revolted"),
        "Awful" to listOf("Nauseated", "Detestable"),
        "Repelled" to listOf("Horrified", "Hesitant"),
        // Sad
        "Hurt" to listOf("Embarrassed", "Disappointed"),
        "Depressed" to listOf("Inferior", "Empty"),
        "Guilty" to listOf("Remorseful", "Ashamed"),
        "Despair" to listOf("Grief", "Powerless"),
        "Vulnerable" to listOf("Victimized", "Fragile"),
        "Lonely" to listOf("Isolated", "Abandoned"),
        // Happy
        "Optimistic" to listOf("Hopeful", "Inspired"),
        "Trusting" to listOf("Sensitive", "Intimate"),
        "Peaceful" to listOf("Loving", "Thankful"),
        "Powerful" to listOf("Courageous", "Creative"),
        "Accepted" to listOf("Respected", "Valued"),
        "Proud" to listOf("Successful", "Confident"),
        "Interested" to listOf("Curious", "Inquisitive"),
        "Content" to listOf("Free", "Joyful"),
        "Playful" to listOf("Aroused", "Cheeky"),
        // Surprised
        "Excited" to listOf("Eager", "Energetic"),
        "Amazed" to listOf("Astonished", "Awe"),
        "Startled" to listOf("Shocked", "Dismayed"),
        // Bad
        "Tired" to listOf("Sleepy", "Unfocused"),
        "Stressed" to listOf("Overwhelmed", "Out of control"),
        "Busy" to listOf("Pressured", "Rushed"),
        "Bored" to listOf("Indifferent", "Apathetic"),
    ),
)

/** The original Feeling Wheel by Gloria Willcox (Transactional Analysis Journal, 1982). */
val willcox1982Wheel = EmotionWheel(
    id = "willcox1982",
    cores = listOf(
        Emotion("Mad", 0xFFE2493B),
        Emotion("Scared", 0xFF7D3AC1),
        Emotion("Joyful", 0xFFFFD53D),
        Emotion("Powerful", 0xFFFF9130),
        Emotion("Peaceful", 0xFF3E9B4F),
        Emotion("Sad", 0xFF4C7DE0),
    ),
    level2 = mapOf(
        "Mad" to listOf("Hurt", "Hostile", "Angry", "Rage", "Hateful", "Critical"),
        "Scared" to listOf("Rejected", "Confused", "Helpless", "Submissive", "Insecure", "Anxious"),
        "Joyful" to listOf("Excited", "Sexy", "Energetic", "Playful", "Creative", "Aware"),
        "Powerful" to listOf("Proud", "Respected", "Appreciated", "Hopeful", "Important", "Faithful"),
        "Peaceful" to listOf("Nurturing", "Trusting", "Loving", "Intimate", "Thoughtful", "Content"),
        "Sad" to listOf("Guilty", "Ashamed", "Depressed", "Lonely", "Bored", "Sleepy"),
    ),
    level3 = mapOf(
        "Hurt" to listOf("Jealous"),
        "Hostile" to listOf("Selfish"),
        "Angry" to listOf("Frustrated"),
        "Rage" to listOf("Furious"),
        "Hateful" to listOf("Irritated"),
        "Critical" to listOf("Skeptical"),
        "Rejected" to listOf("Bewildered"),
        "Confused" to listOf("Discouraged"),
        "Helpless" to listOf("Insignificant"),
        "Submissive" to listOf("Weak"),
        "Insecure" to listOf("Foolish"),
        "Anxious" to listOf("Embarrassed"),
        "Excited" to listOf("Daring"),
        "Sexy" to listOf("Fascinating"),
        "Energetic" to listOf("Stimulating"),
        "Playful" to listOf("Amused"),
        "Creative" to listOf("Extravagant"),
        "Aware" to listOf("Delightful"),
        "Proud" to listOf("Cheerful"),
        "Respected" to listOf("Satisfied"),
        "Appreciated" to listOf("Valuable"),
        "Hopeful" to listOf("Worthwhile"),
        "Important" to listOf("Intelligent"),
        "Faithful" to listOf("Confident"),
        "Nurturing" to listOf("Thankful"),
        "Trusting" to listOf("Sentimental"),
        "Loving" to listOf("Serene"),
        "Intimate" to listOf("Responsive"),
        "Thoughtful" to listOf("Relaxed"),
        "Content" to listOf("Pensive"),
        "Guilty" to listOf("Bashful"),
        "Ashamed" to listOf("Stupid"),
        "Depressed" to listOf("Miserable"),
        "Lonely" to listOf("Inadequate"),
        "Bored" to listOf("Inferior"),
        "Sleepy" to listOf("Apathetic"),
    ),
)

/** "Feelings Wheel" by Kalen Zeiger (psychology.com, 2026) — own selection/grouping of words. */
val zeiger2026Wheel = EmotionWheel(
    id = "zeiger2026",
    cores = listOf(
        Emotion("Happy", 0xFFFFD53D),
        Emotion("Sad", 0xFF4C7DE0),
        Emotion("Afraid", 0xFF7D3AC1),
        Emotion("Angry", 0xFFE2493B),
        Emotion("Surprised", 0xFFFF9130),
        Emotion("Disgusted", 0xFF3E9B4F),
    ),
    level2 = mapOf(
        "Happy" to listOf("Content", "Delighted", "Playful", "Grateful", "Proud"),
        "Sad" to listOf("Lonely", "Disappointed", "Sorrowful", "Regretful"),
        "Afraid" to listOf("Anxious", "Threatened", "Insecure"),
        "Angry" to listOf("Frustrated", "Offended", "Resentful"),
        "Surprised" to listOf("Amazed", "Startled", "Confused"),
        "Disgusted" to listOf("Repelled", "Disapproving"),
    ),
    level3 = mapOf(
        "Content" to listOf("Calm", "Settled", "Satisfied"),
        "Delighted" to listOf("Glad", "Thrilled", "Elated"),
        "Playful" to listOf("Amused", "Lighthearted", "Mischievous"),
        "Grateful" to listOf("Thankful", "Touched", "Appreciative"),
        "Proud" to listOf("Confident", "Accomplished", "Fulfilled"),
        "Lonely" to listOf("Isolated", "Homesick", "Disconnected"),
        "Disappointed" to listOf("Deflated", "Discouraged", "Disheartened"),
        "Sorrowful" to listOf("Heartbroken", "Grieving", "Mournful"),
        "Regretful" to listOf("Remorseful", "Sorry", "Rueful"),
        "Anxious" to listOf("Worried", "Nervous", "Apprehensive"),
        "Threatened" to listOf("Intimidated", "Alarmed", "Terrified"),
        "Insecure" to listOf("Uncertain", "Exposed", "Vulnerable"),
        "Frustrated" to listOf("Impatient", "Exasperated", "Aggravated"),
        "Offended" to listOf("Insulted", "Indignant", "Outraged"),
        "Resentful" to listOf("Bitter", "Jealous", "Envious"),
        "Amazed" to listOf("Awestruck", "Astonished", "Dazzled"),
        "Startled" to listOf("Jolted", "Stunned", "Shaken"),
        "Confused" to listOf("Puzzled", "Baffled", "Bewildered"),
        "Repelled" to listOf("Revolted", "Sickened", "Nauseated"),
        "Disapproving" to listOf("Appalled", "Dismayed", "Scandalized"),
    ),
)

/** Open Emotion Wheel by David Thorpe (openemotionwheel.com, 2025) — 5 cores, select-two-emotions concept. */
val thorpe2025Wheel = EmotionWheel(
    id = "thorpe2025",
    cores = listOf(
        Emotion("Angry", 0xFFE2493B),
        Emotion("Fearful", 0xFF7D3AC1),
        Emotion("Disgusted", 0xFF3E9B4F),
        Emotion("Happy", 0xFFFFD53D),
        Emotion("Sad", 0xFF4C7DE0),
    ),
    level2 = mapOf(
        "Angry" to listOf("Distant", "Critical", "Frustrated", "Bitter", "Humiliated"),
        "Fearful" to listOf("Anxious", "Insecure", "Weak", "Rejected", "Threatened"),
        "Disgusted" to listOf("Repelled", "Awful", "Disenchanted", "Disapproving", "Startled"),
        "Happy" to listOf("Optimistic", "Peaceful", "Proud", "Excited", "Powerful"),
        "Sad" to listOf("Hurt", "Guilty", "Despair", "Vulnerable", "Lonely"),
    ),
    level3 = mapOf(
        "Distant" to listOf("Numb", "Withdrawn"),
        "Critical" to listOf("Dismissive", "Sceptical"),
        "Frustrated" to listOf("Annoyed", "Infuriated"),
        "Bitter" to listOf("Violated", "Indignant"),
        "Humiliated" to listOf("Ridiculed", "Disrespected"),
        "Anxious" to listOf("Overwhelmed", "Worried"),
        "Insecure" to listOf("Inadequate", "Inferior"),
        "Weak" to listOf("Worthless", "Insignificant"),
        "Rejected" to listOf("Excluded", "Persecuted"),
        "Threatened" to listOf("Nervous", "Exposed"),
        "Repelled" to listOf("Horrified", "Hesitant"),
        "Awful" to listOf("Nauseated", "Detestable"),
        "Disenchanted" to listOf("Appalled", "Revolted"),
        "Disapproving" to listOf("Judgmental", "Embarrassed"),
        "Startled" to listOf("Shocked", "Dismayed"),
        "Optimistic" to listOf("Hopeful", "Inspired"),
        "Peaceful" to listOf("Loved", "Thankful"),
        "Proud" to listOf("Successful", "Confident"),
        "Excited" to listOf("Eager", "Energetic"),
        "Powerful" to listOf("Courageous", "Creative"),
        "Hurt" to listOf("Disappointed", "Wounded"),
        "Guilty" to listOf("Ashamed", "Remorseful"),
        "Despair" to listOf("Grief", "Powerless"),
        "Vulnerable" to listOf("Victimised", "Fragile"),
        "Lonely" to listOf("Isolated", "Abandoned"),
    ),
)

/** All selectable wheels (Settings > Emotion wheel). Add new wheels here. */
val wheels: List<EmotionWheel> = listOf(willcox1982Wheel, thorpe2025Wheel, zeiger2026Wheel, infeelWheel)

fun wheelById(id: String?): EmotionWheel =
    wheels.firstOrNull { it.id == id } ?: wheels.first()

/** Core color of an emotion, searched across all wheels; gray fallback. */
fun colorOf(name: String): Long =
    wheels.firstNotNullOfOrNull { w ->
        w.cores.firstOrNull { it.name.equals(name, ignoreCase = true) }?.color
    } ?: 0xFF9AA5B1
