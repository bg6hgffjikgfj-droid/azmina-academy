package com.example.data.local

data class AcademyBackupData(
    val stats: StudentStatsEntity,
    val lessonProgress: List<LessonProgressEntity>,
    val quizAttempts: List<QuizAttemptEntity>,
    val dailyChallenges: List<DailyChallengeEntity>,
    val awardedQuestionIds: List<String>,
    val wrongQuestions: List<WrongQuestionEntity>,
    val followSystemTheme: Boolean,
    val darkModeEnabled: Boolean,
    val ttsSpeechRate: Float
)

object BackupManager {
    private const val BACKUP_FORMAT_ID = "english_tenses_academy_backup"
    private const val BACKUP_VERSION = 1

    fun serializeToJson(data: AcademyBackupData): String {
        val root = linkedMapOf<String, Any?>(
            "format" to BACKUP_FORMAT_ID,
            "version" to BACKUP_VERSION,
            "exportedAt" to System.currentTimeMillis(),
            "stats" to linkedMapOf<String, Any?>(
                "studentName" to data.stats.studentName,
                "totalXp" to data.stats.totalXp,
                "currentStreak" to data.stats.currentStreak,
                "bestStreak" to data.stats.bestStreak,
                "lastActiveDate" to data.stats.lastActiveDate,
                "lastActivityTaskDate" to data.stats.lastActivityTaskDate,
                "lastWheelDate" to data.stats.lastWheelDate,
                "lastWheelRewardLabel" to data.stats.lastWheelRewardLabel,
                "openedChests" to data.stats.openedChests,
                "unlockedBadgeIds" to data.stats.unlockedBadgeIds,
                "unlockedTitleIds" to data.stats.unlockedTitleIds,
                "orderWordsSolved" to data.stats.orderWordsSolved,
                "allTensesBonusAwarded" to data.stats.allTensesBonusAwarded,
                "comprehensiveRewardedTypes" to data.stats.comprehensiveRewardedTypes
            ),
            "preferences" to linkedMapOf<String, Any?>(
                "followSystemTheme" to data.followSystemTheme,
                "darkModeEnabled" to data.darkModeEnabled,
                "ttsSpeechRate" to data.ttsSpeechRate.toDouble()
            ),
            "lessonProgress" to data.lessonProgress.map { lp ->
                linkedMapOf<String, Any?>(
                    "lessonId" to lp.lessonId,
                    "isCompleted" to lp.isCompleted,
                    "bestQuizScore" to lp.bestQuizScore,
                    "starsEarned" to lp.starsEarned,
                    "attemptsCount" to lp.attemptsCount,
                    "sectionsReadMask" to lp.sectionsReadMask,
                    "lastStudiedAt" to lp.lastStudiedAt,
                    "lessonPassXpRewarded" to lp.lessonPassXpRewarded,
                    "hundredPercentRewarded" to lp.hundredPercentRewarded
                )
            },
            "quizAttempts" to data.quizAttempts.map { qa ->
                val map = linkedMapOf<String, Any?>(
                    "quizTitle" to qa.quizTitle,
                    "quizType" to qa.quizType,
                    "scorePercent" to qa.scorePercent,
                    "totalQuestions" to qa.totalQuestions,
                    "correctAnswers" to qa.correctAnswers,
                    "passed" to qa.passed,
                    "xpEarned" to qa.xpEarned,
                    "isSpeedMode" to qa.isSpeedMode,
                    "timestamp" to qa.timestamp
                )
                if (qa.lessonId != null) {
                    map["lessonId"] = qa.lessonId
                }
                map
            },
            "dailyChallenges" to data.dailyChallenges.map { dc ->
                linkedMapOf<String, Any?>(
                    "dateKey" to dc.dateKey,
                    "completed" to dc.completed,
                    "scorePercent" to dc.scorePercent,
                    "totalQuestions" to dc.totalQuestions,
                    "xpEarned" to dc.xpEarned
                )
            },
            "awardedQuestionIds" to data.awardedQuestionIds,
            "wrongQuestions" to data.wrongQuestions.map { wq ->
                linkedMapOf<String, Any?>(
                    "questionId" to wq.questionId,
                    "lessonId" to wq.lessonId,
                    "wrongCount" to wq.wrongCount,
                    "lastMissedAt" to wq.lastMissedAt
                )
            }
        )
        return encodeJson(root)
    }

