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

object FutureTensesLessons {

    val lessons: List<TenseLesson> = listOf(
        // ==================== LESSON 9: FUTURE SIMPLE ====================
        TenseLesson(
            id = 9,
            group = TenseGroup.FUTURE,
            englishName = "Future Simple",
            arabicName = "المستقبل البسيط",
            taglineAr = "زمن القرارات السريعة والوعود والتوقعات المستقبلية",
            introMeaningAr = "المستقبل البسيط يعبر عن أي شيء سيحدث بعد لحظة الكلام (غداً، الأسبوع القادم، في السنوات القادمة)، ويُستخدم خصوصاً للقرارات السريعة والوعود والتوقعات.",
            introWhenToUseAr = listOf(
                "قرارات سريعة تُتخذ لحظة الكلام (مثل: الجو حار، سأفتح النافذة).",
                "الوعود والعروض وطلب المساعدة (مثل: سأساعدك في حمل الحقيبة).",
                "التوقعات والآراء عن المستقبل مع كلمات مثل (think, hope, expect).",
                "الحقائق المستقبلية المؤكدة (مثل: عمري سيكون 25 عاماً الشهر القادم). كما تُستخدم (going to) للخطط المسبقة."
            ),
            introWhyUseAr = "نستخدمه للتعبير ببساطة ووضوح عن نيتنا أو توقعنا أو وعدنا بحدوث شيء في المستقبل.",
            dailyLifeExamples = listOf(
                "I will call you tomorrow." to "سأتصل بك غداً (وعد).",
                "It will probably rain tonight." to "ربما تمطر الليلة (توقع).",
                "We are going to visit our uncle on Friday." to "سنزور عمنا يوم الجمعة (خطة مسبقة)."
            ),
            structure = LessonStructure(
                formula = "Subject + will + Verb (base V1) + Object",
                subjectNote = "الفاعل: جميع الضمائر (I, He, She, It, You, We, They) تأخذ (will) أو اختصارها ('ll) بدون أي تغيير.",
                auxiliaryNote = "الفعل المساعد هو (will) للجميع، ويمكن أيضاً استخدام (am/is/are + going to) للخطط المقررة مسبقاً.",
                verbFormNote = "شكل الفعل: المصدر الأصلي (V1) خالياً تماماً من أي إضافات (بدون s أو ed أو ing).",
                objectNote = "المفعول به ثم كلمة دالة على المستقبل مثل (tomorrow, next week, soon).",
                detailedRuleAr = "أسهل قاعدة في الإنجليزية: (will) لا تتغير أبداً مع أي فاعل، والفعل بعدها دائماً في المصدر! وتذكّر أن نفي (will not) يُختصر إلى (won't)."
            ),
            affirmativeExamples = listOf(
                ExampleItem("I will study Lesson 10 tomorrow.", "سأدرس الدرس العاشر غداً.", "وعد وخطة بسيطة للمستقبل مع will + المصدر."),
                ExampleItem("She will help you with your homework.", "هي ستساعدك في واجبك.", "عرض مساعدة مع الضمير She و will."),
                ExampleItem("They will travel to Jeddah next month.", "سيسافرون إلى جدة الشهر القادم.", "حدث مستقبلي محدد بـ next month."),
                ExampleItem("He will become a great doctor.", "سيصبح طبيباً عظيماً.", "توقع وتفاؤل للمستقبل."),
                ExampleItem("We will meet at the café at 6 p.m.", "سنلتقي في المقهى الساعة السادسة مساءً.", "اتفاق على موعد قادم."),
                ExampleItem("It will be sunny tomorrow.", "سيكون الجو مشمساً غداً.", "بعد will يأتي الفعل be في المصدر لوصف حالة الطقس."),
                ExampleItem("I think Sudan will win the match.", "أعتقد أن السودان سيفوز بالمباراة.", "بعد I think نستخدم will للتوقع."),
                ExampleItem("The phone is ringing; I'll answer it.", "الهاتف يرن؛ سأرد عليه.", "قرار سريع لحظة الكلام باستخدام الاختصار 'll."),
                ExampleItem("You will pass the exam if you practice.", "ستنجح في الامتحان إذا تدربت.", "نتيجة مستقبلية في جملة شرطية."),
                ExampleItem("I am going to buy a new phone next week.", "سأشتري هاتفاً جديداً الأسبوع القادم.", "استخدام going to لخطة مقرر لها مسبقاً.")
            ),
            negativeRuleAr = "للنفي نضع (not) بعد (will) فتصبح (will not) واختصارها الشهير (won't) مع بقاء الفعل في المصدر.",
            negativeExamples = listOf(
                ExampleItem("I won't forget your kindness.", "لن أنسى معروفك أبداً.", "وعد منفي باستخدام won't + المصدر forget."),
                ExampleItem("She will not come to the party tonight.", "لن تأتي إلى الحفلة الليلة.", "نفي كامل باستخدام will not."),
                ExampleItem("They won't travel this summer.", "هم لن يسافروا هذا الصيف.", "قرار مستقبلي منفي مع They."),
                ExampleItem("He won't tell anyone your secret.", "لن يخبر أحداً بسرك.", "وعد بالكتمان مع won't + tell."),
                ExampleItem("We won't be late for the meeting.", "لن نتأخر عن الاجتماع.", "استخدمنا won't be لأن late صفة."),
                ExampleItem("It won't rain tomorrow according to the forecast.", "لن تمطر غداً حسب النشرة الجوية.", "توقع منفي لحالة الطقس."),
                ExampleItem("You won't regret learning English.", "لن تندم على تعلم الإنجليزية.", "تأكيد مستقبلي مع You."),
                ExampleItem("Omar won't play tomorrow because of his injury.", "لن يلعب عمر غداً بسبب إصابته.", "نفي مشاركة عمر في المستقبل."),
                ExampleItem("The store won't open on Eid morning.", "لن يفتح المتجر صباح العيد.", "حقيقة مستقبلية منفية."),
                ExampleItem("I am not going to waste my time anymore.", "لن أضيع وقتي بعد الآن.", "نفي نية مسبقة باستخدام am not going to.")
            ),
            questionRuleAr = "لتكوين السؤال نبدأ بـ (Will) ثم الفاعل ثم الفعل في المصدر. وإذا كان هناك أداة استفهام نضعها قبل Will.",
            questionExamples = listOf(
                ExampleItem("Will you help me carry this box?", "هل ستساعدني في حمل هذا الصندوق؟", "Sure, I will! / بالتأكيد سأفعل!"),
                ExampleItem("Will she come tomorrow?", "هل ستأتي غداً؟", "Yes, she will arrive at 10 a.m. / نعم، ستصل العاشرة صباحاً."),
                ExampleItem("Will they finish the project on time?", "هل سينجزون المشروع في الوقت المحدد؟", "Yes, they are working hard. / نعم، يعملون بجد."),
                ExampleItem("What will you do after graduation?", "ماذا ستفعل بعد التخرج؟", "I will look for a job in tech. / سأبحث عن وظيفة في التقنية."),
                ExampleItem("When will the flight depart?", "متى ستغادر الرحلة؟", "It will depart at midnight. / ستغادر عند منتصف الليل."),
                ExampleItem("Will he accept the offer?", "هل سيقبل العرض؟", "I hope he will. / آمل أن يقبله."),
                ExampleItem("Where will we stay in Alexandria?", "أين سنقيم في الإسكندرية؟", "We will stay near the sea. / سنقيم قرب البحر."),
                ExampleItem("Will it be cold tonight?", "هل سيكون الجو بارداً الليلة؟", "Yes, take a jacket. / نعم، خذ سترة."),
                ExampleItem("How will you get to the airport?", "كيف ستصل إلى المطار؟", "My brother will drive me. / أخي سيقلّني بالسيارة."),
                ExampleItem("Are you going to study tonight?", "هل تنوي المذاكرة الليلة؟", "Yes, for two hours. / نعم، لساعتين.")
            ),
            signalWords = listOf(
                SignalWordItem("tomorrow", "غداً", "I will see you tomorrow.", "سأراك غداً."),
                SignalWordItem("next (week/month/year)", "القادم", "She will graduate next year.", "ستتخرج العام القادم."),
                SignalWordItem("soon", "قريباً", "We will meet again soon.", "سنلتقي مجدداً قريباً."),
                SignalWordItem("in the future", "في المستقبل", "Robots will help us in the future.", "الروبوتات ستساعدنا في المستقبل."),
                SignalWordItem("I think / I hope / probably", "أعتقد / آمل / ربما", "I hope you will succeed.", "آمل أن تنجح.")
            ),
            commonMistakes = listOf(
                CommonMistakeItem("She will goes to school.", "She will go to school.", "بعد will يكون الفعل دائماً في المصدر بدون s."),
                CommonMistakeItem("I will to call you later.", "I will call you later.", "لا نضع كلمة to بين will والفعل."),
                CommonMistakeItem("He willn't come today.", "He won't come today.", "نفي will هو will not واختصاره won't وليس willn't."),
                CommonMistakeItem("Will you going to travel?", "Are you going to travel? / Will you travel?", "لا نجمع بين will و going to معاً في جملة واحدة.")
            ),
            comparison = TenseComparisonItem(
                comparedTenseId = 10,
                comparedTenseTitle = "المستقبل المستمر (Future Continuous)",
                summaryDifferenceAr = "المستقبل البسيط يخبرنا أن الفعل سيقع مستقبلاً بشكل عام، أما المستقبل المستمر فيخبرنا أن الفعل سيكون جارياً ومستمراً في ساعة محددة من المستقبل.",
                whenToUseThisAr = "للقرارات والوعود والأحداث المستقبلية العامة.",
                whenToUseOtherAr = "لتحديد ما ستكون منشغلاً بفعله في لحظة معينة غداً أو مستقبلاً.",
                thisExampleEn = "I will watch the match tomorrow.",
                thisExampleAr = "سأشاهد المباراة غداً (حقيقة عامة).",
                otherExampleEn = "At 9 p.m. tomorrow, I will be watching the match.",
                otherExampleAr = "الساعة التاسعة غداً سأكون مستمراً في مشاهدة المباراة."
            ),
            quizQuestions = listOf(
                QuizQuestion("q9_1", 9, "اختر الفعل الصحيح بعد will:", "He will ___ us tomorrow afternoon.", listOf("visits", "visited", "visit", "visiting"), 2, "بعد will نستخدم المصدر دائماً بدون أي إضافات (visit).", QuestionType.CHOOSE_CORRECT),
                QuizQuestion("q9_2", 9, "ما الاختصار الصحيح لنفي will not؟", "I ___ forget to bring the book.", listOf("willn't", "don't will", "won't", "amn't"), 2, "اختصار will not هو won't.", QuestionType.CHOOSE_CORRECT),
                QuizQuestion("q9_3", 9, "صحح الخطأ: She will to travel next week.", "She will to travel next week.", listOf("She will travel next week.", "She will traveling next week.", "She wills travel next week.", "She going travel next week."), 0, "لا نستخدم to بعد will؛ نضع الفعل المصدر مباشرة.", QuestionType.FIX_ERROR),
                QuizQuestion("q9_4", 9, "اختر الكلمة الدالة المناسبة للمستقبل:", "We will launch our new project ___.", listOf("yesterday", "two days ago", "soon", "last month"), 2, "كلمة soon (قريباً) تدل على المستقبل.", QuestionType.CHOOSE_TENSE),
                QuizQuestion("q9_5", 9, "اختر الرد المناسب لقرار سريع: الجرس يرن!", null, listOf("I am answering it.", "I answered it.", "I'll open the door.", "I have opened it."), 2, "القرار السريع المتخذ لحظة الكلام يُصاغ بـ will ('ll).", QuestionType.TRANSLATE_AR_TO_EN),
                QuizQuestion("q9_6", 9, "اختر السؤال الصحيح:", "___ you attend the meeting tomorrow?", listOf("Do", "Are", "Will", "Have"), 2, "السؤال عن فعل مستقبلي مع tomorrow يبدأ بـ Will.", QuestionType.CHOOSE_CORRECT),
                QuizQuestion("q9_7", 9, "أكمل الجملة مع going to:", "Look at those dark clouds! It ___ to rain.", listOf("will going", "is going", "are going", "going"), 1, "التنبؤ بدليل حاضر (الغيوم السوداء) يستخدم is going to.", QuestionType.CHOOSE_CORRECT),
                QuizQuestion("q9_8", 9, "اختر الترجمة الصحيحة: أعتقد أنها ستنجح.", null, listOf("I think she will succeed.", "I think she succeeds.", "I think she succeeded.", "I think she is succeed."), 0, "بعد I think للتوقعات المستقبلية نستخدم will + المصدر.", QuestionType.TRANSLATE_AR_TO_EN)
            )
        ),

        // ==================== LESSON 10: FUTURE CONTINUOUS ====================
        TenseLesson(
            id = 10,
            group = TenseGroup.FUTURE,
            englishName = "Future Continuous",
            arabicName = "المستقبل المستمر",
            taglineAr = "زمن الحدث الذي سيكون جارياً في لحظة معينة بالمستقبل",
            introMeaningAr = "المستقبل المستمر يصف فعلاً سيكون في منتصف حدوثه (مستمرّاً) في وقت محدد في المستقبل، تماماً كما نقول: غداً في مثل هذا الوقت سأكون جالساً في الطائرة.",
            introWhenToUseAr = listOf(
                "فعل سيكون مستمراً في ساعة أو وقت محدد غداً أو مستقبلاً (مثل: الساعة 10 صباحاً غداً سأكون أعمل).",
                "أحداث مستقبلية روتينية أو مجدولة ستحدث بشكل طبيعي.",
                "السؤال بلطف وأدب عن خطط شخص آخر دون إحراجه (مثل: هل ستستخدم السيارة الليلة؟)."
            ),
            introWhyUseAr = "نستخدمه لنحدد ما سيكون جارياً بالضبط في نقطة زمنية مستقبلية معينة أو لطلب شيء بأسلوب مهذب.",
            dailyLifeExamples = listOf(
                "This time tomorrow, I will be flying to Cairo." to "في مثل هذا الوقت غداً، سأكون مسافراً بالطائرة إلى القاهرة.",
                "At 8 p.m., we will be having dinner." to "الساعة الثامنة مساءً سنكون نتناول العشاء.",
                "Will you be using your laptop tonight?" to "هل ستكون مستخدماً حاسوبك الليلة؟ (سؤال مهذب)."
            ),
            structure = LessonStructure(
                formula = "Subject + will + be + Verb(-ing) + Object",
                subjectNote = "الفاعل: جميع الضمائر (I, He, She, It, You, We, They) تأخذ (will be).",
                auxiliaryNote = "الفعل المساعد المركب هو (will be).",
                verbFormNote = "شكل الفعل: الفعل الأساسي مضافاً إليه (ing) للدلالة على استمراريته مستقبلاً.",
                objectNote = "المفعول به وتعبيرات زمنية محددة مثل (at 9 p.m. tomorrow, this time next week).",
                detailedRuleAr = "احفظ المعادلة بسهولة: (will + be + V-ing). لا تحذف (be) أبداً وإلا انكسر الزمن!"
            ),
            affirmativeExamples = listOf(
                ExampleItem("At 10 a.m. tomorrow, I will be taking my exam.", "الساعة العاشرة صباح غد، سأكون أؤدي امتحاني.", "ساعة محددة غداً يكون الفعل مستمراً خلالها."),
                ExampleItem("This time next week, we will be relaxing on the beach.", "في مثل هذا الوقت الأسبوع القادم، سنكون نسترخي على الشاطئ.", "This time next week علامة كلاسيكية لهذا الزمن."),
                ExampleItem("She will be working in her office all afternoon.", "ستكون تعمل في مكتبها طوال فترة الظهيرة.", "استمرار العمل لفترة ممتدة في المستقبل."),
                ExampleItem("They will be watching the final match at 9 p.m.", "سيكونون يشاهدون المباراة النهائية الساعة التاسعة مساءً.", "حدث جارٍ في توقيت محدد مستقبلاً."),
                ExampleItem("He will be waiting for us at the airport.", "سيكون بانتظارنا في المطار.", "وصف الحالة المستمرة عند وصولنا."),
                ExampleItem("Don't call at 7 a.m.; I will be sleeping.", "لا تتصل السابعة صباحاً؛ سأكون نائماً.", "توقع استمرار النوم في ساعة محددة غداً."),
                ExampleItem("You will be speaking English fluently soon.", "ستكون تتحدث الإنجليزية بطلاقة قريباً.", "صورة مستقبلية مستمرة ومشجعة."),
                ExampleItem("Ahmed will be driving to Port Sudan tomorrow morning.", "سيكون أحمد يقود نحو بورتسودان صباح الغد.", "نشاط مستمر أثناء الصباح القادم."),
                ExampleItem("The students will be presenting their projects at noon.", "سيكون الطلاب يعرضون مشاريعهم عند الظهر.", "توقيت مستقبلي محدد (at noon)."),
                ExampleItem("We will be celebrating Eid with our family next month.", "سنكون نحتفل بالعيد مع عائلتنا الشهر القادم.", "نشاط مستقبلي متوقع ومستمر.")
            ),
            negativeRuleAr = "للنفي نضع (not) بعد (will) لتصبح (won't be) + الفعل المنتهي بـ (ing).",
            negativeExamples = listOf(
                ExampleItem("I won't be working tomorrow; it's a holiday.", "لن أكون أعمل غداً؛ إنها عطلة.", "نفي العمل المستمر غداً باستخدام won't be."),
                ExampleItem("She won't be attending the class at 4 p.m.", "لن تكون حاضرة للحصة الساعة الرابعة عصراً.", "won't be + attending."),
                ExampleItem("They won't be staying in that hotel anymore.", "لن يكونوا مقيمين في ذلك الفندق بعد الآن.", "نفي الإقامة المستقبلية."),
                ExampleItem("He won't be using his car tonight.", "لن يكون مستخدماً سيارته الليلة.", "won't be + using."),
                ExampleItem("We won't be traveling during the winter.", "لن نكون مسافرين خلال فصل الشتاء.", "نفي الاستمرارية في فترة قادمة."),
                ExampleItem("At midnight, the kids won't be playing.", "عند منتصف الليل، لن يكون الأطفال يلعبون.", "نفي نشاط في توقيت محدد."),
                ExampleItem("You won't be needing an umbrella tomorrow.", "لن تكون بحاجة إلى مظلة غداً.", "توقع منفي مستقبلي."),
                ExampleItem("Sara won't be cooking tonight; we ordered food.", "لن تكون سارة تطبخ الليلة؛ طلبنا طعاماً.", "won't be + cooking."),
                ExampleItem("It won't be raining when you arrive.", "لن تكون السماء تمطر عندما تصل.", "حالة جوية مستمرة منفية."),
                ExampleItem("I won't be studying at 11 p.m.; I'll be asleep.", "لن أكون أذاكر الساعة الحادية عشرة ليلاً؛ سأكون نائماً.", "نفي المذاكرة في ساعة محددة ليلاً.")
            ),
            questionRuleAr = "لتكوين السؤال نبدأ بـ (Will) ثم الفاعل ثم (be) ثم الفعل المنتهي بـ (ing).",
            questionExamples = listOf(
                ExampleItem("Will you be working at 6 p.m. tomorrow?", "هل ستكون تعمل الساعة السادسة مساءً غداً؟", "No, I'll be on my way home. / لا، سأكون في طريقي للمنزل."),
                ExampleItem("Will she be joining us for dinner tonight?", "هل ستنضم إلينا على العشاء الليلة؟", "Yes, she will be arriving at 8. / نعم، ستصل الثامنة."),
                ExampleItem("What will you be doing this time next year?", "ماذا ستكون تفعل في مثل هذا الوقت العام القادم؟", "I will be studying at university. / سأكون أدرس في الجامعة."),
                ExampleItem("Will they be staying for the whole week?", "هل سيبقون طوال الأسبوع؟", "No, only for three days. / لا، لثلاثة أيام فقط."),
                ExampleItem("Will he be using the printer in an hour?", "هل سيستخدم الطابعة بعد ساعة؟", "No, you can use it freely. / لا، يمكنك استخدامها بحرية."),
                ExampleItem("Where will you be living next month?", "أين ستكون تسكن الشهر القادم؟", "I'll be living near my office. / سأسكن قرب مكتبي."),
                ExampleItem("Will we be meeting again soon?", "هل سنلتقي مجدداً قريباً؟", "Yes, next Monday! / نعم، الاثنين القادم!"),
                ExampleItem("Who will be leading the workshop tomorrow?", "من سيكون يدير الورشة غداً؟", "Professor Khalid will be leading it. / الأستاذ خالد سيديرها."),
                ExampleItem("Will the shop still be open at 10 p.m.?", "هل سيبقى المحل مفتوحاً الساعة العاشرة ليلاً؟", "Yes, it closes at midnight. / نعم، يغلق منتصف الليل."),
                ExampleItem("Will you be passing by the post office?", "هل ستمر بمكتب البريد في طريقك؟", "Yes, do you need me to mail something? / نعم، هل تريدني أن أرسل شيئاً؟")
            ),
            signalWords = listOf(
                SignalWordItem("this time tomorrow / next week", "في مثل هذا الوقت غداً / الأسبوع القادم", "This time tomorrow, I'll be driving.", "في مثل هذا الوقت غداً سأكون أقود."),
                SignalWordItem("at (8 p.m.) tomorrow", "في الساعة (...) غداً", "At 8 p.m. tomorrow, we'll be eating.", "الساعة 8 غداً سنكون نأكل."),
                SignalWordItem("all day tomorrow", "طوال يوم غد", "He will be studying all day tomorrow.", "سيكون يدرس طوال يوم غد."),
                SignalWordItem("in (two years') time", "خلال (سنتين) من الآن", "In two years' time, I will be working as an engineer.", "بعد سنتين سأكون أعمل مهندساً.")
            ),
            commonMistakes = listOf(
                CommonMistakeItem("Tomorrow at 5, I will studying.", "Tomorrow at 5, I will be studying.", "نسينا كلمة be بين will و studying."),
                CommonMistakeItem("She will be sleep at midnight.", "She will be sleeping at midnight.", "بعد will be يجب إضافة ing للفعل."),
                CommonMistakeItem("I will be knowing the results tomorrow.", "I will know the results tomorrow.", "الأفعال الساكنة مثل know لا تأتي في المستقبل المستمر."),
                CommonMistakeItem("Will be you coming tonight?", "Will you be coming tonight?", "في السؤال نضع الفاعل بين Will و be.")
            ),
            comparison = TenseComparisonItem(
                comparedTenseId = 11,
                comparedTenseTitle = "المستقبل التام (Future Perfect)",
                summaryDifferenceAr = "المستقبل المستمر يعني أن الحدث سيكون (في منتصفه ولم ينتهِ بعد) عند وقت محدد مستقبلاً، بينما المستقبل التام يعني أن الحدث سيكون قد (اكتمل وانتهى) قبل ذلك الوقت.",
                whenToUseThisAr = "لحدث ما زال مستمراً في ساعة مستقبلية محددة.",
                whenToUseOtherAr = "لحدث سيكون قد تم إنجازه قبل ساعة مستقبلية محددة.",
                thisExampleEn = "At 10 p.m., I will be writing my report.",
                thisExampleAr = "الساعة 10 مساءً سأكون ما زلت أكتب تقريري.",
                otherExampleEn = "By 10 p.m., I will have written my report.",
                otherExampleAr = "بحلول الساعة 10 مساءً سأكون قد أنهيت كتابة تقريري."
            ),
            quizQuestions = listOf(
                QuizQuestion("q10_1", 10, "أكمل الجملة بالمستقبل المستمر:", "This time tomorrow, we ___ flying to Istanbul.", listOf("will", "will be", "are", "will have"), 1, "مع This time tomorrow والفعل flying نستخدم will be.", QuestionType.CHOOSE_CORRECT),
                QuizQuestion("q10_2", 10, "اختر الشكل الصحيح للفعل:", "At 9 p.m. tonight, she will be ___ for her exam.", listOf("study", "studied", "studies", "studying"), 3, "بعد will be يأتي الفعل مضافاً إليه ing.", QuestionType.CHOOSE_CORRECT),
                QuizQuestion("q10_3", 10, "صحح الجملة: Will be Ali waiting at the station?", "Will be Ali waiting at the station?", listOf("Will Ali be waiting at the station?", "Does Ali be waiting at the station?", "Is Ali will waiting at the station?", "Will Ali waiting at the station?"), 0, "الترتيب الصحيح للسؤال هو Will + Subject + be + V-ing.", QuestionType.FIX_ERROR),
                QuizQuestion("q10_4", 10, "اختر الإشارة الزمنية الأنسب للمستقبل المستمر:", "___, I will be sitting in my new office.", listOf("Yesterday morning", "This time next month", "Two days ago", "Last year"), 1, "This time next month تشير لنقطة مستقبلية محددة.", QuestionType.CHOOSE_TENSE),
                QuizQuestion("q10_5", 10, "اختر النفي الصحيح:", "Don't worry, I ___ be making any noise while you sleep.", listOf("don't", "amn't", "won't", "haven't"), 2, "نفي will be هو won't be.", QuestionType.CHOOSE_CORRECT),
                QuizQuestion("q10_6", 10, "اختر الترجمة الصحيحة: الساعة الخامسة غداً سأكون ألعب كرة القدم.", null, listOf("At 5 p.m. tomorrow, I will play football.", "At 5 p.m. tomorrow, I will be playing football.", "At 5 p.m. tomorrow, I am playing football.", "At 5 p.m. tomorrow, I will have played football."), 1, "توقيت محدد في المستقبل مع حدث جارٍ يستوجب will be playing.", QuestionType.TRANSLATE_AR_TO_EN),
                QuizQuestion("q10_7", 10, "أي جملة تستخدم أسلوب الطلب المهذب الصحيح؟", null, listOf("Will you be using your pen in a minute?", "Will you been using your pen?", "Are you will use your pen?", "Will you using your pen?"), 0, "Will you be + V-ing صيغة مهذبة للسؤال عن خطط الآخرين.", QuestionType.CHOOSE_CORRECT),
                QuizQuestion("q10_8", 10, "صحح الخطأ: He will be have a car next year.", "He will be have a car next year.", listOf("He will have a car next year.", "He will be having a car next year.", "He is will have a car next year.", "He will had a car next year."), 0, "الفعل have بمعنى التملك فعل ساكن نستخدم معه المستقبل البسيط will have.", QuestionType.FIX_ERROR)
            )
        ),

        // ==================== LESSON 11: FUTURE PERFECT ====================
        TenseLesson(
            id = 11,
            group = TenseGroup.FUTURE,
            englishName = "Future Perfect",
            arabicName = "المستقبل التام",
            taglineAr = "زمن الإنجازات التي ستكون قد اكتملت قبل موعد محدد في المستقبل",
            introMeaningAr = "المستقبل التام يضعك في نقطة مستقبلية لتنظر منها إلى الخلف؛ أي أنك تتحدث عن عمل سيكون قد تم واكتمل بالكامل قبل وصول وقت معين في المستقبل.",
            introWhenToUseAr = listOf(
                "عمل سيكون قد اكتمل قبل ساعة أو تاريخ محدد في المستقبل (مثل: بحلول الساعة 6 سأكون قد أنهيت العمل).",
                "عمل سينتهي قبل وقوع حدث مستقبلي آخر (مثل: عندما تصل، سأكون قد طبخت الغداء).",
                "التخطيط للأهداف والمشاريع مع مواعيد نهائية (Deadlines)."
            ),
            introWhyUseAr = "نستخدمه لإعطاء موعد نهائي لإتمام المهام وإبراز أن العمل سيكون منتهياً وجاهزاً بحلول ذلك الوقت.",
            dailyLifeExamples = listOf(
                "By 8 p.m., I will have finished my homework." to "بحلول الساعة الثامنة مساءً، سأكون قد أنهيت واجبي.",
                "She will have graduated by next July." to "ستكون قد تخرجت بحلول يوليو القادم.",
                "By the time you arrive, we will have cleaned the house." to "بحلول وقت وصولك، سنكون قد نظفنا المنزل."
            ),
            structure = LessonStructure(
                formula = "Subject + will + have + Past Participle (V3) + Object",
                subjectNote = "الفاعل: جميع الضمائر (مفرد وجمع) تأخذ (will have) ولا نستخدم (has) أبداً بعد will!",
                auxiliaryNote = "الفعل المساعد المركب هو (will have).",
                verbFormNote = "شكل الفعل: التصريف الثالث للفعل (V3 / Past Participle) مثل (finished, arrived, built, saved).",
                objectNote = "المفعول به مع تعبير موعد نهائي مثل (by tomorrow, by 2030, before you leave).",
                detailedRuleAr = "تحذير شائع: لا تقل أبداً (She will has finished)! بعد will دائماً نستخدم (have) مع كل الضمائر حتى He و She و It."
            ),
            affirmativeExamples = listOf(
                ExampleItem("I will have finished this course by next Friday.", "سأكون قد أنهيت هذه الدورة بحلول الجمعة القادم.", "موعد نهائي مستقبلي مع by next Friday."),
                ExampleItem("She will have written five pages by noon.", "ستكون قد كتبت خمس صفحات بحلول الظهر.", "استخدمنا will have مع She وليس has."),
                ExampleItem("They will have built the new bridge by 2028.", "سيكونون قد بنوا الجسر الجديد بحلول عام 2028.", "built هو التصريف الثالث من build."),
                ExampleItem("By the time you wake up, I will have left for work.", "بحلول وقت استيقاظك، سأكون قد غادرت للعمل.", "مغادرتي ستتم قبل استيقاظك."),
                ExampleItem("He will have saved enough money by the end of the year.", "سيكون قد ادخر مالاً كافياً بنهاية العام.", "اكتمال الادخار قبل نهاية العام."),
                ExampleItem("We will have completed all 12 lessons soon.", "سنكون قد أكملنا جميع الدروس الـ12 قريباً.", "إنجاز مكتمل قريباً في المستقبل."),
                ExampleItem("The train will have arrived before 5 o'clock.", "سيكون القطار قد وصل قبل الساعة الخامسة.", "before + توقيت مستقبلي."),
                ExampleItem("Omar will have learned 500 new words by next month.", "سيكون عمر قد تعلم 500 كلمة جديدة بحلول الشهر القادم.", "حجم الإنجاز المكتمل بحلول موعد قادم."),
                ExampleItem("The guests will have eaten by the time we get back.", "سيكون الضيوف قد أكلوا بحلول وقت عودتنا.", "eaten هو التصريف الثالث من eat."),
                ExampleItem("You will have mastered English tenses by the end of this app!", "ستكون قد أتقنت أزمنة الإنجليزية بنهاية هذا التطبيق!", "هدف مستقبلي مكتمل مع will have + V3.")
            ),
            negativeRuleAr = "للنفي نضع (not) بعد (will) لتصبح (won't have) + التصريف الثالث (V3).",
            negativeExamples = listOf(
                ExampleItem("I won't have finished the book by tonight.", "لن أكون قد أنهيت الكتاب بحلول الليلة.", "نفي الإتمام قبل الليل باستخدام won't have."),
                ExampleItem("She won't have arrived before midnight.", "لن تكون قد وصلت قبل منتصف الليل.", "won't have + arrived."),
                ExampleItem("They won't have repaired the road by Monday.", "لن يكونوا قد أصلحوا الطريق بحلول الاثنين.", "عدم اكتمال الإصلاح قبل يوم الاثنين."),
                ExampleItem("He won't have graduated by next June.", "لن يكون قد تخرج بحلول يونيو القادم.", "won't have + graduated."),
                ExampleItem("We won't have spent all our money before Friday.", "لن نكون قد أنفقنا كل مالنا قبل الجمعة.", "spent هو التصريف الثالث من spend."),
                ExampleItem("The rain won't have stopped by the time we leave.", "لن يكون المطر قد توقف بحلول وقت مغادرتنا.", "won't have + stopped."),
                ExampleItem("You won't have forgotten this lesson by tomorrow.", "لن تكون قد نسيت هذا الدرس بحلول الغد.", "forgotten هو التصريف الثالث من forget."),
                ExampleItem("The package won't have arrived before the weekend.", "لن يكون الطرد قد وصل قبل عطلة نهاية الأسبوع.", "نفي وصول الطرد قبل الموعد."),
                ExampleItem("Ali won't have returned from Cairo by 3 p.m.", "لن يكون علي قد عاد من القاهرة بحلول الثالثة عصراً.", "won't have + returned."),
                ExampleItem("We won't have solved every problem in one day.", "لن نكون قد حللنا كل مشكلة في يوم واحد.", "واقعية الإنجاز خلال يوم.")
            ),
            questionRuleAr = "لتكوين السؤال نبدأ بـ (Will) ثم الفاعل ثم (have) ثم التصريف الثالث (V3).",
            questionExamples = listOf(
                ExampleItem("Will you have finished the report by 5 p.m.?", "هل ستكون قد أنهيت التقرير بحلول الخامسة مساءً؟", "Yes, I will have sent it by 4:30. / نعم، سأرسله قبل الرابعة والنصف."),
                ExampleItem("Will she have arrived before the meeting starts?", "هل ستكون قد وصلت قبل بدء الاجتماع؟", "Yes, her flight lands early. / نعم، طائرتها تهبط مبكراً."),
                ExampleItem("How many lessons will you have completed by Friday?", "كم درساً ستكون قد أكملت بحلول الجمعة؟", "I will have completed six lessons. / سأكون قد أكملت ستة دروس."),
                ExampleItem("Will they have built the house by next year?", "هل سيكونون قد بنوا المنزل بحلول العام القادم؟", "Yes, construction is almost done. / نعم، البناء شارف على الانتهاء."),
                ExampleItem("Will he have recovered before the tournament?", "هل سيكون قد تعافى قبل البطولة؟", "Yes, the doctor says two weeks. / نعم، الطبيب يقول أسبوعين."),
                ExampleItem("By what time will we have reached Port Sudan?", "بحلول أي ساعة سنكون قد وصلنا بورتسودان؟", "By 7 p.m. / بحلول السابعة مساءً."),
                ExampleItem("Will the store have closed by 11 p.m.?", "هل سيكون المتجر قد أغلق بحلول الحادية عشرة ليلاً؟", "No, it stays open until midnight. / لا، يبقى مفتوحاً حتى منتصف الليل."),
                ExampleItem("Will Omar have paid the rent before Monday?", "هل سيكون عمر قد دفع الإيجار قبل الاثنين؟", "Yes, he already planned for it. / نعم، خطط لذلك بالفعل."),
                ExampleItem("What will you have achieved by age 30?", "ماذا ستكون قد حققت بحلول سن الثلاثين؟", "I hope I will have built my career. / آمل أن أكون قد بنيت مسيرتي المهنية."),
                ExampleItem("Will the food have cooled down by the time we sit?", "هل سيكون الطعام قد برد بحلول وقت جلوسنا؟", "No, it is still hot. / لا، ما زال ساخناً.")
            ),
            signalWords = listOf(
                SignalWordItem("by + وقت مستقبلي", "بحلول...", "By 2029, I will have graduated.", "بحلول 2029 سأكون قد تخرجت."),
                SignalWordItem("by the time + مضارع بسيط", "بحلول الوقت الذي...", "By the time he arrives, we'll have eaten.", "بحلول وقت وصوله سنكون قد أكلنا."),
                SignalWordItem("before + وقت مستقبلي", "قبل...", "She will have left before noon.", "ستكون قد غادرت قبل الظهر."),
                SignalWordItem("by the end of...", "بنهاية...", "By the end of the week, I'll have finished.", "بنهاية الأسبوع سأكون قد انتهيت.")
            ),
            commonMistakes = listOf(
                CommonMistakeItem("She will has finished by noon.", "She will have finished by noon.", "بعد will لا نستخدم has أبداً بل have دائماً."),
                CommonMistakeItem("By tomorrow, I will finish the project.", "By tomorrow, I will have finished the project.", "وجود كلمة By + وقت مستقبلي يفضل استخدام المستقبل التام لإبراز الاكتمال."),
                CommonMistakeItem("They will have build the school.", "They will have built the school.", "التصريف الثالث من build هو built."),
                CommonMistakeItem("By the time he will arrive, we'll have left.", "By the time he arrives, we'll have left.", "في جملة التوقيت بعد By the time نستخدم المضارع البسيط وليس will.")
            ),
            comparison = TenseComparisonItem(
                comparedTenseId = 12,
                comparedTenseTitle = "المستقبل التام المستمر (Future Perfect Continuous)",
                summaryDifferenceAr = "المستقبل التام يركز على (نتيجة مكتملة أو عدد منجز) قبل وقت مستقبلي، بينما المستقبل التام المستمر يركز على (طول مدة الاستمرار) حتى ذلك الوقت المستقبلي.",
                whenToUseThisAr = "لذكر كم أنجزت أو تأكيد إتمام العمل قبل موعد نهائي.",
                whenToUseOtherAr = "لذكر كم من الساعات أو السنوات ستكون قد قضيتها في الاستمرار بالعمل حتى ذلك الموعد.",
                thisExampleEn = "By 5 p.m., I will have read 4 chapters.",
                thisExampleAr = "بحلول الخامسة سأكون قد قرأت 4 فصول (التركيز على الإنجاز).",
                otherExampleEn = "By 5 p.m., I will have been reading for 3 hours.",
                otherExampleAr = "بحلول الخامسة سأكون قد أمضيت 3 ساعات في القراءة (التركيز على المدة)."
            ),
            quizQuestions = listOf(
                QuizQuestion("q11_1", 11, "اختر التكوين الصحيح للمستقبل التام:", "By 8 p.m., she ___ finished cooking.", listOf("will has", "will have", "has", "will be"), 1, "دائماً نستخدم will have حتى مع المفرد She.", QuestionType.CHOOSE_CORRECT),
                QuizQuestion("q11_2", 11, "اختر التصريف الثالث الصحيح:", "By next year, they will have ___ the new hospital.", listOf("build", "building", "built", "builds"), 2, "التصريف الثالث من build هو built.", QuestionType.CHOOSE_CORRECT),
                QuizQuestion("q11_3", 11, "اختر الكلمة الدالة الأشهر للمستقبل التام:", "___ 2030, electric cars will have become very common.", listOf("Since", "By", "Ago", "While"), 1, "حرف الجر By + تاريخ مستقبلي يعني (بحلول ذلك الوقت) وهو علامة المستقبل التام.", QuestionType.CHOOSE_TENSE),
                QuizQuestion("q11_4", 11, "صحح الخطأ: By the time you will come, I will have slept.", "By the time you will come, I will have slept.", listOf("By the time you come, I will have slept.", "By the time you came, I will have slept.", "By the time you coming, I will have slept.", "By the time you comes, I will have slept."), 0, "بعد By the time نستخدم المضارع البسيط (come) للإشارة للمستقبل.", QuestionType.FIX_ERROR),
                QuizQuestion("q11_5", 11, "اختر النفي الصحيح:", "We ___ have completed the task before noon.", listOf("haven't", "didn't", "won't", "aren't"), 2, "نفي المستقبل التام يستخدم won't have + V3.", QuestionType.CHOOSE_CORRECT),
                QuizQuestion("q11_6", 11, "اختر الترجمة الصحيحة: بحلول الغد سأكون قد حفظت كل الكلمات.", null, listOf("By tomorrow, I will have memorized all the words.", "By tomorrow, I will memorize all the words.", "By tomorrow, I will be memorizing all the words.", "By tomorrow, I have memorized all the words."), 0, "حدث سيكون قد اكتمل بحلول الغد يُصاغ بالمستقبل التام.", QuestionType.TRANSLATE_AR_TO_EN),
                QuizQuestion("q11_7", 11, "أكمل السؤال:", "Will you ___ written the essay by Monday?", listOf("has", "had", "have", "having"), 2, "بعد Will + الفاعل نستخدم have ثم التصريف الثالث.", QuestionType.CHOOSE_CORRECT),
                QuizQuestion("q11_8", 11, "اختر التصريف الثالث الصحيح للفعل write:", "He will have ___ three books by 2028.", listOf("wrote", "write", "written", "writing"), 2, "التصريف الثالث من write هو written.", QuestionType.CHOOSE_CORRECT)
            )
        ),

        // ==================== LESSON 12: FUTURE PERFECT CONTINUOUS ====================
        TenseLesson(
            id = 12,
            group = TenseGroup.FUTURE,
            englishName = "Future Perfect Continuous",
            arabicName = "المستقبل التام المستمر",
            taglineAr = "زمن حساب المدة التي سيستغرقها فعل مستمر حتى نقطة في المستقبل",
            introMeaningAr = "المستقبل التام المستمر يُستخدم عندما تقف في نقطة مستقبلية وتقيس كم من الوقت (ساعات، شهور، سنوات) سيكون الفعل قد استمر فيها دون توقف حتى تلك اللحظة.",
            introWhenToUseAr = listOf(
                "التعبير عن المدة الإجمالية لنشاط مستمر عند حلول وقت معين في المستقبل (مثل: بحلول شهر يونيو، سأكون أعمل هنا لمدة عشر سنوات).",
                "إبراز الجهد المتواصل والطويل في المستقبل حتى لحظة مستقبلية أخرى.",
                "يأتي دائماً تقريباً مع تعبيرين: موعد مستقبلي بـ (by) + مدة زمنية بـ (for)."
            ),
            introWhyUseAr = "نستخدمه للاحتفاء بالاستمرارية وحساب السنوات أو الساعات التي تكتمل عند نقطة مستقبلية معينة.",
            dailyLifeExamples = listOf(
                "By next month, I will have been studying English for two years." to "بحلول الشهر القادم، سأكون قد واصلت دراسة الإنجليزية لمدة سنتين.",
                "By 6 p.m., she will have been cooking for four hours." to "بحلول السادسة مساءً، ستكون قد أمضت أربع ساعات في الطبخ.",
                "Next week, they will have been living here for a decade." to "الأسبوع القادم، سيكملون عشر سنوات من السكن هنا."
            ),
            structure = LessonStructure(
                formula = "Subject + will + have + been + Verb(-ing) + Object",
                subjectNote = "الفاعل: جميع الضمائر تأخذ (will have been) بنفس الشكل تماماً.",
                auxiliaryNote = "الفعل المساعد المركب هو (will have been).",
                verbFormNote = "شكل الفعل: الفعل الأساسي مضافاً إليه (ing).",
                objectNote = "المفعول به متبوعاً بالمدة الزمنية (for...) والموعد المستقبلي (by...).",
                detailedRuleAr = "هذا هو الزمن الثاني عشر والأخير! تذكّر أنه يجمع كل المفاهيم معاً: المستقبل (will) + التام (have) + الاستمرار (been + V-ing) مع ذكر المدة (for) والنقطة المستقبلية (by)."
            ),
            affirmativeExamples = listOf(
                ExampleItem("By next year, I will have been teaching for ten years.", "بحلول العام القادم، سأكون قد درست لمدة عشر سنوات.", "التركيز على إتمام عشر سنوات من التدريس بحلول العام القادم."),
                ExampleItem("By 5 p.m., she will have been working for eight hours.", "بحلول الخامسة مساءً، ستكون قد عملت لمدة ثماني ساعات.", "تحديد نقطة مستقبلية (by 5 p.m.) ومدة (for 8 hours)."),
                ExampleItem("They will have been driving for six hours by the time they stop.", "سيكونون قد قادوا لست ساعات بحلول وقت توقفهم.", "مدة القيادة المستمرة حتى لحظة التوقف."),
                ExampleItem("By midnight, he will have been studying for five hours.", "بحلول منتصف الليل، سيكون قد ذاكر لمدة خمس ساعات.", "will have been + studying."),
                ExampleItem("Next September, we will have been living in Riyadh for four years.", "في سبتمبر القادم، سنكون قد عشنا في الرياض لأربع سنوات.", "حساب مدة الإقامة عند حلول شهر قادم."),
                ExampleItem("By the time the train arrives, I will have been waiting for an hour.", "بحلول وصول القطار، سأكون قد انتظرت لمدة ساعة.", "إطالة مدة الانتظار حتى الوصول."),
                ExampleItem("Omar will have been coding for three hours by dinner time.", "سيكون عمر قد برمج لثلاث ساعات بحلول وقت العشاء.", "نشاط مستمر يقاس بـ for 3 hours."),
                ExampleItem("In July, my father will have been working at the hospital for 25 years.", "في يوليو، سيكمل والدي 25 عاماً في العمل بالمستشفى.", "حساب سنوات الخدمة المستمرة."),
                ExampleItem("By noon, it will have been raining for six hours straight.", "بحلول الظهر، سيكون المطر قد هطل لست ساعات متواصلة.", "استمرار المطر دون انقطاع."),
                ExampleItem("By the end of this month, you will have been practicing daily for 30 days.", "بنهاية هذا الشهر، ستكون قد تدربت يومياً لمدة 30 يوماً.", "حساب سلسلة أيام التعلم!")
            ),
            negativeRuleAr = "للنفي نضع (not) بعد (will) لتصبح (won't have been) + فعل ينتهي بـ (ing).",
            negativeExamples = listOf(
                ExampleItem("By noon, I won't have been sleeping for long.", "بحلول الظهر، لن أكون قد نمت لمدة طويلة.", "نفي طول المدة بـ won't have been."),
                ExampleItem("She won't have been working here for a full year until May.", "لن تكون قد أكملت عاماً من العمل هنا حتى مايو.", "won't have been + working."),
                ExampleItem("They won't have been playing for two hours when it gets dark.", "لن يكونوا قد لعبوا لساعتين عندما يحل الظلام.", "نفي بلوغ مدة الساعتين."),
                ExampleItem("He won't have been studying long enough to pass without review.", "لن يكون قد ذاكر مدة كافية للنجاح دون مراجعة.", "won't have been + studying."),
                ExampleItem("We won't have been driving for more than an hour by 3 p.m.", "لن نكون قد قدنا لأكثر من ساعة بحلول الثالثة عصراً.", "نفي تجاوز ساعة من القيادة."),
                ExampleItem("You won't have been waiting long before I pick you up.", "لن تكون قد انتظرت طويلاً قبل أن آخذك بالسيارة.", "طمأنة على قصر مدة الانتظار."),
                ExampleItem("By Friday, Ahmed won't have been training for a whole month yet.", "بحلول الجمعة، لن يكون أحمد قد تدرب شهراً كاملاً بعد.", "نفي اكتمال الشهر."),
                ExampleItem("The baby won't have been crying for long; I'll go check now.", "لن يكون الطفل قد بكى طويلاً؛ سأذهب لتفقده الآن.", "won't have been + crying."),
                ExampleItem("By next week, they won't have been renovating the shop for two months.", "بحلول الأسبوع القادم، لن يكونوا قد جددوا المحل لشهرين.", "نفي بلوغ الشهرين."),
                ExampleItem("I won't have been fasting for 14 hours until sunset.", "لن أكون قد صمت 14 ساعة حتى غروب الشمس.", "نفي بلوغ المدة قبل الغروب.")
            ),
            questionRuleAr = "لتكوين السؤال نبدأ بـ (Will) ثم الفاعل ثم (have been) ثم الفعل المنتهي بـ (ing). وعادة ما نسأل بـ (How long will... have been...?).",
            questionExamples = listOf(
                ExampleItem("How long will you have been studying English by next June?", "كم ستكون قد درست الإنجليزية بحلول يونيو القادم؟", "I will have been studying it for two years. / سأكون قد درستها لسنتين."),
                ExampleItem("Will she have been teaching here for five years next month?", "هل ستكون قد درّست هنا لخمس سنوات الشهر القادم؟", "Yes, she started five years ago. / نعم، بدأت قبل خمس سنوات."),
                ExampleItem("How long will they have been driving by the time they reach Cairo?", "كم سيكونون قد قادوا بحلول وصولهم القاهرة؟", "About seven hours. / حوالي سبع ساعات."),
                ExampleItem("Will you have been waiting long when my plane lands?", "هل ستكون قد انتظرت طويلاً عندما تهبط طائرتي؟", "No, just twenty minutes. / لا، عشرين دقيقة فقط."),
                ExampleItem("How long will he have been working on this app by Friday?", "كم سيكون قد عمل على هذا التطبيق بحلول الجمعة؟", "Three full weeks. / ثلاثة أسابيع كاملة."),
                ExampleItem("Will we have been living in this house for ten years in December?", "هل سنكون قد سكنا في هذا المنزل لعشر سنوات في ديسمبر؟", "Yes, time flies! / نعم، الوقت يمر بسرعة!"),
                ExampleItem("How long will the machine have been running by 6 p.m.?", "كم ستكون الآلة قد عملت بحلول السادسة مساءً؟", "Ten hours nonstop. / عشر ساعات دون توقف."),
                ExampleItem("Will Omar have been exercising for an hour before breakfast?", "هل سيكون عمر قد تمرن لساعة قبل الفطور؟", "Yes, every morning. / نعم، كل صباح."),
                ExampleItem("How long will you have been saving before you buy the car?", "كم ستكون قد ادخرت من الوقت قبل شراء السيارة؟", "About eighteen months. / حوالي ثمانية عشر شهراً."),
                ExampleItem("Will they have been rehearsing all morning by noon?", "هل سيكونون قد تدربوا طوال الصباح بحلول الظهر؟", "Yes, since 8 a.m. / نعم، منذ الثامنة صباحاً.")
            ),
            signalWords = listOf(
                SignalWordItem("by + وقت مستقبلي + for + مدة", "بحلول ... لمدة ...", "By May, I'll have been living here for 3 years.", "بحلول مايو سأكون عشت هنا 3 سنوات."),
                SignalWordItem("for + مدة + by the time", "لمدة ... بحلول وقت...", "I'll have been waiting for an hour by the time he comes.", "سأكون انتظرت ساعة بحلول مجيئه."),
                SignalWordItem("how long ... by", "كم المدة بحلول...", "How long will you have been working by 2028?", "كم ستكون قد عملت بحلول 2028؟")
            ),
            commonMistakes = listOf(
                CommonMistakeItem("By 2028, I will have been knowing him for 10 years.", "By 2028, I will have been knowing -> By 2028, I will have known him for 10 years.", "الفعل know ساكن لا يقبل ing؛ نستخدم المستقبل التام البسيط will have known."),
                CommonMistakeItem("She will have being working for two hours.", "She will have been working for two hours.", "نستخدم been (التصريف الثالث) وليس being بعد will have."),
                CommonMistakeItem("By 5 p.m., I will be studying for 4 hours.", "By 5 p.m., I will have been studying for 4 hours.", "عند حساب إجمالي المدة حتى موعد مستقبلي نستخدم will have been وليس will be."),
                CommonMistakeItem("He will has been waiting for an hour.", "He will have been waiting for an hour.", "بعد will نستخدم have دائماً وليس has.")
            ),
            comparison = TenseComparisonItem(
                comparedTenseId = 11,
                comparedTenseTitle = "المستقبل التام (Future Perfect)",
                summaryDifferenceAr = "المستقبل التام المستمر يقيس (طول مدة النشاط المستمر) حتى نقطة مستقبلية، بينما المستقبل التام يركز على (اكتمال الحدث أو عدد المنجزات) قبل تلك النقطة.",
                whenToUseThisAr = "عند ذكر كم من الساعات أو السنوات سيستمر الفعل حتى وقت محدد مستقبلاً.",
                whenToUseOtherAr = "عند ذكر النتيجة النهائية أو الكمية المنجزة أو عند استخدام أفعال ساكنة مثل know و own.",
                thisExampleEn = "By July, I will have been learning English for 2 years.",
                thisExampleAr = "بحلول يوليو سأكون قد واصلت تعلم الإنجليزية لمدة سنتين (المدة).",
                otherExampleEn = "By July, I will have completed all 12 tenses.",
                otherExampleAr = "بحلول يوليو سأكون قد أتممت الأزمنة الـ12 كلها (الإنجاز)."
            ),
            quizQuestions = listOf(
                QuizQuestion("q12_1", 12, "أكمل الجملة بالمستقبل التام المستمر:", "By 6 p.m., I will ___ been studying for four hours.", listOf("has", "had", "have", "having"), 2, "الصيغة الثابتة هي will + have + been + V-ing.", QuestionType.CHOOSE_CORRECT),
                QuizQuestion("q12_2", 12, "اختر الفعل الصحيح:", "By next month, she will have been ___ here for five years.", listOf("work", "worked", "works", "working"), 3, "بعد will have been يأتي الفعل منتهياً بـ ing.", QuestionType.CHOOSE_CORRECT),
                QuizQuestion("q12_3", 12, "صحح الخطأ: By 2030, they will have been owning this shop for 20 years.", "By 2030, they will have been owning this shop for 20 years.", listOf("By 2030, they will have owned this shop for 20 years.", "By 2030, they will own this shop for 20 years.", "By 2030, they have owned this shop for 20 years.", "By 2030, they will be owning this shop for 20 years."), 0, "الفعل own ساكن لا يقبل الاستمرار، لذا نستخدم المستقبل التام البسيط will have owned.", QuestionType.FIX_ERROR),
                QuizQuestion("q12_4", 12, "ما التركيب الصحيح للسؤال؟", "How long ___ you have been waiting by 5 o'clock?", listOf("do", "are", "will", "have"), 2, "في المستقبل التام المستمر نبدأ السؤال بـ Will بعد أداة الاستفهام.", QuestionType.CHOOSE_CORRECT),
                QuizQuestion("q12_5", 12, "اختر العلامة المميزة لهذا الزمن:", "___ next Friday, we will have been practicing for three weeks.", listOf("By", "Since", "Ago", "Yesterday"), 0, "By + وقت مستقبلي مع for + مدة هي العلامة المميزة للمستقبل التام المستمر.", QuestionType.CHOOSE_TENSE),
                QuizQuestion("q12_6", 12, "اختر الترجمة الصحيحة: بحلول العام القادم سأكون قد عشت هنا لعشر سنوات.", null, listOf("By next year, I will have been living here for ten years.", "By next year, I will be living here for ten years.", "By next year, I have been living here for ten years.", "By next year, I lived here for ten years."), 0, "الجمع بين الموعد المستقبلي ومدة الإقامة المستمرة يستخدم will have been living.", QuestionType.TRANSLATE_AR_TO_EN),
                QuizQuestion("q12_7", 12, "اختر النفي الصحيح:", "He ___ have been sleeping long when we wake him up.", listOf("doesn't", "hasn't", "won't", "isn't"), 2, "النفي يتم بإضافة not بعد will فتصبح won't.", QuestionType.CHOOSE_CORRECT),
                QuizQuestion("q12_8", 12, "أي جملة مكتوبة بشكل سليم تماماً؟", null, listOf("By noon, she will have being cooking for 3 hours.", "By noon, she will has been cooking for 3 hours.", "By noon, she will have been cooking for 3 hours.", "By noon, she will been cooking for 3 hours."), 2, "الصيغة السليمة: Subject + will + have + been + V-ing.", QuestionType.FIX_ERROR)
            )
        )
    )
}
