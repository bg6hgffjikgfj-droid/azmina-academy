package com.example.data.curriculum

import com.example.data.model.QuestionType
import com.example.data.model.QuizQuestion
import com.example.data.model.SignalWordItem
import com.example.data.model.TenseGroup
import com.example.data.model.TenseLesson
import java.util.Random

data class DictionarySignalEntry(
    val lessonId: Int,
    val tenseArabic: String,
    val tenseEnglish: String,
    val group: TenseGroup,
    val item: SignalWordItem
)

data class CuratedComparisonPair(
    val titleAr: String,
    val firstLessonId: Int,
    val secondLessonId: Int,
    val keyRuleAr: String,
    val miniQuiz: List<QuizQuestion>
)

object CurriculumRepository {

    private val expandedQuizzes: Map<Int, List<QuizQuestion>> by lazy {
        PresentQuizzesBank.questionsByLesson +
            PastQuizzesBank.questionsByLesson +
            FutureQuizzesBank.questionsByLesson
    }

    val allLessons: List<TenseLesson> by lazy {
        val raw = PresentTensesLessons.lessons +
            PastTensesLessons.lessons +
            FutureTensesLessons.lessons
        raw.map { lesson ->
            lesson.copy(quizQuestions = expandedQuizzes[lesson.id] ?: lesson.quizQuestions)
        }
    }

    fun getLessonById(id: Int): TenseLesson =
        allLessons.firstOrNull { it.id == id } ?: allLessons.first()

    fun getLessonsByGroup(group: TenseGroup): List<TenseLesson> =
        allLessons.filter { it.group == group }

    fun getQuestionsByIds(ids: List<String>): List<QuizQuestion> {
        val byId = allLessons.flatMap { it.quizQuestions }.associateBy { it.id }
        return ids.mapNotNull { byId[it] }.distinctBy { it.id }
    }

    val signalWordsDictionary: List<DictionarySignalEntry> by lazy {
        allLessons.flatMap { lesson ->
            lesson.signalWords.map { signal ->
                DictionarySignalEntry(
                    lessonId = lesson.id,
                    tenseArabic = lesson.arabicName,
                    tenseEnglish = lesson.englishName,
                    group = lesson.group,
                    item = signal
                )
            }
        }
    }