    @Suppress("UNCHECKED_CAST")
    fun deserializeFromJson(jsonString: String): Result<AcademyBackupData> = runCatching {
        val root = JsonCodec.parse(jsonString) as? Map<String, Any?>
            ?: error("صيغة الملف غير صالحة.")
        val format = root.str("format")
        require(format == BACKUP_FORMAT_ID) { "صيغة ملف النسخة الاحتياطية غير صالحة." }

        val statsMap = root["stats"] as? Map<String, Any?> ?: error("بيانات الطالب مفقودة.")
        val stats = StudentStatsEntity(
            id = 1,
            studentName = statsMap.str("studentName", "طالب الأكاديمية").ifBlank { "طالب الأكاديمية" },
            totalXp = statsMap.int("totalXp", 0).coerceAtLeast(0),
            currentStreak = statsMap.int("currentStreak", 0).coerceAtLeast(0),
            bestStreak = statsMap.int("bestStreak", 0).coerceAtLeast(0),
            lastActiveDate = statsMap.str("lastActiveDate"),
            lastActivityTaskDate = statsMap.str("lastActivityTaskDate"),
            lastWheelDate = statsMap.str("lastWheelDate"),
            lastWheelRewardLabel = statsMap.str("lastWheelRewardLabel"),
            openedChests = statsMap.str("openedChests"),
            unlockedBadgeIds = statsMap.str("unlockedBadgeIds"),
            unlockedTitleIds = statsMap.str("unlockedTitleIds"),
            orderWordsSolved = statsMap.int("orderWordsSolved", 0).coerceAtLeast(0),
            allTensesBonusAwarded = statsMap.bool("allTensesBonusAwarded", false),
            comprehensiveRewardedTypes = statsMap.str("comprehensiveRewardedTypes")
        )

        val prefsMap = root["preferences"] as? Map<String, Any?>
        val followSystem = prefsMap?.bool("followSystemTheme", true) ?: true
        val darkMode = prefsMap?.bool("darkModeEnabled", false) ?: false
        val ttsRate = (prefsMap?.double("ttsSpeechRate", 0.9) ?: 0.9).toFloat().coerceIn(0.6f, 1.2f)

        val lessonProgress = (root["lessonProgress"] as? List<Any?>).orEmpty().mapNotNull { item ->
            val obj = item as? Map<String, Any?> ?: return@mapNotNull null
            val lid = obj.int("lessonId", -1)
            if (lid in 1..12) {
                LessonProgressEntity(
                    lessonId = lid,
                    isCompleted = obj.bool("isCompleted", false),
                    bestQuizScore = obj.int("bestQuizScore", 0).coerceIn(0, 100),
                    starsEarned = obj.int("starsEarned", 0).coerceIn(0, 3),
                    attemptsCount = obj.int("attemptsCount", 0).coerceAtLeast(0),
                    sectionsReadMask = obj.int("sectionsReadMask", 0),
                    lastStudiedAt = obj.long("lastStudiedAt", 0L),
                    lessonPassXpRewarded = obj.bool("lessonPassXpRewarded", false),
                    hundredPercentRewarded = obj.bool("hundredPercentRewarded", false)
                )
            } else null
        }

        val quizAttempts = (root["quizAttempts"] as? List<Any?>).orEmpty().mapNotNull { item ->
            val obj = item as? Map<String, Any?> ?: return@mapNotNull null
            val title = obj.str("quizTitle")
            val type = obj.str("quizType")
            if (title.isBlank() || type.isBlank()) return@mapNotNull null
            QuizAttemptEntity(
                quizTitle = title,
                quizType = type,
                lessonId = obj["lessonId"]?.let { (it as? Number)?.toInt() },
                scorePercent = obj.int("scorePercent", 0).coerceIn(0, 100),
                totalQuestions = obj.int("totalQuestions", 1).coerceAtLeast(1),
                correctAnswers = obj.int("correctAnswers", 0).coerceAtLeast(0),
                passed = obj.bool("passed", false),
                xpEarned = obj.int("xpEarned", 0).coerceAtLeast(0),
                isSpeedMode = obj.bool("isSpeedMode", false),
                timestamp = obj.long("timestamp", System.currentTimeMillis())
            )
        }

        val dailyChallenges = (root["dailyChallenges"] as? List<Any?>).orEmpty().mapNotNull { item ->
            val obj = item as? Map<String, Any?> ?: return@mapNotNull null
            val dateKey = obj.str("dateKey")
            if (dateKey.isBlank()) return@mapNotNull null
            DailyChallengeEntity(
                dateKey = dateKey,
                completed = obj.bool("completed", false),
                scorePercent = obj.int("scorePercent", 0).coerceIn(0, 100),
                totalQuestions = obj.int("totalQuestions", 0).coerceAtLeast(0),
                xpEarned = obj.int("xpEarned", 0).coerceAtLeast(0)
            )
        }

        val awardedIds = (root["awardedQuestionIds"] as? List<Any?>).orEmpty()
            .mapNotNull { (it as? String)?.takeIf { s -> s.isNotBlank() } }

        val wrongQuestions = (root["wrongQuestions"] as? List<Any?>).orEmpty().mapNotNull { item ->
            val obj = item as? Map<String, Any?> ?: return@mapNotNull null
            val qId = obj.str("questionId")
            if (qId.isBlank()) return@mapNotNull null
            WrongQuestionEntity(
                questionId = qId,
                lessonId = obj.int("lessonId", 1),
                wrongCount = obj.int("wrongCount", 1).coerceAtLeast(1),
                lastMissedAt = obj.long("lastMissedAt", System.currentTimeMillis())
            )
        }

        AcademyBackupData(
            stats = stats,
            lessonProgress = lessonProgress,
            quizAttempts = quizAttempts,
            dailyChallenges = dailyChallenges,
            awardedQuestionIds = awardedIds,
            wrongQuestions = wrongQuestions,
            followSystemTheme = followSystem,
            darkModeEnabled = darkMode,
            ttsSpeechRate = ttsRate
        )
    }

