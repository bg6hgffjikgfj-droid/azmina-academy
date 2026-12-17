package com.example.data.curriculum

import com.example.data.model.CommonMistakeItem
import com.example.data.model.ExampleItem
import com.example.data.model.LessonStructure
import com.example.data.model.QuestionType
import com.example.data.model.QuizQuestion
import com.example.data.model.SignalWordItem
import com.example.data.model.TenseComparisonItem
import com.example.data.model.TenseGroup
import com.example.data.model.TenseLesson

object PastTensesLessons {

    val lessons: List<TenseLesson> = listOf(
        // ==================== LESSON 5: PAST SIMPLE ====================
        TenseLesson(
            id = 5,
            group = TenseGroup.PAST,
            englishName = "Past Simple",
            arabicName = "الماضي البسيط",
            taglineAr = "زمن الأحداث المكتملة والمنتهية في وقت محدد بالماضي",
            introMeaningAr = "الماضي البسيط يعبر عن فعل وقع وانتهى تماماً في الماضي في وقت معروف أو محدد (مثل: أمس، الأسبوع الماضي، عام 2015).",
            introWhenToUseAr = listOf(
                "حدث بدأ وانتهى في الماضي في وقت محدد (مثل: زرت صديقي أمس).",
                "سرد القصص والأحداث المتتابعة في الماضي (مثل: استيقظت، صليت، وذهبت للعمل).",
                "عادات قديمة في الماضي لم تعد تفعلها الآن (مثل: عندما كنت صغيراً لعبت كثيراً).",
                "أفعال قصيرة وقاطعة في الماضي."
            ),
            introWhyUseAr = "نستخدمه لنحكي عن ذكرياتنا وأخبارنا وما أنجزناه في وقت مضى وانقضى.",
            dailyLifeExamples = listOf(
                "I visited my grandmother yesterday." to "زرتُ جدتي أمس.",
                "She bought a new phone last week." to "اشترت هاتفاً جديداً الأسبوع الماضي.",
                "They watched a great movie on Friday." to "شاهدوا فيلماً رائعاً يوم الجمعة."
            ),
            structure = LessonStructure(
                formula = "Subject + Verb (V2: -ed / irregular) + Object",
                subjectNote = "الفاعل: جميع الضمائر (I, He, She, It, You, We, They) تأخذ نفس شكل الفعل الماضي تماماً بدون أي تفرقة!",
                auxiliaryNote = "الفعل المساعد: لا يظهر في الإثبات، أما في النفي والسؤال فنستخدم (did) لجميع الضمائر بدون استثناء.",
                verbFormNote = "شكل الفعل: التصريف الثاني (V2). الأفعال المنتظمة نضيف لها (d / ed / ied) مثل (worked, studied)، والأفعال الشاذة تحفظ شكلها مثل (go -> went, eat -> ate, see -> saw).",
                objectNote = "المفعول به متبوعاً غالباً بوقت ماضٍ مثل (yesterday, last night, two days ago).",
                detailedRuleAr = "القاعدة الذهبية للماضي البسيط: بمجرد أن تدخل (did) أو (didn't) إلى الجملة، يعود الفعل فوراً إلى شكله الأصلي (المصدر V1) ولا يبقى في الماضي!"
            ),
            affirmativeExamples = listOf(
                ExampleItem("I finished my homework two hours ago.", "أنهيت واجبي قبل ساعتين.", "حدث انتهى تماماً في الماضي مع كلمة ago."),
                ExampleItem("She cooked a wonderful meal yesterday.", "طبخت وجبة رائعة أمس.", "فعل منتظم cooked أضفنا له ed مع yesterday."),
                ExampleItem("They went to Alexandria last summer.", "ذهبوا إلى الإسكندرية الصيف الماضي.", "went هو التصريف الثاني الشاذ للفعل go."),
                ExampleItem("He studied hard for the final exam.", "ذاكر بجد للامتحان النهائي.", "انتهى study بـ y بعد ساكن فصار studied."),
                ExampleItem("We saw a huge rainbow after the rain.", "رأينا قوس قزح ضخماً بعد المطر.", "saw هو الماضي الشاذ للفعل see."),
                ExampleItem("Omar bought a new laptop on Monday.", "اشترى عمر حاسوباً محمولاً جديداً يوم الاثنين.", "bought هو الماضي من buy في يوم محدد مضى."),
                ExampleItem("My uncle lived in Cairo in 2015.", "عاش عمي في القاهرة عام 2015.", "سنة ماضية منتهية (2015) تدل على الماضي البسيط."),
                ExampleItem("The train arrived ten minutes early.", "وصل القطار مبكراً بعشر دقائق.", "حدث قصير تم وانتهى في الماضي."),
                ExampleItem("I wrote three emails this morning.", "كتبت ثلاث رسائل بريد إلكتروني هذا الصباح.", "الصباح انتهى ونحن الآن في المساء."),
                ExampleItem("You helped me a lot last week.", "ساعدتني كثيراً الأسبوع الماضي.", "فعل منتظم helped في الماضي البسيط.")
            ),
            negativeRuleAr = "للنفي نضع (did not / didn't) قبل الفعل، ونُرجع الفعل إلى التصريف الأول (المصدر) مع كل الضمائر (مفرد وجمع).",
            negativeExamples = listOf(
                ExampleItem("I didn't go to work yesterday.", "لم أذهب إلى العمل أمس.", "بعد didn't عاد الفعل went إلى أصله go."),
                ExampleItem("She didn't call me last night.", "هي لم تتصل بي الليلة الماضية.", "استخدمنا didn't + المصدر call."),
                ExampleItem("They didn't watch the match.", "هم لم يشاهدوا المباراة.", "نفي فعل ماضٍ مع They باستخدام didn't."),
                ExampleItem("He didn't eat breakfast this morning.", "هو لم يتناول الفطور هذا الصباح.", "didn't + المصدر eat وليس ate."),
                ExampleItem("We didn't have enough time.", "لم يكن لدينا وقت كافٍ.", "نفي الفعل have باستخدام didn't have."),
                ExampleItem("The shop didn't open yesterday.", "المحل لم يفتح أمس.", "نفي حدث يوم أمس مع The shop."),
                ExampleItem("Salma didn't buy the red dress.", "لم تشترِ سلمى الفستان الأحمر.", "didn't + المصدر buy."),
                ExampleItem("You didn't tell me about the meeting.", "أنت لم تخبرني عن الاجتماع.", "didn't + المصدر tell."),
                ExampleItem("It didn't rain at all last month.", "لم تمطر إطلاقاً الشهر الماضي.", "نفي حالة جوية في الشهر الماضي."),
                ExampleItem("My friends didn't arrive on time.", "لم يصل أصدقائي في الموعد.", "didn't + المصدر arrive.")
            ),
            questionRuleAr = "لتكوين السؤال نبدأ بـ (Did) قبل الفاعل، ثم الفعل في التصريف الأول (المصدر). ومع كلمات الاستفهام نضعها قبل Did مثل (Where did you go?).",
            questionExamples = listOf(
                ExampleItem("Did you sleep well last night?", "هل نمت جيداً الليلة الماضية؟", "Yes, I did. / نعم، نمت جيداً."),
                ExampleItem("Did she pass the driving test?", "هل نجحت في اختبار القيادة؟", "Yes, she passed on her first try! / نعم، نجحت من أول محاولة!"),
                ExampleItem("Did they visit the pyramids?", "هل زاروا الأهرامات؟", "Yes, they took many photos there. / نعم، التقطوا صوراً كثيرة هناك."),
                ExampleItem("Where did you buy this jacket?", "من أين اشتريت هذه السترة؟", "I bought it from a local market. / اشتريتها من سوق محلي."),
                ExampleItem("When did Ahmed arrive?", "متى وصل أحمد؟", "He arrived at 6 p.m. / وصل الساعة السادسة مساءً."),
                ExampleItem("Did he fix the car?", "هل أصلح السيارة؟", "No, he didn't have the tools. / لا، لم يكن لديه الأدوات."),
                ExampleItem("What did you eat for dinner?", "ماذا تناولت على العشاء؟", "I ate grilled fish and rice. / تناولت سمكاً مشوياً وأرزاً."),
                ExampleItem("Did we lock the front door?", "هل أقفلنا الباب الأمامي؟", "Yes, I locked it myself. / نعم، أقفلته بنفسي."),
                ExampleItem("Why did Mona leave early?", "لماذا غادرت منى مبكراً؟", "Because she had a doctor's appointment. / لأن لديها موعد طبيب."),
                ExampleItem("How did you learn English so fast?", "كيف تعلمت الإنجليزية بهذه السرعة؟", "I practiced every day. / تدربت كل يوم.")
            ),
            signalWords = listOf(
                SignalWordItem("yesterday", "أمس", "I met my friend yesterday.", "قابلت صديقي أمس."),
                SignalWordItem("last (week/month/year)", "الماضي (الأسبوع/الشهر/العام)", "We traveled last year.", "سافرنا العام الماضي."),
                SignalWordItem("ago", "مضت / قبل", "She left ten minutes ago.", "غادرت قبل عشر دقائق."),
                SignalWordItem("in + سنة ماضية", "في عام...", "He graduated in 2022.", "تخرج في عام 2022."),
                SignalWordItem("once / when I was young", "ذات مرة / عندما كنت صغيراً", "When I was young, I lived in a village.", "عندما كنت صغيراً عشت في قرية.")
            ),
            commonMistakes = listOf(
                CommonMistakeItem("I didn't went to school.", "I didn't go to school.", "بعد didn't يجب استخدام المصدر go وليس الماضي went."),
                CommonMistakeItem("Did you saw him?", "Did you see him?", "بعد Did يرجع الفعل إلى أصله (see)."),
                CommonMistakeItem("She buyed a new bag.", "She bought a new bag.", "الفعل buy شاذ ماضيه bought وليس buyed."),
                CommonMistakeItem("I was go to the market.", "I went to the market.", "لا نضع was قبل الفعل الأساسي في الماضي البسيط؛ إلا مع الصفات والأسماء مثل I was happy.")
            ),
            comparison = TenseComparisonItem(
                comparedTenseId = 6,
                comparedTenseTitle = "الماضي المستمر (Past Continuous)",
                summaryDifferenceAr = "الماضي البسيط حدث قصير تم وانتهى (أو قاطع لحدث آخر)، بينما الماضي المستمر حدث كان جارياً ومستمراً في وقت محدد بالماضي.",
                whenToUseThisAr = "لذكر أن الحدث وقع وانتهى أو لذكر الحدث المفاجئ الذي قطع استمرار فعل آخر.",
                whenToUseOtherAr = "لذكر أن الفعل كان مستمراً في لحظة معينة بالماضي أو عند وقوع الحدث القاطع.",
                thisExampleEn = "The phone rang while I was sleeping.",
                thisExampleAr = "رنّ الهاتف (ماضٍ بسيط قاطع) بينما كنت نائماً.",
                otherExampleEn = "I was sleeping at 10 p.m. last night.",
                otherExampleAr = "كنت نائماً (مستمراً في النوم) الساعة 10 مساءً."
            ),
            quizQuestions = listOf(
                QuizQuestion("q5_1", 5, "اختر التصريف الماضي الصحيح:", "They ___ to the zoo last Friday.", listOf("go", "goes", "went", "gone"), 2, "وجود last Friday يتطلب الماضي البسيط، وماضي go هو went.", QuestionType.CHOOSE_CORRECT),
                QuizQuestion("q5_2", 5, "اختر الإجابة الصحيحة في النفي:", "She didn't ___ the email yesterday.", listOf("sent", "sends", "sending", "send"), 3, "بعد didn't نستخدم المصدر بدون أي تغيير (send).", QuestionType.CHOOSE_CORRECT),
                QuizQuestion("q5_3", 5, "صحح الجملة: Did Ali played football?", "Did Ali played football?", listOf("Did Ali play football?", "Does Ali played football?", "Was Ali play football?", "Did Ali playing football?"), 0, "مع Did يعود الفعل إلى المصدر play.", QuestionType.FIX_ERROR),
                QuizQuestion("q5_4", 5, "اختر الكلمة الدالة المناسبة للماضي البسيط:", "I finished the book three days ___.", listOf("since", "for", "ago", "yet"), 2, "تأتي ago في نهاية الجملة بعد المدة الزمنية لتدل على الماضي البسيط.", QuestionType.CHOOSE_TENSE),
                QuizQuestion("q5_5", 5, "اختر الترجمة الصحيحة: اشتريتُ سيارةً الشهر الماضي.", null, listOf("I buy a car last month.", "I have bought a car last month.", "I bought a car last month.", "I was buying a car last month."), 2, "الشهر الماضي وقت محدد انتهى، وماضي buy هو bought.", QuestionType.TRANSLATE_AR_TO_EN),
                QuizQuestion("q5_6", 5, "أكمل السؤال:", "Where ___ you stay during your trip?", listOf("were", "did", "was", "do"), 1, "وجود فعل أساسي في المصدر (stay) يستدعي السؤال بـ did.", QuestionType.CHOOSE_CORRECT),
                QuizQuestion("q5_7", 5, "ما الماضي البسيط الصحيح للفعل study؟", "He ___ English in London in 2021.", listOf("studyed", "studies", "studied", "studying"), 2, "الفعل study ينتهي بـ y بعد ساكن، فنقلبها إلى ied في الماضي.", QuestionType.CHOOSE_CORRECT),
                QuizQuestion("q5_8", 5, "اختر الجملة الصحيحة:", null, listOf("We wasn't at home yesterday.", "We didn't were at home yesterday.", "We weren't at home yesterday.", "We not were at home yesterday."), 2, "فعل الكون (was/were) لا يحتاج did في النفي؛ مع We نستخدم weren't.", QuestionType.FIX_ERROR)
            )
        ),

        // ==================== LESSON 6: PAST CONTINUOUS ====================
        TenseLesson(
            id = 6,
            group = TenseGroup.PAST,
            englishName = "Past Continuous",
            arabicName = "الماضي المستمر",
            taglineAr = "زمن الحدث الذي كان جارياً في لحظة معينة بالماضي أو قاطعه حدث آخر",
            introMeaningAr = "الماضي المستمر يصف حدثاً لم يكن لحظياً في الماضي، بل استمر لفترة في نقطة زمنية معينة بالماضي (مثل: ماذا كنت تفعل الساعة 8 مساءً أمس؟).",
            introWhenToUseAr = listOf(
                "فعل كان مستمراً في وقت محدد بالماضي (مثل: كنت أذاكر الساعة الخامسة أمس).",
                "فعل مستمر في الماضي قطعه فعل آخر قصير بالماضي البسيط (مثل: كنت أمشي عندما بدأت تمطر).",
                "فعلان كانا يستمران في نفس الوقت بالماضي (مثل: بينما كنت أقرأ، كانت أمي تطبخ).",
                "وصف خلفية المشهد في القصص (مثل: كانت الشمس تشرق والطيور تغرد)."
            ),
            introWhyUseAr = "نستخدمه لنضع المستمع داخل المشهد الماضي ونريه ما كان يحدث في منتصف الحدث.",
            dailyLifeExamples = listOf(
                "I was watching TV at 9 p.m. last night." to "كنت أشاهد التلفاز الساعة التاسعة مساءً أمس.",
                "She was cooking when the guests arrived." to "كانت تطبخ عندما وصل الضيوف.",
                "While we were driving, it started to rain." to "بينما كنا نقود، بدأت السماء تمطر."
            ),
            structure = LessonStructure(
                formula = "Subject + was / were + Verb(-ing) + Object",
                subjectNote = "مع المفرد (I, He, She, It) نستخدم (was)، ومع الجمع (You, We, They) نستخدم (were).",
                auxiliaryNote = "الفعل المساعد هو (was) أو (were) في الماضي.",
                verbFormNote = "شكل الفعل: الفعل الأساسي مضافاً إليه (ing) للدلالة على استمراريته في الماضي.",
                objectNote = "المفعول به، وغالباً يرتبط بكلمات ربط مثل (while, as, when) أو ساعة محددة بالماضي.",
                detailedRuleAr = "تذكّر قاعدة الربط الذهبية: (While / As) يتبعها ماضٍ مستمر غالباً، بينما (When) غالباً يتبعها الحدث القصير القاطع في الماضي البسيط!"
            ),
            affirmativeExamples = listOf(
                ExampleItem("I was reading a book at 8 o'clock last night.", "كنت أقرأ كتاباً الساعة الثامنة مساءً أمس.", "تحديد ساعة معينة في الماضي يدل على استمرار القراءة حينها."),
                ExampleItem("She was sleeping when I called her.", "كانت نائمة عندما اتصلت بها.", "النوم كان مستمراً وقطعه الاتصال."),
                ExampleItem("They were playing chess all evening yesterday.", "كانوا يلعبون الشطرنج طوال مساء أمس.", "استمرار اللعب لفترة طويلة في الماضي."),
                ExampleItem("We were walking home when we saw Omar.", "كنا نمشي إلى المنزل عندما رأينا عمر.", "الجمع We يأخذ were + walking."),
                ExampleItem("He was repairing his car in the morning.", "كان يصلح سيارته في الصباح.", "المفرد He يأخذ was + repairing."),
                ExampleItem("While I was studying, my phone rang.", "بينما كنت أدرس، رنّ هاتفي.", "While جاء بعدها الحدث المستمر was studying."),
                ExampleItem("The birds were singing early in the morning.", "كانت الطيور تغرد في الصباح الباكر.", "وصف مشهد وخلفية جميلة في الماضي."),
                ExampleItem("You were talking very loudly during the movie.", "كنت تتحدث بصوت عالٍ جداً أثناء الفيلم.", "You تأخذ were دائماً."),
                ExampleItem("Mona was writing notes while the teacher was speaking.", "كانت منى تكتب الملاحظات بينما كان المعلم يتحدث.", "فعلان مستمران في نفس الوقت بالماضي."),
                ExampleItem("It was snowing heavily when we woke up.", "كان الثلج يتساقط بغزارة عندما استيقظنا.", "It تأخذ was + snowing.")
            ),
            negativeRuleAr = "للنفي نضيف (not) بعد (was / were) لتصبح (wasn't / weren't) مع بقاء الفعل منتهياً بـ (ing).",
            negativeExamples = listOf(
                ExampleItem("I wasn't sleeping when you knocked.", "لم أكن نائماً عندما طرقت الباب.", "نفي مع I باستخدام wasn't + sleeping."),
                ExampleItem("She wasn't wearing a coat yesterday.", "لم تكن ترتدي معطفاً أمس.", "She تأخذ wasn't."),
                ExampleItem("They weren't listening during the lesson.", "لم يكونوا يستمعون أثناء الدرس.", "They تأخذ weren't + listening."),
                ExampleItem("He wasn't driving fast at the time of the accident.", "لم يكن يقود بسرعة وقت الحادث.", "نفي حالة مستمرة وقت وقوع الحادث."),
                ExampleItem("We weren't expecting visitors last night.", "لم نكن نتوقع زواراً الليلة الماضية.", "We تأخذ weren't."),
                ExampleItem("It wasn't raining when I left home.", "لم تكن تمطر عندما غادرت المنزل.", "نفي المطر المستمر وقت المغادرة."),
                ExampleItem("You weren't paying attention to the road.", "أنت لم تكن منتبهاً للطريق.", "You تأخذ weren't."),
                ExampleItem("Ahmed wasn't working at 6 p.m. yesterday.", "لم يكن أحمد يعمل الساعة السادسة مساءً أمس.", "أحمد مفرد يأخذ wasn't."),
                ExampleItem("The children weren't playing outside; it was cold.", "لم يكن الأطفال يلعبون في الخارج؛ كان الجو بارداً.", "The children جمع يأخذ weren't."),
                ExampleItem("I wasn't joking when I said that.", "لم أكن أمزح عندما قلت ذلك.", "نفي الجدية أثناء الكلام في الماضي.")
            ),
            questionRuleAr = "لتكوين السؤال نُقدّم (Was) أو (Were) على الفاعل، ويبقى الفعل منتهياً بـ (ing).",
            questionExamples = listOf(
                ExampleItem("Were you sleeping at midnight?", "هل كنت نائماً عند منتصف الليل؟", "No, I was reading. / لا، كنت أقرأ."),
                ExampleItem("Was she cooking when you arrived?", "هل كانت تطبخ عندما وصلت؟", "Yes, dinner was almost ready. / نعم، كان العشاء شبه جاهز."),
                ExampleItem("What were they doing at 5 p.m.?", "ماذا كانوا يفعلون الساعة الخامسة مساءً؟", "They were practicing football. / كانوا يتدربون على كرة القدم."),
                ExampleItem("Was he working all day yesterday?", "هل كان يعمل طوال يوم أمس؟", "Yes, he was very busy. / نعم، كان مشغولاً جداً."),
                ExampleItem("Where were you going when I saw you?", "إلى أين كنت ذاهباً عندما رأيتك؟", "I was going to the pharmacy. / كنت ذاهباً إلى الصيدلية."),
                ExampleItem("Was it raining in Khartoum yesterday?", "هل كانت تمطر في الخرطوم أمس؟", "Yes, it rained in the afternoon. / نعم، أمطرت عصراً."),
                ExampleItem("Why were the kids laughing?", "لماذا كان الأطفال يضحكون؟", "Because they were watching a funny cartoon. / لأنهم كانوا يشاهدون رسوماً مضحكة."),
                ExampleItem("Were we driving too fast?", "هل كنا نقود بسرعة زائدة؟", "No, we were within the speed limit. / لا، كنا ضمن السرعة المسموح بها."),
                ExampleItem("Who was talking on the phone?", "من كان يتحدث في الهاتف؟", "My brother was talking to his friend. / أخي كان يتحدث مع صديقه."),
                ExampleItem("Was Salma studying for her exam?", "هل كانت سلمى تذاكر لامتحانها؟", "Yes, she studied for three hours. / نعم، ذاكرت لثلاث ساعات.")
            ),
            signalWords = listOf(
                SignalWordItem("while", "بينما", "While I was eating, he arrived.", "بينما كنت آكل، وصل هو."),
                SignalWordItem("as / just as", "في الوقت الذي / بينما", "As we were leaving, the bell rang.", "بينما كنا نغادر، رن الجرس."),
                SignalWordItem("when", "عندما", "I was reading when the lights went out.", "كنت أقرأ عندما انقطعت الكهرباء."),
                SignalWordItem("at (7 p.m.) yesterday", "في الساعة (...) أمس", "At 7 p.m. yesterday, I was studying.", "الساعة السابعة أمس كنت أدرس."),
                SignalWordItem("all day yesterday", "طوال يوم أمس", "She was cleaning all day yesterday.", "كانت تنظف طوال يوم أمس.")
            ),
            commonMistakes = listOf(
                CommonMistakeItem("While I walked, I saw him.", "While I was walking, I saw him.", "بعد while نستخدم الماضي المستمر للحدث الطويل وليس الماضي البسيط."),
                CommonMistakeItem("You was playing football.", "You were playing football.", "الضمير You يأخذ were دائماً في الماضي، حتى لو كان لمخاطب مفرد."),
                CommonMistakeItem("I was knowing the truth then.", "I knew the truth then.", "الأفعال الساكنة مثل know لا تأتي في الماضي المستمر."),
                CommonMistakeItem("What did you doing yesterday?", "What were you doing yesterday?", "مع الفعل المنتهي بـ ing نستخدم were وليس did.")
            ),
            comparison = TenseComparisonItem(
                comparedTenseId = 5,
                comparedTenseTitle = "الماضي البسيط (Past Simple)",
                summaryDifferenceAr = "الماضي المستمر يصف حدثاً كان قيد التنفيذ (مثل الخلفية)، بينما الماضي البسيط يصف الحدث المكتمل أو المفاجئ الذي قطعه.",
                whenToUseThisAr = "لوصف ما كان مستمراً في وقت محدد أو أثناء وقوع حدث آخر.",
                whenToUseOtherAr = "لوصف الحدث الذي وقع بسرعة واكتمل أو قطع الحدث المستمر.",
                thisExampleEn = "I was taking a shower when...",
                thisExampleAr = "كنت أستحم (حدث مستمر) عندما...",
                otherExampleEn = "...the doorbell rang.",
                otherExampleAr = "...رنّ جرس الباب (حدث قصير قاطع)."
            ),
            quizQuestions = listOf(
                QuizQuestion("q6_1", 6, "أكمل الجملة:", "While I ___ sleeping, someone knocked at the door.", listOf("am", "were", "was", "did"), 2, "الفاعل I في الماضي المستمر يأخذ was + sleeping.", QuestionType.CHOOSE_CORRECT),
                QuizQuestion("q6_2", 6, "اختر الفعل الصحيح:", "They were ___ dinner at 8 p.m. yesterday.", listOf("eat", "ate", "eaten", "eating"), 3, "بعد were نضع الفعل مضافاً إليه ing.", QuestionType.CHOOSE_CORRECT),
                QuizQuestion("q6_3", 6, "أكمل الجزء القاطع للجملة:", "We were driving to work when the tire ___.", listOf("was bursting", "burst", "bursting", "is bursting"), 1, "الحدث المفاجئ القاطع بعد when يأتي في الماضي البسيط (burst).", QuestionType.CHOOSE_CORRECT),
                QuizQuestion("q6_4", 6, "صحح الخطأ: She were cooking all morning.", "She were cooking all morning.", listOf("She was cooking all morning.", "She is cooking all morning.", "She did cooking all morning.", "She cooking all morning."), 0, "الفاعل She مفرد يأخذ was وليس were.", QuestionType.FIX_ERROR),
                QuizQuestion("q6_5", 6, "اختر أداة الربط المناسبة:", "___ we were walking in the park, we met our teacher.", listOf("Ago", "Yet", "While", "Since"), 2, "While تسبق الحدث المستمر بمعنى (بينما).", QuestionType.CHOOSE_TENSE),
                QuizQuestion("q6_6", 6, "اختر الترجمة الصحيحة: ماذا كنت تفعل عندما انقطعت الكهرباء؟", null, listOf("What did you do when the power went out?", "What were you doing when the power went out?", "What are you doing when the power went out?", "What you doing when the power went out?"), 1, "السؤال عن الفعل المستمر لحظة وقوع حدث قاطع يستخدم Past Continuous.", QuestionType.TRANSLATE_AR_TO_EN),
                QuizQuestion("q6_7", 6, "اختر النفي الصحيح:", "He ___ paying attention while driving.", listOf("didn't", "weren't", "wasn't", "isn't"), 2, "He مفرد في الماضي المستمر ينفى بـ wasn't.", QuestionType.CHOOSE_CORRECT),
                QuizQuestion("q6_8", 6, "أكمل الجملة بحدثين متوازيين:", "Ali was reading while Sara ___ drawing.", listOf("is", "was", "were", "did"), 1, "الحدثان مستمران في الماضي معاً، وسارة مفرد تأخذ was.", QuestionType.CHOOSE_CORRECT)
            )
        ),

        // ==================== LESSON 7: PAST PERFECT ====================
        TenseLesson(
            id = 7,
            group = TenseGroup.PAST,
            englishName = "Past Perfect",
            arabicName = "الماضي التام",
            taglineAr = "زمن الحدث الأقدم الذي تم واكتمل قبل حدث آخر في الماضي",
            introMeaningAr = "الماضي التام يُسمى (ماضي الماضي)! عندما يكون لدينا حدثان في الماضي ونريد أن نوضح أيهما حدث أولاً، نضع الحدث الأقدم في الماضي التام، والحدث الأحدث في الماضي البسيط.",
            introWhenToUseAr = listOf(
                "لترتيب حدثين في الماضي: الحدث الأول (الأقدم) يكون ماضياً تاماً، والثاني ماضياً بسيطاً.",
                "عند الوصول متأخراً واكتشاف أن شيئاً قد تم بالفعل قبل وصولك (مثل: عندما وصلت المحطة، كان القطار قد غادر).",
                "في الكلام المنقول (Reported Speech) عندما ننقل ما قاله شخص في الماضي."
            ),
            introWhyUseAr = "نستخدمه لنمنع اللبس في ترتيب القصص والأحداث الماضية، فنوضح بدقة ما الذي وقع قبل الآخر.",
            dailyLifeExamples = listOf(
                "When I arrived, the train had already left." to "عندما وصلت، كان القطار قد غادر بالفعل.",
                "She had finished her work before she went home." to "كانت قد أنهت عملها قبل أن تذهب إلى المنزل.",
                "I didn't recognize him because he had changed a lot." to "لم أتعرف عليه لأنه كان قد تغير كثيراً."
            ),
            structure = LessonStructure(
                formula = "Subject + had + Past Participle (V3) + Object",
                subjectNote = "الفاعل: جميع الضمائر بدون استثناء (I, He, She, It, You, We, They) تأخذ (had).",
                auxiliaryNote = "الفعل المساعد هو (had) فقط لجميع الضمائر.",
                verbFormNote = "شكل الفعل: التصريف الثالث للفعل (V3 / Past Participle) مثل (left, eaten, finished, written).",
                objectNote = "المفعول به وغالباً تتبعه جملة ثانية بالماضي البسيط تربطهما كلمات مثل (before, after, by the time).",
                detailedRuleAr = "تذكّر قاعدة الترتيب الزمني: الحدث الأول (الأسبق) = had + V3. الحدث الثاني (اللاحق) = ماضٍ بسيط V2!"
            ),
            affirmativeExamples = listOf(
                ExampleItem("I had finished my dinner before 9 p.m.", "كنت قد أنهيت عشائي قبل التاسعة مساءً.", "الانتهاء من العشاء تم قبل وقت محدد في الماضي."),
                ExampleItem("She had left the office when I called.", "كانت قد غادرت المكتب عندما اتصلت.", "مغادرتها (had left) حدثت قبل اتصالي (called)."),
                ExampleItem("They had studied English before they moved to Canada.", "كانوا قد درسوا الإنجليزية قبل انتقالهم لكندا.", "الدراسة سبقت السفر."),
                ExampleItem("After we had eaten lunch, we went for a walk.", "بعد أن تناولنا الغداء، ذهبنا في نزهة.", "After يتبعها الحدث الأول (had eaten)."),
                ExampleItem("The movie had already started by the time we arrived.", "كان الفيلم قد بدأ بالفعل بحلول وقت وصولنا.", "بداية الفيلم سبقت وصولنا."),
                ExampleItem("He had saved enough money, so he bought a car.", "كان قد ادخر مالاً كافياً، لذلك اشترى سيارة.", "الادخار أولاً (had saved) ثم الشراء ثانياً (bought)."),
                ExampleItem("By 2020, Omar had graduated from university.", "بحلول عام 2020، كان عمر قد تخرج من الجامعة.", "By + سنة ماضية علامة قوية للماضي التام."),
                ExampleItem("She realized she had forgotten her keys at home.", "أدركت أنها كانت قد نسيت مفاتيحها في المنزل.", "نسيان المفاتيح حدث أولاً قبل الإدراك."),
                ExampleItem("The streets were wet because it had rained all night.", "كانت الشوارع مبللة لأنها كانت قد أمطرت طوال الليل.", "المطر سبب سبق النتيجة في الماضي."),
                ExampleItem("We had never seen the sea before that trip.", "لم نكن قد رأينا البحر أبداً قبل تلك الرحلة.", "خبرة منعدمة قبل نقطة معينة في الماضي.")
            ),
            negativeRuleAr = "للنفي نضع (not) بعد (had) لتصبح (had not / hadn't) مع بقاء التصريف الثالث (V3).",
            negativeExamples = listOf(
                ExampleItem("I hadn't heard that news before yesterday.", "لم أكن قد سمعت ذلك الخبر قبل الأمس.", "نفي السماع قبل وقت ماضٍ باستخدام hadn't + heard."),
                ExampleItem("She hadn't finished the report by 5 p.m.", "لم تكن قد أنهت التقرير بحلول الخامسة مساءً.", "hadn't + التصريف الثالث finished."),
                ExampleItem("They hadn't met each other before the conference.", "لم يكونوا قد التقوا ببعضهم قبل المؤتمر.", "نفي اللقاء قبل الحدث الثاني."),
                ExampleItem("He failed because he hadn't studied well.", "رسب لأنه لم يكن قد ذاكر جيداً.", "سبب في الماضي سبق النتيجة."),
                ExampleItem("We hadn't booked a room, so the hotel was full.", "لم نكن قد حجزنا غرفة، لذلك كان الفندق ممتلئاً.", "عدم الحجز سبق امتلاء الفندق."),
                ExampleItem("The plane hadn't taken off when we reached the gate.", "لم تكن الطائرة قد أقلعت عندما وصلنا البوابة.", "الطائرة لم تقلع قبل وصولنا."),
                ExampleItem("You hadn't told me that you were sick.", "أنت لم تكن قد أخبرتني أنك مريض.", "hadn't + told."),
                ExampleItem("Mona hadn't cooked dinner yet when guests arrived.", "لم تكن منى قد طبخت العشاء بعد عندما وصل الضيوف.", "تأخر الطبخ عن وقت الوصول."),
                ExampleItem("It hadn't rained for months before last Tuesday.", "لم تكن قد أمطرت لشهور قبل الثلاثاء الماضي.", "نفي المطر قبل يوم محدد بالماضي."),
                ExampleItem("The students hadn't read the chapter before class.", "لم يكن الطلاب قد قرأوا الفصل قبل الحصة.", "hadn't + read.")
            ),
            questionRuleAr = "لتكوين السؤال نبدأ بـ (Had) ثم الفاعل ثم التصريف الثالث (V3).",
            questionExamples = listOf(
                ExampleItem("Had you studied English before coming here?", "هل كنت قد درست الإنجليزية قبل مجيئك إلى هنا؟", "Yes, I had learned the basics. / نعم، تعلمت الأساسيات."),
                ExampleItem("Had the train left when you got to the station?", "هل كان القطار قد غادر عندما وصلت المحطة؟", "No, I caught it just in time. / لا، لحقت به في الوقت المناسب."),
                ExampleItem("Had she met him before the wedding?", "هل كانت قد قابلته قبل الزفاف؟", "Yes, they were classmates. / نعم، كانا زميلي دراسة."),
                ExampleItem("What had they done before the manager arrived?", "ماذا كانوا قد فعلوا قبل وصول المدير؟", "They had prepared all the files. / جهزوا كل الملفات."),
                ExampleItem("Had he finished the exam before the bell rang?", "هل كان قد أنهى الامتحان قبل رن الجرس؟", "Yes, with ten minutes to spare. / نعم، قبل بعشر دقائق."),
                ExampleItem("Why had the lights gone out?", "لماذا كانت الأنوار قد انطفأت؟", "Because of a storm. / بسبب عاصفة."),
                ExampleItem("Had we eaten at that restaurant before?", "هل كنا قد أكلنا في ذلك المطعم من قبل؟", "No, that was our first visit. / لا، كانت زيارتنا الأولى."),
                ExampleItem("Where had Ali hidden the gift?", "أين كان علي قد خبأ الهدية؟", "Inside the closet. / داخل الخزانة."),
                ExampleItem("Had the snow melted by noon?", "هل كان الثلج قد ذاب بحلول الظهر؟", "Yes, the sun was bright. / نعم، كانت الشمس ساطعة."),
                ExampleItem("Had you ever flown on a plane before 2023?", "هل سبق أن ركبت طائرة قبل عام 2023؟", "No, that was my first flight. / لا، كانت أول رحلة طيران لي.")
            ),
            signalWords = listOf(
                SignalWordItem("after", "بعد أن (يليها ماضٍ تام)", "After I had finished, I slept.", "بعد أن انتهيت، نمت."),
                SignalWordItem("before", "قبل أن (يليها ماضٍ بسيط)", "I had washed my hands before I ate.", "غسلت يديّ قبل أن آكل."),
                SignalWordItem("by the time", "بحلول وقت...", "By the time he came, we had left.", "بحلول وقت مجيئه، كنا قد غادرنا."),
                SignalWordItem("already", "بالفعل", "The class had already begun.", "كانت الحصة قد بدأت بالفعل."),
                SignalWordItem("until / till", "حتى", "She didn't sleep until she had finished.", "لم تنم حتى أنهت عملها.")
            ),
            commonMistakes = listOf(
                CommonMistakeItem("After I finished work, I had gone home.", "After I had finished work, I went home.", "الحدث الأول (إنهاء العمل) يأخذ had + V3، والثاني يأخذ الماضي البسيط."),
                CommonMistakeItem("She had went before I came.", "She had gone before I came.", "بعد had نستخدم التصريف الثالث gone وليس went."),
                CommonMistakeItem("I have seen him before he left.", "I had seen him before he left.", "كلا الحدثين في الماضي؛ لذا نستخدم had وليس have."),
                CommonMistakeItem("Had you ate lunch?", "Had you eaten lunch?", "التصريف الثالث من eat هو eaten وليس ate.")
            ),
            comparison = TenseComparisonItem(
                comparedTenseId = 5,
                comparedTenseTitle = "الماضي البسيط (Past Simple)",
                summaryDifferenceAr = "الماضي البسيط يصف حدثاً واحداً في الماضي أو أحداثاً متتالية، أما الماضي التام فيُبرز أن حدثاً ما قد انتهى قبل حدث ماضٍ آخر.",
                whenToUseThisAr = "لتمييز الحدث الأقدم في الماضي قبل وقوع حدث لاحق له.",
                whenToUseOtherAr = "للحدث اللاحق في الماضي أو عند سرد حدث واحد منتهٍ.",
                thisExampleEn = "When I got home, mom had cooked dinner.",
                thisExampleAr = "عندما وصلت المنزل، كانت أمي قد طبخت العشاء مسبقاً.",
                otherExampleEn = "When I got home, mom cooked dinner.",
                otherExampleAr = "عندما وصلت المنزل، بدأت أمي بطبخ العشاء بعدها."
            ),
            quizQuestions = listOf(
                QuizQuestion("q7_1", 7, "اختر الفعل الصحيح للحدث الأقدم:", "By the time we arrived at the cinema, the movie ___.", listOf("started", "has started", "had started", "was starting"), 2, "وصولنا حدث ثانٍ (ماضٍ بسيط)، وبداية الفيلم حدث أقدم فيأخذ had started.", QuestionType.CHOOSE_CORRECT),
                QuizQuestion("q7_2", 7, "أكمل الجملة:", "After she ___ her homework, she watched TV.", listOf("had finished", "finishes", "has finished", "finishing"), 0, "كلمة After يتبعها الحدث الأول في الماضي التام (had finished).", QuestionType.CHOOSE_CORRECT),
                QuizQuestion("q7_3", 7, "اختر التصريف الثالث الصحيح:", "He realized that he had ___ his passport.", listOf("forget", "forgot", "forgotten", "forgetting"), 2, "التصريف الثالث من forget هو forgotten.", QuestionType.CHOOSE_CORRECT),
                QuizQuestion("q7_4", 7, "صحح الخطأ: They hadn't saw the movie before.", "They hadn't saw the movie before.", listOf("They hadn't seen the movie before.", "They didn't seen the movie before.", "They haven't saw the movie before.", "They hadn't see the movie before."), 0, "بعد hadn't يأتي التصريف الثالث seen وليس saw.", QuestionType.FIX_ERROR),
                QuizQuestion("q7_5", 7, "اختر أداة الربط المناسبة:", "I had saved the file ___ the computer crashed.", listOf("before", "since", "ago", "yet"), 0, "حفظ الملف تم قبل تعطل الحاسوب، لذا نستخدم before.", QuestionType.CHOOSE_TENSE),
                QuizQuestion("q7_6", 7, "اختر الترجمة الصحيحة: كانت الطائرة قد أقلعت قبل وصولي.", null, listOf("The plane took off before I had arrived.", "The plane had taken off before I arrived.", "The plane has taken off before I arrived.", "The plane was taking off before I arrived."), 1, "إقلاع الطائرة حدث أولاً (had taken off) والوصول ثانياً (arrived).", QuestionType.TRANSLATE_AR_TO_EN),
                QuizQuestion("q7_7", 7, "اختر السؤال الصحيح:", "___ you ever visited Aswan before 2020?", listOf("Have", "Did", "Had", "Were"), 2, "السؤال عن خبرة قبل سنة ماضية (before 2020) يستخدم الماضي التام Had.", QuestionType.CHOOSE_CORRECT),
                QuizQuestion("q7_8", 7, "أكمل الجملة:", "He didn't go to sleep until he ___ his prayers.", listOf("had finished", "finish", "finishing", "has finished"), 0, "بعد until في سياق الماضي يأتي الحدث الذي تم أولاً في الماضي التام.", QuestionType.CHOOSE_CORRECT)
            )
        ),

        // ==================== LESSON 8: PAST PERFECT CONTINUOUS ====================
        TenseLesson(
            id = 8,
            group = TenseGroup.PAST,
            englishName = "Past Perfect Continuous",
            arabicName = "الماضي التام المستمر",
            taglineAr = "زمن النشاط الذي استمر لفترة في الماضي قبل وقوع حدث آخر",
            introMeaningAr = "الماضي التام المستمر يركز على (طول مدة استمرار فعل) في الماضي قبل أن يقطعه أو يتلوه فعل آخر في الماضي البسيط.",
            introWhenToUseAr = listOf(
                "فعل استمر لفترة زمنية في الماضي قبل حدوث فعل آخر (مثل: كنت أنتظر لمدة ساعة قبل أن تصل الحافلة).",
                "تفسير سبب حالة معينة في الماضي (مثل: كان متعباً جداً لأنه كان يركض لساعتين).",
                "التركيز على الاستمرارية والمدة في الماضي وليس فقط اكتمال الفعل."
            ),
            introWhyUseAr = "نستخدمه عندما نريد أن يشعر المستمع بطول الانتظار أو الجهد الذي استمر في الماضي قبل لحظة معينة.",
            dailyLifeExamples = listOf(
                "I had been waiting for 40 minutes before the bus came." to "كنت أنتظر لمدة 40 دقيقة قبل أن تأتي الحافلة.",
                "She was tired because she had been working all day." to "كانت متعبة لأنها كانت تعمل طوال اليوم.",
                "They had been living in Sudan for 10 years before moving." to "كانوا يعيشون في السودان لمدة 10 سنوات قبل الانتقال."
            ),
            structure = LessonStructure(
                formula = "Subject + had + been + Verb(-ing) + Object",
                subjectNote = "الفاعل: جميع الضمائر تأخذ (had been) بدون أي اختلاف بين مفرد وجمع.",
                auxiliaryNote = "الفعل المساعد المركب هو (had been).",
                verbFormNote = "شكل الفعل: الفعل الأساسي مضافاً إليه (ing).",
                objectNote = "المفعول به ثم تعبير المدة (for two hours, since 2018) قبل الحدث الماضي البسيط.",
                detailedRuleAr = "الفرق عن المضارع التام المستمر: المضارع التام المستمر مستمر حتى (الآن)، أما الماضي التام المستمر فاستمر حتى (نقطة ما في الماضي) وتوقف عندها!"
            ),
            affirmativeExamples = listOf(
                ExampleItem("I had been studying for three hours before I took a break.", "كنت أذاكر لمدة ثلاث ساعات قبل أن آخذ استراحة.", "استمرار المذاكرة لثلاث ساعات قبل نقطة ماضية."),
                ExampleItem("She had been cooking all morning before the guests arrived.", "كانت تطبخ طوال الصباح قبل وصول الضيوف.", "التركيز على مدة الطبخ قبل وصولهم."),
                ExampleItem("They had been driving for six hours when they saw the sign.", "كانوا يقودون لست ساعات عندما رأوا اللوحة.", "مدة القيادة استمرت قبل الرؤية."),
                ExampleItem("He was out of breath because he had been running.", "كان يلهث لأنه كان يركض.", "تفسير سبب حالي في الماضي بنشاط مستمر سبقه."),
                ExampleItem("We had been waiting since 2 p.m. when the doctor came.", "كنا ننتظر منذ الثانية ظهراً عندما جاء الطبيب.", "since مع نقطة بداية قبل حدث ماضٍ."),
                ExampleItem("The ground was wet because it had been raining all night.", "كانت الأرض مبتلة لأن المطر كان يهطل طوال الليل.", "أثر في الماضي ناتج عن استمرار المطر."),
                ExampleItem("Omar had been working at that bank for five years before he resigned.", "كان عمر يعمل في ذلك البنك لخمس سنوات قبل أن يستقيل.", "استمرار الوظيفة حتى لحظة الاستقالة."),
                ExampleItem("You had been trying to call me for an hour.", "كنت تحاول الاتصال بي لمدة ساعة.", "محاولة متكررة مستمرة في الماضي."),
                ExampleItem("My eyes were red because I had been reading in the dark.", "كانت عيناي حمراوين لأنني كنت أقرأ في الظلام.", "سبب مباشر في الماضي لحدث استمر قبله."),
                ExampleItem("The team had been training hard before the tournament started.", "كان الفريق يتدرب بجد قبل أن تبدأ البطولة.", "استعداد مستمر سبق البطولة.")
            ),
            negativeRuleAr = "للنفي نضع (not) بعد (had) لتصبح (hadn't been) + فعل ينتهي بـ (ing).",
            negativeExamples = listOf(
                ExampleItem("I hadn't been sleeping well before the exam.", "لم أكن أنام جيداً قبل الامتحان.", "نفي الاستمرارية قبل الامتحان بـ hadn't been."),
                ExampleItem("She hadn't been working there for long when she got promoted.", "لم تكن تعمل هناك منذ مدة طويلة عندما تمت ترقيتها.", "hadn't been + working."),
                ExampleItem("They hadn't been paying attention until the teacher warned them.", "لم يكونوا ينتبهون حتى حذرهم المعلم.", "نفي الانتباه المستمر حتى لحظة التحذير."),
                ExampleItem("He hadn't been feeling well for days before going to the clinic.", "لم يكن يشعر بخير لأيام قبل ذهابه للعيادة.", "hadn't been + feeling."),
                ExampleItem("We hadn't been expecting rain that day.", "لم نكن نتوقع مطراً في ذلك اليوم.", "hadn't been + expecting."),
                ExampleItem("It hadn't been snowing long before the sun came out.", "لم يكن الثلج يتساقط طويلاً قبل طلوع الشمس.", "نفي طول المدة في الماضي."),
                ExampleItem("You hadn't been practicing regularly before the match.", "لم تكن تتدرب بانتظام قبل المباراة.", "hadn't been + practicing."),
                ExampleItem("Mona hadn't been driving for more than a month.", "لم تكن منى تقود لأكثر من شهر.", "نفي طول مدة القيادة قبل وقت ماضٍ."),
                ExampleItem("The machine hadn't been running smoothly before the repair.", "لم تكن الآلة تعمل بسلاسة قبل الإصلاح.", "hadn't been + running."),
                ExampleItem("I hadn't been feeling confident until I practiced.", "لم أكن أشعر بالثقة حتى تدربت.", "استمرار غياب الثقة قبل التدريب.")
            ),
            questionRuleAr = "لتكوين السؤال نبدأ بـ (Had) ثم الفاعل ثم (been) ثم الفعل المنتهي بـ (ing). وغالباً نبدأ بـ (How long had...).",
            questionExamples = listOf(
                ExampleItem("How long had you been waiting before the taxi arrived?", "كم من الوقت كنت تنتظر قبل وصول سيارة الأجرة؟", "I had been waiting for 20 minutes. / كنت أنتظر لمدة 20 دقيقة."),
                ExampleItem("Had she been crying before you entered the room?", "هل كانت تبكي قبل أن تدخل الغرفة؟", "Yes, her eyes were wet. / نعم، كانت عيناها دامعتين."),
                ExampleItem("Had they been living in Cairo long before moving?", "هل كانوا يعيشون في القاهرة طويلاً قبل انتقالهم؟", "Yes, for eight years. / نعم، لثماني سنوات."),
                ExampleItem("How long had he been studying English before the test?", "منذ متى كان يدرس الإنجليزية قبل الاختبار؟", "For nearly two years. / لما يقارب العامين."),
                ExampleItem("Had it been raining before you left?", "هل كانت تمطر قبل أن تغادر؟", "Yes, the roads were slippery. / نعم، كانت الطرق زلقة."),
                ExampleItem("What had you been doing all afternoon?", "ماذا كنت تفعل طوال فترة الظهيرة؟", "I had been cleaning the garage. / كنت أنظف المرآب."),
                ExampleItem("Had we been walking in circles?", "هل كنا نمشي في دوائر؟", "Yes, we missed the turn! / نعم، أخطأنا المنعطف!"),
                ExampleItem("Why had the baby been crying before his mother came?", "لماذا كان الطفل يبكي قبل مجيء أمه؟", "Because he was sleepy. / لأنه كان نعساناً."),
                ExampleItem("Had Ahmed been working on that app for months?", "هل كان أحمد يعمل على ذلك التطبيق لشهور؟", "Yes, for six months. / نعم، لستة أشهر."),
                ExampleItem("How long had the fire been burning before firefighters arrived?", "كم استمر الحريق مشتعلاً قبل وصول الإطفاء؟", "About fifteen minutes. / حوالي خمس عشرة دقيقة.")
            ),
            signalWords = listOf(
                SignalWordItem("for + مدة + before", "لمدة ... قبل أن", "I had been reading for an hour before dinner.", "قرأت لساعة قبل العشاء."),
                SignalWordItem("since + وقت + when", "منذ ... عندما", "He had been waiting since noon when she came.", "كان ينتظر منذ الظهر عندما جاءت."),
                SignalWordItem("all morning / all day", "طوال الصباح / اليوم (في الماضي)", "They had been painting all day.", "كانوا يدهنون طوال اليوم."),
                SignalWordItem("how long", "كم المدة (في الماضي)", "How long had you been working there?", "كم مدة عملك هناك؟")
            ),
            commonMistakes = listOf(
                CommonMistakeItem("I had waiting for an hour before he came.", "I had been waiting for an hour before he came.", "لا ننسى كلمة been بعد had في الماضي التام المستمر."),
                CommonMistakeItem("She had been knowing him for years before they married.", "She had known him for years before they married.", "الفعل know ساكن لا يقبل ing؛ نستخدم الماضي التام البسيط."),
                CommonMistakeItem("He has been running before he fell.", "He had been running before he fell.", "الجملة كلها في الماضي (before he fell) فنستخدم had وليس has."),
                CommonMistakeItem("Had you been sleep before I called?", "Had you been sleeping before I called?", "بعد been يجب أن يأتي الفعل بـ ing وليس في المصدر.")
            ),
            comparison = TenseComparisonItem(
                comparedTenseId = 7,
                comparedTenseTitle = "الماضي التام (Past Perfect)",
                summaryDifferenceAr = "الماضي التام يركز على (اكتمال الحدث أو عدده) قبل حدث ماضٍ، بينما الماضي التام المستمر يركز على (طول مدة النشاط واستمراره) قبل الحدث الماضي.",
                whenToUseThisAr = "عند إبراز المدة الزمنية (ساعتين، طوال الصباح) لنشاط مستمر في الماضي.",
                whenToUseOtherAr = "عند إبراز اكتمال النتيجة أو ذكر عدد المرات أو استخدام أفعال ساكنة.",
                thisExampleEn = "She had been writing for two hours before she rested.",
                thisExampleAr = "كانت تكتب لمدة ساعتين قبل أن تستريح (تركيز على المدة).",
                otherExampleEn = "She had written three letters before she rested.",
                otherExampleAr = "كانت قد كتبت ثلاث رسائل قبل أن تستريح (تركيز على العدد المنجز)."
            ),
            quizQuestions = listOf(
                QuizQuestion("q8_1", 8, "أكمل الجملة:", "I ___ been waiting for an hour before the bus arrived.", listOf("have", "was", "had", "has"), 2, "الحدث استمر قبل وصول الحافلة في الماضي، فنستخدم had been.", QuestionType.CHOOSE_CORRECT),
                QuizQuestion("q8_2", 8, "اختر الشكل الصحيح للفعل:", "He was exhausted because he had been ___ all day.", listOf("work", "worked", "works", "working"), 3, "بعد had been نضيف ing للفعل.", QuestionType.CHOOSE_CORRECT),
                QuizQuestion("q8_3", 8, "صحح الخطأ: She had been owning that car for 5 years before selling it.", "She had been owning that car for 5 years before selling it.", listOf("She had owned that car for 5 years before selling it.", "She has owned that car for 5 years before selling it.", "She was owning that car for 5 years before selling it.", "She owned that car for 5 years before selling it."), 0, "الفعل own (يملك) ساكن لا يقبل الاستمرار، فنستخدم الماضي التام البسيط had owned.", QuestionType.FIX_ERROR),
                QuizQuestion("q8_4", 8, "اختر التعبير المناسب للماضي التام المستمر:", "They had been playing ___ before it got dark.", listOf("tomorrow", "for two hours", "right now", "yet"), 1, "for two hours تحدد مدة الاستمرار قبل حلول الظلام.", QuestionType.CHOOSE_TENSE),
                QuizQuestion("q8_5", 8, "اختر السؤال الصحيح:", "How long ___ they been living there before 2022?", listOf("have", "were", "did", "had"), 3, "السؤال عن مدة قبل نقطة في الماضي يستخدم had.", QuestionType.CHOOSE_CORRECT),
                QuizQuestion("q8_6", 8, "اختر الترجمة الصحيحة: لم أكن أذاكر منذ وقت طويل عندما انقطع النور.", null, listOf("I hadn't been studying long when the power went out.", "I haven't been studying long when the power went out.", "I wasn't studying long when the power went out.", "I hadn't studied long when the power went out."), 0, "نفي طول مدة المذاكرة قبل انقطاع النور في الماضي.", QuestionType.TRANSLATE_AR_TO_EN),
                QuizQuestion("q8_7", 8, "أكمل الجملة:", "The road was muddy because it ___ raining heavily.", listOf("has been", "had been", "is", "will have been"), 1, "أثر واضح في الماضي (was muddy) سببه مطر استمر قبله.", QuestionType.CHOOSE_CORRECT),
                QuizQuestion("q8_8", 8, "اختر الجملة الصحيحة:", null, listOf("Had you been working before I called?", "Had you working before I called?", "Did you been working before I called?", "Were you been working before I called?"), 0, "تكوين السؤال الصحيح هو Had + subject + been + V-ing.", QuestionType.FIX_ERROR)
            )
        )
    )
}
