package com.example.data.model

import androidx.compose.ui.graphics.Color
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.IndigoAccent

enum class TenseGroup(
    val arabicTitle: String,
    val englishTitle: String,
    val subtitleAr: String,
    val accentColor: Color
) {
    PRESENT(
        arabicTitle = "المجموعة الأولى: أزمنة المضارع",
        englishTitle = "Present Tenses",
        subtitleAr = "الحقائق والعادات والأحداث الجارية أو المرتبطة بالحاضر",
        accentColor = EmeraldPrimary
    ),
    PAST(
        arabicTitle = "المجموعة الثانية: أزمنة الماضي",
        englishTitle = "Past Tenses",
        subtitleAr = "الأحداث المنتهية والمستمرة في الماضي وما سبقها",
        accentColor = GoldAccent
    ),
    FUTURE(
        arabicTitle = "المجموعة الثالثة: أزمنة المستقبل",
        englishTitle = "Future Tenses",
        subtitleAr = "التوقعات والخطط وما سيحدث أو يكتمل مستقبلاً",
        accentColor = IndigoAccent
    )
}

enum class QuestionType(val labelAr: String) {
    CHOOSE_CORRECT("اختر الإجابة الصحيحة"),
    FILL_BLANK("أكمل الفراغ"),
    CHOOSE_TENSE("اختر الزمن المناسب للجملة"),
    TO_NEGATIVE("حوّل الجملة إلى النفي"),
    TO_QUESTION("حوّل الجملة إلى سؤال"),
    FIX_ERROR("صحح الخطأ في الجملة"),
    TRANSLATE_AR_TO_EN("ترجم من العربية إلى الإنجليزية"),
    TRANSLATE_EN_TO_AR("ترجم من الإنجليزية إلى العربية"),
    ORDER_WORDS("رتب الكلمات لتكوين جملة صحيحة"),
    DISTINGUISH_TENSES("ميّز بين زمنين متشابهين")
}

data class LessonStructure(
    val formula: String,
    val subjectNote: String,
    val auxiliaryNote: String,
    val verbFormNote: String,
    val objectNote: String,
    val detailedRuleAr: String
)

data class ExampleItem(
    val english: String,
    val arabic: String,
    val explanation: String
)

data class SignalWordItem(
    val word: String,
    val arabicMeaning: String,
    val exampleEn: String,
    val exampleAr: String
)

data class CommonMistakeItem(
    val wrongSentence: String,
    val correctSentence: String,
    val reasonAr: String
)

data class TenseComparisonItem(
    val comparedTenseId: Int,
    val comparedTenseTitle: String,
    val summaryDifferenceAr: String,
    val whenToUseThisAr: String,
    val whenToUseOtherAr: String,
    val thisExampleEn: String,
    val thisExampleAr: String,
    val otherExampleEn: String,
    val otherExampleAr: String
)

data class QuizQuestion(
    val id: String,
    val lessonId: Int,
    val promptAr: String,
    val sentenceEn: String? = null,
    val options: List<String> = emptyList(),
    val correctIndex: Int = 0,
    val explanationAr: String,
    val questionType: QuestionType,
    val orderedWords: List<String> = emptyList()
)

data class TenseLesson(
    val id: Int,
    val group: TenseGroup,
    val englishName: String,
    val arabicName: String,
    val taglineAr: String,
    val introMeaningAr: String,
    val introWhenToUseAr: List<String>,
    val introWhyUseAr: String,
    val dailyLifeExamples: List<Pair<String, String>>,
    val structure: LessonStructure,
    val affirmativeExamples: List<ExampleItem>,
    val negativeRuleAr: String,
    val negativeExamples: List<ExampleItem>,
    val questionRuleAr: String,
    val questionExamples: List<ExampleItem>,
    val signalWords: List<SignalWordItem>,
    val commonMistakes: List<CommonMistakeItem>,
    val comparison: TenseComparisonItem,
    val quizQuestions: List<QuizQuestion>
)

data class AcademyBadge(
    val id: String,
    val titleAr: String,
    val descriptionAr: String,
    val xpBonus: Int,
    val iconName: String,
    val isSecret: Boolean = false
)

data class StudentTitle(
    val id: String,
    val titleAr: String,
    val requirementAr: String,
    val congratsMessageAr: String,
    val badgeColorHex: Long
)

data class AcademyLevel(
    val levelNumber: Int,
    val titleAr: String,
    val minXp: Int,
    val nextLevelXp: Int
)