    private fun Map<String, Any?>.str(key: String, default: String = ""): String =
        (this[key] as? String) ?: default

    private fun Map<String, Any?>.int(key: String, default: Int = 0): Int =
        (this[key] as? Number)?.toInt() ?: default

    private fun Map<String, Any?>.long(key: String, default: Long = 0L): Long =
        (this[key] as? Number)?.toLong() ?: default

    private fun Map<String, Any?>.double(key: String, default: Double = 0.0): Double =
        (this[key] as? Number)?.toDouble() ?: default

    private fun Map<String, Any?>.bool(key: String, default: Boolean = false): Boolean =
        (this[key] as? Boolean) ?: default

    private fun encodeJson(value: Any?): String {
        val sb = StringBuilder()
        writeJsonValue(sb, value)
        return sb.toString()
    }

    private fun writeJsonValue(sb: StringBuilder, value: Any?) {
        when (value) {
            null -> sb.append("null")
            is Boolean, is Number -> sb.append(value.toString())
            is String -> writeJsonString(sb, value)
            is Map<*, *> -> {
                sb.append('{')
                var first = true
                for ((k, v) in value) {
                    if (!first) sb.append(',')
                    first = false
                    writeJsonString(sb, k.toString())
                    sb.append(':')
                    writeJsonValue(sb, v)
                }
                sb.append('}')
            }
            is Iterable<*> -> {
                sb.append('[')
                var first = true
                for (item in value) {
                    if (!first) sb.append(',')
                    first = false
                    writeJsonValue(sb, item)
                }
                sb.append(']')
            }
            else -> writeJsonString(sb, value.toString())
        }
    }

    private fun writeJsonString(sb: StringBuilder, str: String) {
        sb.append('"')
        for (ch in str) {
            when (ch) {
                '"' -> sb.append("\\\"")
                '\\' -> sb.append("\\\\")
                '\b' -> sb.append("\\b")
                '\u000C' -> sb.append("\\f")
                '\n' -> sb.append("\\n")
                '\r' -> sb.append("\\r")
                '\t' -> sb.append("\\t")
                else -> {
                    if (ch.code < 0x20) {
                        sb.append(String.format("\\u%04x", ch.code))
                    } else {
                        sb.append(ch)
                    }
                }
            }
        }
        sb.append('"')
    }