    val curatedComparisons: List<CuratedComparisonPair> = listOf(
        CuratedComparisonPair(
            titleAr = "Present Simple vs Present Continuous",
            firstLessonId = 1,
            secondLessonId = 2,
            keyRuleAr = "المضارع البسيط للعادات اليومية والحقائق الثابتة، بينما المضارع المستمر للأحداث الجارية الآن ومؤقتاً.",
            miniQuiz = listOf(
                QuizQuestion(
                    id = "cmp_1_2_a", lessonId = 1,
                    promptAr = "اختر الصيغة الصحيحة: انظر! الطفل يبكي الآن.",
                    sentenceEn = "Look! The baby ___ right now.",
                    options = listOf("cries", "is crying", "cried", "cry"),
                    correctIndex = 1,
                    explanationAr = "وجود Look! و right now يدل على حدث يقع لحظة الكلام فنستخدم المضارع المستمر.",
                    questionType = QuestionType.DISTINGUISH_TENSES
                ),
                QuizQuestion(
                    id = "cmp_1_2_b", lessonId = 1,
                    promptAr = "اختر الصيغة الصحيحة لعادة صباحية:",
                    sentenceEn = "My father always ___ coffee before work.",
                    options = listOf("is drinking", "drinks", "drink", "drank"),
                    correctIndex = 1,
                    explanationAr = "كلمة always تدل على عادة متكررة يومياً لذا نختار المضارع البسيط drinks.",
                    questionType = QuestionType.DISTINGUISH_TENSES
                )
            )
        ),
        CuratedComparisonPair(
            titleAr = "Present Perfect vs Past Simple",
            firstLessonId = 3,
            secondLessonId = 5,
            keyRuleAr = "وجود وقت محدد انتهى في الماضي (yesterday, 2020) يعني الماضي البسيط، أما النتيجة الحالية دون وقت فتعني المضارع التام.",
            miniQuiz = listOf(
                QuizQuestion(
                    id = "cmp_3_5_a", lessonId = 3,
                    promptAr = "اختر الصيغة الصحيحة مع وجود yesterday:",
                    sentenceEn = "I ___ my old friend yesterday.",
                    options = listOf("have met", "met", "meet", "has met"),
                    correctIndex = 1,
                    explanationAr = "كلمة yesterday تحدد وقتاً ماضياً انتهى، فنستخدم الماضي البسيط met.",
                    questionType = QuestionType.DISTINGUISH_TENSES
                ),
                QuizQuestion(
                    id = "cmp_3_5_b", lessonId = 3,
                    promptAr = "اختر الصيغة الصحيحة لخبرة دون تحديد وقت:",
                    sentenceEn = "___ you ever visited Cairo?",
                    options = listOf("Did", "Have", "Are", "Were"),
                    correctIndex = 1,
                    explanationAr = "السؤال عن التجربة الحياتية بـ ever بدون وقت محدد يستخدم المضارع التام Have.",
                    questionType = QuestionType.DISTINGUISH_TENSES
                )
            )
        ),
        CuratedComparisonPair(
            titleAr = "Present Perfect vs Present Perfect Continuous",
            firstLessonId = 3,
            secondLessonId = 4,
            keyRuleAr = "المضارع التام يركز على الكمية والإنجاز المكتمل، بينما التام المستمر يركز على طول المدة واستمرار الجهد.",
            miniQuiz = listOf(
                QuizQuestion(
                    id = "cmp_3_4_a", lessonId = 4,
                    promptAr = "اختر الصيغة الصحيحة مع ذكر الكمية المنجزة:",
                    sentenceEn = "She has ___ five emails this morning.",
                    options = listOf("been writing", "written", "writing", "wrote"),
                    correctIndex = 1,
                    explanationAr = "ذكر العدد المنجز (five emails) يتطلب المضارع التام البسيط written.",
                    questionType = QuestionType.DISTINGUISH_TENSES
                ),
                QuizQuestion(
                    id = "cmp_3_4_b", lessonId = 4,
                    promptAr = "اختر الصيغة الصحيحة للتركيز على المدة:",
                    sentenceEn = "We ___ for the bus for 45 minutes!",
                    options = listOf("have been waiting", "wait", "waited", "are wait"),
                    correctIndex = 0,
                    explanationAr = "التركيز على طول مدة الانتظار المستمر حتى الآن يستخدم have been waiting.",
                    questionType = QuestionType.DISTINGUISH_TENSES
                )
            )
        ),
        CuratedComparisonPair(
            titleAr = "Past Simple vs Past Continuous",
            firstLessonId = 5,
            secondLessonId = 6,
            keyRuleAr = "الحدث الطويل المستمر في الماضي هو الماضي المستمر، والحدث السريع القاطع له هو الماضي البسيط.",
            miniQuiz = listOf(
                QuizQuestion(
                    id = "cmp_5_6_a", lessonId = 6,
                    promptAr = "أكمل الجملة بالحدث المستمر:",
                    sentenceEn = "While I ___ dinner, the doorbell rang.",
                    options = listOf("cooked", "was cooking", "cook", "have cooked"),
                    correctIndex = 1,
                    explanationAr = "بعد While نضع الحدث الطويل المستمر (was cooking) الذي قطعه رنين الجرس.",
                    questionType = QuestionType.DISTINGUISH_TENSES
                ),
                QuizQuestion(
                    id = "cmp_5_6_b", lessonId = 5,
                    promptAr = "أكمل الجملة بالحدث القاطع السريع:",
                    sentenceEn = "They were watching TV when the lights ___ out.",
                    options = listOf("were going", "went", "go", "have gone"),
                    correctIndex = 1,
                    explanationAr = "الحدث المفاجئ الذي قطع المشاهدة يُصاغ في الماضي البسيط went.",
                    questionType = QuestionType.DISTINGUISH_TENSES
                )
            )
        ),
        CuratedComparisonPair(
            titleAr = "Past Perfect vs Past Simple",
            firstLessonId = 7,
            secondLessonId = 5,
            keyRuleAr = "عند وقوع حدثين في الماضي، الحدث الأقدم يكون ماضياً تاماً (had + V3)، والأحدث يكون ماضياً بسيطاً.",
            miniQuiz = listOf(
                QuizQuestion(
                    id = "cmp_7_5_a", lessonId = 7,
                    promptAr = "اختر صيغة الحدث الأقدم:",
                    sentenceEn = "When we got to the station, the train ___ already left.",
                    options = listOf("has", "had", "was", "did"),
                    correctIndex = 1,
                    explanationAr = "مغادرة القطار سبقت وصولنا في الماضي، لذا نستخدم had left.",
                    questionType = QuestionType.DISTINGUISH_TENSES
                ),
                QuizQuestion(
                    id = "cmp_7_5_b", lessonId = 7,
                    promptAr = "أكمل الجملة بالحدث الثاني (الأحدث):",
                    sentenceEn = "After she had eaten, she ___ to bed.",
                    options = listOf("had gone", "went", "goes", "going"),
                    correctIndex = 1,
                    explanationAr = "الحدث الثاني بعد انتهاء الأكل يأتي في الماضي البسيط went.",
                    questionType = QuestionType.DISTINGUISH_TENSES
                )
            )
        ),
        CuratedComparisonPair(
            titleAr = "Future Simple vs Present Continuous",
            firstLessonId = 9,
            secondLessonId = 2,
            keyRuleAr = "المستقبل البسيط (will) للقرارات السريعة والتوقعات، أما المضارع المستمر فيُستخدم للترتيبات والمواعيد الشخصية المحجوزة مسبقاً.",
            miniQuiz = listOf(
                QuizQuestion(
                    id = "cmp_9_2_a", lessonId = 9,
                    promptAr = "اختر الصيغة الصحيحة لقرار مفاجئ الآن:",
                    sentenceEn = "Someone is knocking! I ___ open the door.",
                    options = listOf("am opening", "will", "opened", "have opened"),
                    correctIndex = 1,
                    explanationAr = "القرار السريع المتخذ لحظة الكلام يستخدم will.",
                    questionType = QuestionType.DISTINGUISH_TENSES
                ),
                QuizQuestion(
                    id = "cmp_9_2_b", lessonId = 9,
                    promptAr = "اختر الصيغة الصحيحة لخطة مرتبة ومحجوزة:",
                    sentenceEn = "We bought the tickets; we ___ to Cairo tomorrow at 9.",
                    options = listOf("will be fly", "are flying", "flew", "flies"),
                    correctIndex = 1,
                    explanationAr = "وجود ترتيب وحجز مسبق (bought the tickets) يستخدم المضارع المستمر are flying.",
                    questionType = QuestionType.DISTINGUISH_TENSES
                )
            )
        ),
        CuratedComparisonPair(
            titleAr = "Future Perfect vs Future Perfect Continuous",
            firstLessonId = 11,
            secondLessonId = 12,
            keyRuleAr = "المستقبل التام يركز على النتيجة المكتملة قبل موعد مستقبلي، بينما المستقبل التام المستمر يقيس طول المدة المستمرة حتى ذلك الموعد.",
            miniQuiz = listOf(
                QuizQuestion(
                    id = "cmp_11_12_a", lessonId = 11,
                    promptAr = "اختر الصيغة الصحيحة لإنجاز مكتمل:",
                    sentenceEn = "By Friday, I will have ___ all 12 lessons.",
                    options = listOf("been finishing", "finished", "finishing", "finish"),
                    correctIndex = 1,
                    explanationAr = "التركيز على إتمام العدد (all 12 lessons) يستخدم المستقبل التام البسيط finished.",
                    questionType = QuestionType.DISTINGUISH_TENSES
                ),
                QuizQuestion(
                    id = "cmp_11_12_b", lessonId = 12,
                    promptAr = "اختر الصيغة الصحيحة لقياس المدة المستمرة:",
                    sentenceEn = "By next June, she will have ___ here for 5 years.",
                    options = listOf("been working", "worked only", "works", "working"),
                    correctIndex = 0,
                    explanationAr = "قياس مدة العمل المتواصل (for 5 years) حتى موعد مستقبلي يستخدم will have been working.",
                    questionType = QuestionType.DISTINGUISH_TENSES
                )
            )
        )
    )

    fun getDailyChallengeQuestions(dateKey: String): List<QuizQuestion> {
        val allQuestions = allLessons.flatMap { it.quizQuestions }
        val seed = dateKey.hashCode().toLong()
        return allQuestions.shuffled(Random(seed)).distinctBy { it.id }.take(10)
    }

    fun getComprehensiveQuizQuestions(): List<QuizQuestion> {
        // Pick 2 distinct questions from each of the 12 lessons = 24 questions, shuffled
        return allLessons.flatMap { lesson ->
            lesson.quizQuestions.shuffled().take(2)
        }.distinctBy { it.id }.shuffled()
    }

    fun getGroupQuizQuestions(group: TenseGroup): List<QuizQuestion> {
        // 4 questions per tense in the group = 16 questions, shuffled
        return getLessonsByGroup(group)
            .flatMap { it.quizQuestions.shuffled().take(4) }
            .distinctBy { it.id }
            .shuffled()
    }

    fun getQuickPracticeQuestions(): List<QuizQuestion> {
        return allLessons.flatMap { it.quizQuestions }.distinctBy { it.id }.shuffled().take(12)
    }
}