    private class JsonCodec(private val src: String) {
        private var pos = 0

        companion object {
            fun parse(input: String): Any? {
                val parser = JsonCodec(input)
                val value = parser.readValue()
                parser.skipWs()
                require(parser.pos == input.length) { "Unexpected trailing characters" }
                return value
            }
        }

        private fun skipWs() {
            while (pos < src.length && src[pos].isWhitespace()) pos++
        }

        private fun readValue(): Any? {
            skipWs()
            require(pos < src.length) { "Unexpected end of JSON" }
            return when (val ch = src[pos]) {
                '{' -> readObject()
                '[' -> readArray()
                '"' -> readString()
                't', 'f' -> readBoolean()
                'n' -> readNull()
                '-', in '0'..'9' -> readNumber()
                else -> error("Unexpected char: $ch")
            }
        }

        private fun readObject(): Map<String, Any?> {
            pos++ // '{'
            val map = linkedMapOf<String, Any?>()
            skipWs()
            if (pos < src.length && src[pos] == '}') {
                pos++
                return map
            }
            while (true) {
                skipWs()
                val key = readString()
                skipWs()
                require(pos < src.length && src[pos] == ':') { "Expected ':'" }
                pos++
                map[key] = readValue()
                skipWs()
                require(pos < src.length) { "Unterminated object" }
                when (src[pos]) {
                    ',' -> pos++
                    '}' -> {
                        pos++
                        return map
                    }
                    else -> error("Expected ',' or '}'")
                }
            }
        }

        private fun readArray(): List<Any?> {
            pos++ // '['
            val list = mutableListOf<Any?>()
            skipWs()
            if (pos < src.length && src[pos] == ']') {
                pos++
                return list
            }
            while (true) {
                list.add(readValue())
                skipWs()
                require(pos < src.length) { "Unterminated array" }
                when (src[pos]) {
                    ',' -> pos++
                    ']' -> {
                        pos++
                        return list
                    }
                    else -> error("Expected ',' or ']'")
                }
            }
        }

        private fun readString(): String {
            require(pos < src.length && src[pos] == '"') { "Expected '\"'" }
            pos++
            val sb = StringBuilder()
            while (pos < src.length) {
                val ch = src[pos++]
                if (ch == '"') return sb.toString()
                if (ch == '\\') {
                    require(pos < src.length) { "Unterminated escape" }
                    when (val esc = src[pos++]) {
                        '"' -> sb.append('"')
                        '\\' -> sb.append('\\')
                        '/' -> sb.append('/')
                        'b' -> sb.append('\b')
                        'f' -> sb.append('\u000C')
                        'n' -> sb.append('\n')
                        'r' -> sb.append('\r')
                        't' -> sb.append('\t')
                        'u' -> {
                            require(pos + 4 <= src.length) { "Invalid unicode escape" }
                            val hex = src.substring(pos, pos + 4)
                            pos += 4
                            sb.append(hex.toInt(16).toChar())
                        }
                        else -> error("Invalid escape: \\$esc")
                    }
                } else {
                    sb.append(ch)
                }
            }
            error("Unterminated string")
        }

        private fun readBoolean(): Boolean {
            return if (src.startsWith("true", pos)) {
                pos += 4
                true
            } else if (src.startsWith("false", pos)) {
                pos += 5
                false
            } else {
                error("Invalid boolean")
            }
        }

        private fun readNull(): Any? {
            require(src.startsWith("null", pos)) { "Invalid null" }
            pos += 4
            return null
        }

        private fun readNumber(): Number {
            val start = pos
            if (src[pos] == '-') pos++
            while (pos < src.length && src[pos].isDigit()) pos++
            var isFloat = false
            if (pos < src.length && src[pos] == '.') {
                isFloat = true
                pos++
                while (pos < src.length && src[pos].isDigit()) pos++
            }
            if (pos < src.length && (src[pos] == 'e' || src[pos] == 'E')) {
                isFloat = true
                pos++
                if (pos < src.length && (src[pos] == '+' || src[pos] == '-')) pos++
                while (pos < src.length && src[pos].isDigit()) pos++
            }
            val raw = src.substring(start, pos)
            return if (isFloat) raw.toDouble() else raw.toLong()
        }
    }
}
