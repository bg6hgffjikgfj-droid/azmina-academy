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

object PresentTensesLessons {

    val lessons: List<TenseLesson> = listOf(
        // ==================== LESSON 1: PRESENT SIMPLE ====================
        TenseLesson(
            id = 1,
            group = TenseGroup.PRESENT,
            englishName = "Present Simple",
            arabicName = "المضارع البسيط",
            taglineAr = "زمن العادات اليومية والحقائق الثابتة والمواعيد الرسمية",
            introMeaningAr = "المضارع البسيط هو الزمن الأساسي في اللغة الإنجليزية، ولا يُقصد به ما يحدث الآن في هذه اللحظة، بل يُقصد به الأفعال المتكررة (عاداتك وروتينك اليومي) والحقائق العلمية أو العامة التي لا تتغير.",
            introWhenToUseAr = listOf(
                "العادات والروتين اليومي المتكرر (مثل شرب القهوة كل صباح أو الذهاب للعمل).",
                "الحقائق العلمية والكونية الثابتة (مثل غليان الماء أو شروق الشمس).",
                "المشاعر والحالات الثابتة والمهن (مثل أين تسكن أو ماذا تحب).",
                "المواعيد والجداول الزمنية الثابتة (مثل مواعيد الطائرات والقطارات والدروس)."
            ),
            introWhyUseAr = "نستخدمه لنعبر عن أشياء صحيحة بصفة عامة أو تتكرر بانتظام في حياتنا دون التقيد بلحظة الكلام الحالية.",
            dailyLifeExamples = listOf(
                "I drink tea every morning." to "أشرب الشاي كل صباح (عادة يومية).",
                "The sun rises in the east." to "تشرق الشمس من الشرق (حقيقة ثابتة).",
                "My father works in Khartoum." to "يعمل والدي في الخرطوم (وضع دائم)."
            ),
            structure = LessonStructure(
                formula = "Subject + Verb (base / + s, es, ies) + Object",
                subjectNote = "الفاعل (Subject): ينقسم إلى مجموعتين: (I, You, We, They والجمع) يأخذون الفعل الأصلي بدون إضافة، أما (He, She, It والمفرد) فنضيف للفعل (s أو es أو ies).",
                auxiliaryNote = "الفعل المساعد (Auxiliary Verb): في الجملة المثبتة لا يظهر فعل مساعد، ولكن عند النفي والسؤال نستخدم (do) مع الجمع و(I/You)، ونستخدم (does) مع المفرد (He/She/It).",
                verbFormNote = "شكل الفعل: التصريف الأول (V1). نضيف (s) مع المفرد الغائب، ونضيف (es) إذا انتهى الفعل بـ (o, ch, sh, ss, x)، ونقلب (y) المسبوقة بساكن إلى (ies) مثل study -> studies.",
                objectNote = "المفعول به (Object) أو التكملة: يأتي بعد الفعل لإتمام معنى الجملة مثل (coffee, English, every day).",
                detailedRuleAr = "تذكّر القاعدة الذهبية: مع المفرد الغائب (He, She, It) نضيف (s) للفعل في الإثبات فقط، وبمجرد ظهور (does / doesn't) في السؤال أو النفي تعود الـ (s) للاختفاء ويعود الفعل لأصله!"
            ),
            affirmativeExamples = listOf(
                ExampleItem("I wake up at 6 a.m. every day.", "أستيقظ الساعة السادسة صباحاً كل يوم.", "عادة يومية متكررة مع الضمير I لذلك جاء الفعل wake بدون إضافة."),
                ExampleItem("She drinks coffee in the morning.", "هي تشرب القهوة في الصباح.", "روتين صباحي مع الفاعل المفرد She لذلك أضفنا s للفعل."),
                ExampleItem("They play football on Fridays.", "هم يلعبون كرة القدم أيام الجمعة.", "نشاط متكرر أسبوعياً مع الفاعل الجمع They."),
                ExampleItem("He watches the news every evening.", "هو يشاهد الأخبار كل مساء.", "انتهى الفعل watch بـ ch مع He فأضفنا es."),
                ExampleItem("Water boils at 100 degrees Celsius.", "يغلي الماء عند 100 درجة مئوية.", "حقيقة علمية ثابتة دائماً."),
                ExampleItem("Ahmed studies English at the academy.", "يدرس أحمد اللغة الإنجليزية في الأكاديمية.", "أحمد اسم مفرد (He) وانتهى study بـ y بعد ساكن فصار studies."),
                ExampleItem("We live in a peaceful neighborhood.", "نحن نعيش في حي هادئ.", "وضع دائم وحقيقة حالية مع الضمير We."),
                ExampleItem("The train leaves at 8:30 a.m.", "يغادر القطار الساعة الثامنة والنصف صباحاً.", "جدول مواعيد رسمي ثابت لوسائل المواصلات."),
                ExampleItem("My mother cooks delicious food.", "تطبخ أمي طعاماً لذيذاً.", "صفة معتادة مع الفاعل المفرد My mother (She)."),
                ExampleItem("Cats like milk very much.", "القطط تحب الحليب كثيراً.", "حقيقة عامة عن القطط (جمع) لذلك جاء الفعل like بدون s.")
            ),
            negativeRuleAr = "للنفي نضع (do not / don't) قبل الفعل مع (I, You, We, They والجمع)، ونضع (does not / doesn't) قبل الفعل مع (He, She, It والمفرد) مع حذف حرف (s) من الفعل ليعود للمصدر.",
            negativeExamples = listOf(
                ExampleItem("I do not drink soda.", "أنا لا أشرب المشروبات الغازية.", "استخدمنا do not مع الضمير I والفعل في المصدر."),
                ExampleItem("She doesn't eat fast food.", "هي لا تأكل الوجبات السريعة.", "مع She استخدمنا doesn't وحذفنا s من الفعل eat."),
                ExampleItem("They don't work on Sundays.", "هم لا يعملون أيام الأحد.", "الفاعل جمع They لذلك استخدمنا don't."),
                ExampleItem("He doesn't drive a car.", "هو لا يقود سيارة.", "استخدمنا doesn't مع He وعاد الفعل drive لأصله."),
                ExampleItem("We don't live near the airport.", "نحن لا نسكن بالقرب من المطار.", "نفي حقيقة حالية مع We باستخدام don't."),
                ExampleItem("Salma doesn't like cold weather.", "سلمى لا تحب الطقس البارد.", "سلمى مفرد غائب فأخذت doesn't والفعل like بدون s."),
                ExampleItem("You don't need a passport for this trip.", "أنت لا تحتاج جواز سفر لهذه الرحلة.", "الضمير You يأخذ don't دائماً."),
                ExampleItem("It doesn't rain much in the desert.", "لا تمطر السماء كثيراً في الصحراء.", "حقيقة طبيعية منفية مع It باستخدام doesn't."),
                ExampleItem("My friends don't smoke.", "أصدقائي لا يدخنون.", "My friends جمع لذلك نستخدم don't."),
                ExampleItem("The shop doesn't open before 9 a.m.", "المحل لا يفتح قبل التاسعة صباحاً.", "The shop مفرد غير عاقل يأخذ doesn't.")
            ),
            questionRuleAr = "لتكوين سؤال (هل) نبدأ بـ (Do) مع الجمع و(I/You) أو (Does) مع المفرد، ثم الفاعل، ثم الفعل في المصدر بدون أي إضافات. وفي أسئلة الاستفهام نضع كلمة السؤال (What, Where, When...) قبل Do/Does.",
            questionExamples = listOf(
                ExampleItem("Do you speak Arabic?", "هل تتحدث العربية؟", "Yes, I do. / نعم، أتحدثها."),
                ExampleItem("Does she work at a hospital?", "هل هي تعمل في مستشفى؟", "Yes, she does. / نعم، هي كذلك."),
                ExampleItem("Do they live in Cairo?", "هل هم يسكنون في القاهرة؟", "No, they don't. / لا، لا يسكنون هناك."),
                ExampleItem("Does he play basketball?", "هل هو يلعب كرة السلة؟", "Yes, he does. / نعم، يلعبها."),
                ExampleItem("Where do you study English?", "أين تدرس اللغة الإنجليزية؟", "I study at English Tenses Academy. / أدرس في أكاديمية الأزمنة."),
                ExampleItem("What time does the bank open?", "متى يفتح البنك؟", "It opens at 8 a.m. / يفتح الساعة الثامنة صباحاً."),
                ExampleItem("Do we have homework today?", "هل لدينا واجب اليوم؟", "Yes, we have two exercises. / نعم، لدينا تمرينان."),
                ExampleItem("Does your brother like tea?", "هل يحب أخوك الشاي؟", "No, he prefers coffee. / لا، يفضل القهوة."),
                ExampleItem("How often do you visit your grandparents?", "كم مرة تزور أجدادك؟", "I visit them every week. / أزورهم كل أسبوع."),
                ExampleItem("Why does Omar wake up early?", "لماذا يستيقظ عمر مبكراً؟", "Because he goes to school at 7 a.m. / لأنه يذهب للمدرسة السابعة صباحاً.")
            ),
            signalWords = listOf(
                SignalWordItem("always", "دائماً", "I always brush my teeth.", "أنا دائماً أنظف أسناني."),
                SignalWordItem("usually", "عادةً", "She usually walks to school.", "هي عادةً تمشي إلى المدرسة."),
                SignalWordItem("often", "غالباً", "We often visit our uncle.", "نحن غالباً نزور عمنا."),
                SignalWordItem("sometimes", "أحياناً", "He sometimes reads before sleep.", "هو أحياناً يقرأ قبل النوم."),
                SignalWordItem("never", "أبداً", "They never arrive late.", "هم لا يصلون متأخرين أبداً."),
                SignalWordItem("every day / week", "كل يوم / أسبوع", "I study English every day.", "أدرس الإنجليزية كل يوم.")
            ),
            commonMistakes = listOf(
                CommonMistakeItem("She work in a school.", "She works in a school.", "نسينا إضافة (s) للفعل لأن الفاعل She مفرد غائب."),
                CommonMistakeItem("He doesn't likes tea.", "He doesn't like tea.", "بعد doesn't يجب أن يعود الفعل للمصدر بدون (s)."),
                CommonMistakeItem("Does you like coffee?", "Do you like coffee?", "الضمير you يُعامل معاملة الجمع ويأخذ Do وليس Does."),
                CommonMistakeItem("I am go to work every day.", "I go to work every day.", "لا نضع (am/is/are) قبل الفعل الأساسي في المضارع البسيط.")
            ),
            comparison = TenseComparisonItem(
                comparedTenseId = 2,
                comparedTenseTitle = "المضارع المستمر (Present Continuous)",
                summaryDifferenceAr = "المضارع البسيط للعادات الدائمة والحقائق، بينما المضارع المستمر لما يحدث الآن لحظة الكلام فقط.",
                whenToUseThisAr = "عندما تتحدث عن روتينك اليومي أو عملك الدائم أو حقيقة لا تتغير.",
                whenToUseOtherAr = "عندما تتحدث عن فعل تراه أو تفعله الآن في هذه اللحظة بالتحديد.",
                thisExampleEn = "I read a book every night.",
                thisExampleAr = "أقرأ كتاباً كل ليلة (عادة متكررة).",
                otherExampleEn = "I am reading a book right now.",
                otherExampleAr = "أنا أقرأ كتاباً الآن في هذه اللحظة."
            ),
            quizQuestions = listOf(
                QuizQuestion("q1_1", 1, "اختر الفعل الصحيح لإكمال الجملة:", "She ___ to school by bus every morning.", listOf("go", "goes", "going", "is go"), 1, "الفاعل She مفرد غائب والجملة تدل على عادة (every morning)، لذا نضيف es للفعل ليصبح goes.", QuestionType.CHOOSE_CORRECT),
                QuizQuestion("q1_2", 1, "اختر صيغة النفي الصحيحة:", "Omar ___ eat meat.", listOf("don't", "isn't", "doesn't", "not"), 2, "عمر فاعل مفرد (He)، لذا ننفي بـ doesn't مع بقاء الفعل في المصدر.", QuestionType.CHOOSE_CORRECT),
                QuizQuestion("q1_3", 1, "اكتشف التصحيح الصحيح للجملة الخاطئة: Does she likes apples?", "Does she likes apples?", listOf("Do she likes apples?", "Does she like apples?", "Is she like apples?", "Does she liking apples?"), 1, "بعد Does يجب حذف (s) من الفعل ليعود إلى أصله (like).", QuestionType.FIX_ERROR),
                QuizQuestion("q1_4", 1, "أي كلمة دالة تناسب المضارع البسيط؟", "They ___ drink coffee in the morning.", listOf("yesterday", "always", "at the moment", "next year"), 1, "الكلمة always (دائماً) من أشهر الكلمات الدالة على العادات في المضارع البسيط.", QuestionType.CHOOSE_TENSE),
                QuizQuestion("q1_5", 1, "اختر الترجمة الإنجليزية الصحيحة: هم لا يلعبون في الشارع.", null, listOf("They doesn't play in the street.", "They not play in the street.", "They don't play in the street.", "They aren't play in the street."), 2, "الضمير They جمع فننفي باستخدام don't قبل الفعل play.", QuestionType.TRANSLATE_AR_TO_EN),
                QuizQuestion("q1_6", 1, "اختر السؤال الصحيح:", "___ you speak English well?", listOf("Does", "Are", "Is", "Do"), 3, "الضمير you يأخذ الفعل المساعد Do عند تكوين السؤال في المضارع البسيط.", QuestionType.CHOOSE_CORRECT),
                QuizQuestion("q1_7", 1, "أكمل الحقيقة العلمية التالية:", "The Earth ___ around the Sun.", listOf("move", "moves", "moving", "moved"), 1, "The Earth مفرد غير عاقل (It) والحقائق العلمية تُصاغ في المضارع البسيط بإضافة s.", QuestionType.CHOOSE_CORRECT),
                QuizQuestion("q1_8", 1, "صحّح الخطأ: My sister study medicine.", "My sister study medicine.", listOf("My sister studys medicine.", "My sister studies medicine.", "My sister studying medicine.", "My sister is study medicine."), 1, "الفعل study ينتهي بـ y مسبوقة بحرف ساكن (d) ومع المفرد نقلبها إلى ies.", QuestionType.FIX_ERROR)
            )
        ),

        // ==================== LESSON 2: PRESENT CONTINUOUS ====================
        TenseLesson(
            id = 2,
            group = TenseGroup.PRESENT,
            englishName = "Present Continuous",
            arabicName = "المضارع المستمر",
            taglineAr = "زمن الأحداث الجارية الآن لحظة الكلام والترتيبات القريبة",
            introMeaningAr = "المضارع المستمر يعبر عن فعل يحدث الآن أمام عينيك أو في هذه اللحظة أثناء حديثك، ولم ينتهِ بعد.",
            introWhenToUseAr = listOf(
                "فعل مستمر ويحدث الآن في لحظة الكلام (مثل: أنا أكتب الرسالة الآن).",
                "مواقف مؤقتة تحدث هذه الأيام أو هذا الأسبوع (مثل: أقيم في فندق هذا الأسبوع).",
                "ترتيبات وخطط مستقبلية قريبة ومؤكدة (مثل: سأسافر غداً صباحاً، والتذكرة محجوزة).",
                "التغيرات التدريجية المستمرة (مثل: الطقس يزداد برودة)."
            ),
            introWhyUseAr = "نستخدمه لنُشعر المستمع بأن الحدث حيّ ومستمر في الحدوث الآن أو أنه وضع مؤقت وليس عادة دائمة.",
            dailyLifeExamples = listOf(
                "I am studying English right now." to "أنا أدرس الإنجليزية الآن في هذه اللحظة.",
                "Look! It is raining outside." to "انظر! السماء تمطر في الخارج.",
                "She is cooking lunch at the moment." to "هي تطبخ الغداء في هذه اللحظة."
            ),
            structure = LessonStructure(
                formula = "Subject + am / is / are + Verb(-ing) + Object",
                subjectNote = "الفاعل يحدد الفعل المساعد: (I -> am)، (He, She, It والمفرد -> is)، (You, We, They والجمع -> are).",
                auxiliaryNote = "الفعل المساعد (am / is / are) أساسي جداً هنا ولا يمكن حذفه أبداً من الجملة.",
                verbFormNote = "شكل الفعل: نضيف (ing) لنهاية الفعل الأساسي. إذا انتهى الفعل بـ (e) صامتة نحذفها (write -> writing)، وإذا انتهى بساكن-متحرك-ساكن نضاعف الحرف الأخير (run -> running).",
                objectNote = "المفعول به أو الظرف الزمني مثل (now, at the moment).",
                detailedRuleAr = "تذكّر دائماً المعادلة الذهبية للمضارع المستمر: فعل مساعد (am/is/are) + فعل ينتهي بـ (ing). غياب أي جزء منهما يجعل الجملة خاطئة!"
            ),
            affirmativeExamples = listOf(
                ExampleItem("I am reading a great lesson now.", "أنا أقرأ درساً رائعاً الآن.", "الحدث يجري الآن لحظة القراءة مع الضمير I."),
                ExampleItem("She is writing an email to her teacher.", "هي تكتب بريداً إلكترونياً لمعلمها.", "فعل مستمر الآن مع She وأخذت is وحُذفت e من write."),
                ExampleItem("They are playing a match right now.", "هم يلعبون مباراة في هذه اللحظة.", "فاعل جمع They أخذ are + playing."),
                ExampleItem("He is running in the park.", "هو يركض في الحديقة.", "فعل مستمر مع He وضاعفنا n في running."),
                ExampleItem("We are learning the 12 English tenses.", "نحن نتعلم الأزمنة الإنجليزية الـ12.", "نشاط مستمر في الفترة الحالية مع We."),
                ExampleItem("The baby is sleeping quietly.", "الطفل ينام بهدوء الآن.", "الطفل مفرد أخذ is + sleeping."),
                ExampleItem("Look! The bus is coming.", "انظر! الحافلة قادمة.", "كلمة Look تنبّه لحدث يقع الآن أمام أعيننا."),
                ExampleItem("My brother is working in Dubai this month.", "أخي يعمل في دبي هذا الشهر.", "وضع مؤقت خلال هذا الشهر فقط."),
                ExampleItem("The weather is getting warmer.", "الطقس يصبح أكثر دفئاً.", "تغير تدريجي مستمر حالياً."),
                ExampleItem("You are doing a wonderful job!", "أنت تقوم بعمل رائع!", "تشجيع على أداء مستمر الآن مع You.")
            ),
            negativeRuleAr = "للنفي نضع كلمة (not) مباشرة بعد الفعل المساعد (am / is / are): فتصبح (am not / isn't / aren't) مع بقاء الـ (ing) كما هي.",
            negativeExamples = listOf(
                ExampleItem("I am not watching TV right now.", "أنا لا أشاهد التلفاز الآن.", "أضفنا not بعد am مباشرة."),
                ExampleItem("He isn't listening to the radio.", "هو لا يستمع إلى الراديو.", "اختصار is not إلى isn't مع بقاء listening."),
                ExampleItem("They aren't waiting for the train.", "هم لا ينتظرون القطار.", "نفي مع الجمع They باستخدام aren't."),
                ExampleItem("She is not sleeping at the moment.", "هي ليست نائمة في هذه اللحظة.", "نفي كامل باستخدام is not."),
                ExampleItem("We aren't going out tonight.", "نحن لن نخرج الليلة.", "نفي خطة قريبة باستخدام aren't."),
                ExampleItem("It isn't raining anymore.", "لم تعد السماء تمطر الآن.", "نفي حدث طبيعي مع It."),
                ExampleItem("You aren't paying attention.", "أنت لا تنتبه الآن.", "You تأخذ aren't."),
                ExampleItem("Ali isn't playing today because he is tired.", "علي لا يلعب اليوم لأنه متعب.", "علي مفرد يأخذ isn't."),
                ExampleItem("The children aren't making noise.", "الأطفال لا يصدرون ضجيجاً.", "The children جمع (أطفال) فيأخذ aren't."),
                ExampleItem("I am not joking; I am serious.", "أنا لا أمزح؛ أنا جاد.", "نفي مع I باستخدام am not.")
            ),
            questionRuleAr = "لتكوين السؤال نعكس ترتيب الفاعل والفعل المساعد: نبدأ بـ (Am / Is / Are) ثم الفاعل ثم الفعل المنتهي بـ (ing).",
            questionExamples = listOf(
                ExampleItem("Are you studying right now?", "هل تدرس الآن؟", "Yes, I am. / نعم، أنا أدرس الآن."),
                ExampleItem("Is she cooking dinner?", "هل هي تطبخ العشاء؟", "Yes, she is. / نعم، هي تطبخ."),
                ExampleItem("Are they coming to the party?", "هل هم قادمون إلى الحفلة؟", "No, they aren't. / لا، لن يأتوا."),
                ExampleItem("Is he working today?", "هل هو يعمل اليوم؟", "No, he is resting at home. / لا، هو يستريح في المنزل."),
                ExampleItem("What are you doing?", "ماذا تفعل الآن؟", "I am practicing English. / أنا أتدرب على الإنجليزية."),
                ExampleItem("Where is Tariq going?", "إلى أين يذهب طارق؟", "He is going to the library. / هو ذاهب إلى المكتبة."),
                ExampleItem("Am I speaking too fast?", "هل أتحدث بسرعة زائدة؟", "No, your speed is fine. / لا، سرعتك مناسبة."),
                ExampleItem("Why is the baby crying?", "لماذا يبكي الطفل؟", "Because he is hungry. / لأنه جائع."),
                ExampleItem("Are we meeting at 5 p.m.?", "هل سنلتقي الساعة الخامسة مساءً؟", "Yes, see you then! / نعم، أراك حينها!"),
                ExampleItem("Who is knocking at the door?", "من يطرق الباب؟", "It is our neighbor. / إنه جارنا.")
            ),
            signalWords = listOf(
                SignalWordItem("now", "الآن", "I am talking to you now.", "أنا أتحدث معك الآن."),
                SignalWordItem("right now", "في هذه اللحظة تماماً", "She is leaving right now.", "هي تغادر الآن."),
                SignalWordItem("at the moment", "في الوقت الحالي", "He is busy at the moment.", "هو مشغول في هذه اللحظة."),
                SignalWordItem("Look! / Listen!", "انظر! / استمع!", "Listen! Someone is singing.", "استمع! هناك شخص يغني."),
                SignalWordItem("currently", "حالياً", "We are currently living in Jeddah.", "نحن نقيم حالياً في جدة."),
                SignalWordItem("today / this week", "اليوم / هذا الأسبوع", "I am working hard this week.", "أعمل بجد هذا الأسبوع.")
            ),
            commonMistakes = listOf(
                CommonMistakeItem("She working now.", "She is working now.", "نسينا الفعل المساعد is قبل الفعل المنتهي بـ ing."),
                CommonMistakeItem("I am knowing the answer.", "I know the answer.", "أفعال الحواس والمشاعر والمعرفة (مثل know, love, want) لا تأتي في الاستمرار بل في المضارع البسيط."),
                CommonMistakeItem("Are you live here now?", "Are you living here now?", "مع Are في المستمر يجب إضافة ing للفعل."),
                CommonMistakeItem("He is writeing a letter.", "He is writing a letter.", "نحذف حرف e الصامت قبل إضافة ing.")
            ),
            comparison = TenseComparisonItem(
                comparedTenseId = 1,
                comparedTenseTitle = "المضارع البسيط (Present Simple)",
                summaryDifferenceAr = "المضارع المستمر يحدث الآن ومؤقت، أما المضارع البسيط فهو عادة دائمة أو حقيقة ثابتة.",
                whenToUseThisAr = "للوصف المباشر لما يحدث الآن أمامك أو خلال فترة مؤقتة.",
                whenToUseOtherAr = "للحديث عن عادتك المتكررة أو عملك الدائم كل يوم.",
                thisExampleEn = "Look, Mona is driving fast!",
                thisExampleAr = "انظر، منى تقود بسرعة الآن!",
                otherExampleEn = "Mona usually drives carefully.",
                otherExampleAr = "منى عادةً تقود بحذر (صفتها المعتادة)."
            ),
            quizQuestions = listOf(
                QuizQuestion("q2_1", 2, "اختر التكوين الصحيح للمضارع المستمر:", "Listen! The teacher ___ explaining the rule.", listOf("are", "is", "does", "be"), 1, "الفاعل The teacher مفرد، وبعد Listen! نستخدم المضارع المستمر مع is.", QuestionType.CHOOSE_CORRECT),
                QuizQuestion("q2_2", 2, "أكمل الجملة بالفعل الصحيح:", "We are ___ for the bus at the moment.", listOf("wait", "waits", "waiting", "waited"), 2, "وجود are مع at the moment يتطلب إضافة ing للفعل (waiting).", QuestionType.CHOOSE_CORRECT),
                QuizQuestion("q2_3", 2, "صحح الجملة: I am not understand this word.", "I am not understand this word.", listOf("I don't understand this word.", "I am not understanding this word.", "I not understand this word.", "I doesn't understand this word."), 0, "الفعل understand من أفعال الإدراك الساكنة ولا يُستخدم في المستمر، فننفيه بالمضارع البسيط.", QuestionType.FIX_ERROR),
                QuizQuestion("q2_4", 2, "أي كلمة دالة تشير غالباً إلى المضارع المستمر؟", "___! A bird is flying inside the room.", listOf("Always", "Yesterday", "Look", "Every day"), 2, "كلمات التنبيه مثل Look! و Listen! تدل على حدث يقع الآن أمامنا.", QuestionType.CHOOSE_TENSE),
                QuizQuestion("q2_5", 2, "اختر الترجمة الصحيحة: هم يبنون منزلاً جديداً هذه الأيام.", null, listOf("They build a new house these days.", "They are building a new house these days.", "They built a new house these days.", "They are build a new house these days."), 1, "حدث مؤقت مستمر هذه الأيام فنستخدم They are building.", QuestionType.TRANSLATE_AR_TO_EN),
                QuizQuestion("q2_6", 2, "اختر صيغة السؤال الصحيحة:", "What ___ your sister doing now?", listOf("do", "does", "is", "are"), 2, "your sister مفرد والفعل ينتهي بـ ing، لذا نستخدم Is.", QuestionType.CHOOSE_CORRECT),
                QuizQuestion("q2_7", 2, "ما الكتابة الصحيحة للفعل make مع ing؟", "She is ___ tea for the guests.", listOf("makeing", "making", "makking", "makes"), 1, "نحذف حرف e الصامت في نهاية make قبل إضافة ing لتصبح making.", QuestionType.CHOOSE_CORRECT),
                QuizQuestion("q2_8", 2, "اختر النفي الصحيح:", "The students ___ talking; they are silent.", listOf("isn't", "don't", "aren't", "not"), 2, "The students جمع مع الفعل talking، لذا ننفي بـ aren't.", QuestionType.CHOOSE_CORRECT)
            )
        ),

        // ==================== LESSON 3: PRESENT PERFECT ====================
        TenseLesson(
            id = 3,
            group = TenseGroup.PRESENT,
            englishName = "Present Perfect",
            arabicName = "المضارع التام",
            taglineAr = "زمن الإنجازات والخبرات والأحداث التي انتهت وأثرها باقٍ الآن",
            introMeaningAr = "المضارع التام هو الجسر الذي يربط بين الماضي والحاضر؛ نستخدمه لحدث بدأ أو وقع في الماضي ولكن نتيجته أو أثره ما زال موجوداً الآن، أو لم نذكر وقت حدوثه بالضبط.",
            introWhenToUseAr = listOf(
                "حدث انتهى للتو أو قبل قليل جداً (مثل: لقد وصلتُ للتو).",
                "فعل حدث في الماضي ونتيجته واضحة الآن (مثل: أضعتُ مفاتيحي، والآن لا أستطيع فتح الباب).",
                "الخبرات والتجارب الحياتية دون تحديد متى حدثت (مثل: هل زرت دبي من قبل؟).",
                "فعل بدأ في الماضي وما زال مستمراً حتى الحاضر مع (since / for)."
            ),
            introWhyUseAr = "نستخدمه عندما يهمنا (النتيجة الحالية) أو (هل تم الإنجاز أم لا) أكثر من اهتمامنا بالتوقيت الدقيق لحدوثه.",
            dailyLifeExamples = listOf(
                "I have finished my homework." to "لقد أنهيت واجبي (أصبحتُ جاهزاً الآن).",
                "She has lost her phone." to "لقد أضاعت هاتفها (والنتيجة أنه ضائع الآن).",
                "Have you ever visited Makkah?" to "هل سبق لك زيارة مكة؟ (سؤال عن الخبرة)."
            ),
            structure = LessonStructure(
                formula = "Subject + have / has + Past Participle (V3) + Object",
                subjectNote = "مع (I, You, We, They والجمع) نستخدم (have)، ومع (He, She, It والمفرد) نستخدم (has).",
                auxiliaryNote = "الفعل المساعد هنا هو (have) أو (has) وليس بمعنى يملك، بل هو علامة الزمن التام.",
                verbFormNote = "شكل الفعل: التصريف الثالث للفعل (V3 / Past Participle)، مثل (play -> played) للأفعال المنتظمة، و(eat -> eaten, go -> gone, see -> seen) للأفعال الشاذة.",
                objectNote = "المفعول به، وغالباً ما نرى كلمات مثل (already, just, yet, since, for).",
                detailedRuleAr = "أهم شرط للمضارع التام: لا تذكر أبداً وقتاً محدداً انتهى في الماضي مثل (yesterday أو last week). إذا ذكرت yesterday انتقل فوراً إلى الماضي البسيط!"
            ),
            affirmativeExamples = listOf(
                ExampleItem("I have finished my project.", "لقد أنهيت مشروعي.", "إنجاز تم في الماضي ونتيجته أن المشروع جاهز الآن."),
                ExampleItem("She has already cleaned the room.", "لقد نظفت الغرفة بالفعل.", "استخدمنا has مع She و already للتأكيد على تمام الفعل."),
                ExampleItem("They have just arrived at the airport.", "لقد وصلوا للتو إلى المطار.", "just تعني قبل لحظات قليلة مع have + V3."),
                ExampleItem("He has lived in Riyadh for five years.", "هو يعيش في الرياض منذ خمس سنوات.", "بدأ العيش في الماضي وما زال مستمراً حتى الآن."),
                ExampleItem("We have known each other since 2020.", "نحن نعرف بعضنا منذ عام 2020.", "since تسبق نقطة بداية الحدث في الماضي."),
                ExampleItem("Omar has broken his leg.", "كسر عمر ساقه.", "الحدث وقع وأثره (الألم والجبيرة) موجود الآن."),
                ExampleItem("I have seen that movie twice.", "لقد شاهدت ذلك الفيلم مرتين.", "عدد مرات تكرار الخبرة في حياتي حتى الآن."),
                ExampleItem("The rain has stopped.", "توقف المطر.", "الحدث انتهى ويمكننا الخروج الآن."),
                ExampleItem("My parents have traveled to Turkey.", "سافر والداي إلى تركيا.", "الخبر يركز على الحقيقة الحالية دون تحديد موعد السفر."),
                ExampleItem("Technology has changed our lives.", "غيّرت التكنولوجيا حياتنا.", "تأثير بدأ في الماضي وما زال ظاهراً في الحاضر.")
            ),
            negativeRuleAr = "للنفي نضيف (not) بعد (have / has) لتصبح (haven't / hasn't) ويبقى الفعل في التصريف الثالث (V3). وتُستخدم كلمة (yet) كثيراً في نهاية النفي بمعنى (بعد / حتى الآن).",
            negativeExamples = listOf(
                ExampleItem("I haven't finished my lunch yet.", "لم أنهِ غدائي بعد.", "نفي مع I باستخدام haven't و yet في النهاية."),
                ExampleItem("She hasn't called me today.", "هي لم تتصل بي اليوم.", "الفترة (today) لم تنتهِ بعد فاستخدمنا hasn't."),
                ExampleItem("They haven't visited the museum.", "هم لم يزوروا المتحف.", "نفي خبرة مع They باستخدام haven't + V3."),
                ExampleItem("He hasn't found his keys yet.", "هو لم يجد مفاتيحه حتى الآن.", "المفاتيح ما زالت ضائعة حتى لحظة الكلام."),
                ExampleItem("We haven't seen Ahmed since Monday.", "لم نرَ أحمد منذ يوم الاثنين.", "نفي مستمر من الاثنين حتى الآن."),
                ExampleItem("I have never eaten sushi.", "لم أتناول السوشي أبداً في حياتي.", "نستخدم never للنفي القوي بدلاً من not."),
                ExampleItem("The bus hasn't arrived yet.", "لم تصل الحافلة بعد.", "The bus مفرد يأخذ hasn't."),
                ExampleItem("You haven't answered my question.", "أنت لم تُجب على سؤالي.", "You تأخذ haven't + answered."),
                ExampleItem("My friend hasn't replied to my message.", "لم يرد صديقي على رسالتي.", "My friend مفرد غائب يأخذ hasn't."),
                ExampleItem("It hasn't rained here for months.", "لم تمطر هنا منذ شهور.", "مدة زمنية متصلة حتى الآن مع for.")
            ),
            questionRuleAr = "لتكوين السؤال نُقدّم (Have) أو (Has) قبل الفاعل، مع بقاء الفعل في التصريف الثالث (V3). ونستخدم (ever) في السؤال عن الخبرات السابقة، و(yet) في نهاية السؤال بمعنى (هل تم... بعد؟).",
            questionExamples = listOf(
                ExampleItem("Have you finished your homework yet?", "هل أنهيت واجبك بعد؟", "Yes, I have just finished it. / نعم، أنهيته للتو."),
                ExampleItem("Has she ever visited London?", "هل سبق لها أن زارت لندن؟", "No, she has never been there. / لا، لم تزرها أبداً."),
                ExampleItem("Have they arrived home?", "هل وصلوا إلى المنزل؟", "Yes, they got here five minutes ago. / نعم، وصلوا قبل 5 دقائق."),
                ExampleItem("Has he read this book?", "هل قرأ هذا الكتاب؟", "Yes, he has read it twice. / نعم، قرأه مرتين."),
                ExampleItem("How long have you lived here?", "منذ متى وأنت تسكن هنا؟", "I have lived here for three years. / أسكن هنا منذ ثلاث سنوات."),
                ExampleItem("Have you seen my glasses?", "هل رأيت نظارتي؟", "No, I haven't seen them. / لا، لم أرها."),
                ExampleItem("Has the movie started yet?", "هل بدأ الفيلم بعد؟", "No, it starts in ten minutes. / لا، سيبدأ خلال عشر دقائق."),
                ExampleItem("What have you done today?", "ماذا أنجزت اليوم؟", "I have studied two English lessons. / درست درسين في الإنجليزية."),
                ExampleItem("Have we met before?", "هل التقينا من قبل؟", "Yes, at the university! / نعم، في الجامعة!"),
                ExampleItem("Where has Khalid gone?", "أين ذهب خالد؟", "He has gone to the market. / لقد ذهب إلى السوق.")
            ),
            signalWords = listOf(
                SignalWordItem("already", "بالفعل / مسبقاً", "I have already paid the bill.", "لقد دفعت الفاتورة بالفعل."),
                SignalWordItem("just", "للتو / قبل قليل", "She has just left the office.", "لقد غادرت المكتب للتو."),
                SignalWordItem("yet", "حتى الآن / بعد (نفي وسؤال)", "Have you eaten yet?", "هل أكلت بعد؟"),
                SignalWordItem("ever", "من قبل (في السؤال)", "Have you ever ridden a camel?", "هل ركبت جملاً من قبل؟"),
                SignalWordItem("never", "أبداً (في الجملة المثبتة للنفي)", "He has never seen snow.", "لم يرَ الثلج أبداً."),
                SignalWordItem("since / for", "منذ (بداية) / لمدة (مقدار)", "I have worked here since 2021 / for 5 years.", "أعمل هنا منذ 2021 / لمدة 5 سنوات.")
            ),
            commonMistakes = listOf(
                CommonMistakeItem("I have seen him yesterday.", "I saw him yesterday.", "لا نستخدم المضارع التام مع وقت ماضٍ محدد مثل yesterday؛ نستخدم الماضي البسيط."),
                CommonMistakeItem("She has went to school.", "She has gone to school.", "went هو التصريف الثاني، أما بعد has نحتاج التصريف الثالث gone."),
                CommonMistakeItem("I am living here since 2019.", "I have lived here since 2019.", "مع since نستخدم المضارع التام (أو التام المستمر) وليس المضارع المستمر."),
                CommonMistakeItem("He have finished the work.", "He has finished the work.", "الفاعل He مفرد غائب يأخذ has وليس have.")
            ),
            comparison = TenseComparisonItem(
                comparedTenseId = 5,
                comparedTenseTitle = "الماضي البسيط (Past Simple)",
                summaryDifferenceAr = "المضارع التام يركز على النتيجة الآن دون تحديد وقت، أما الماضي البسيط فيُذكر فيه وقت ماضٍ محدد وانتهى تماماً.",
                whenToUseThisAr = "عندما يكون للحدث أثر في الحاضر أو لم تذكر متى وقع.",
                whenToUseOtherAr = "عندما تحدد متى وقع الحدث في الماضي (أمس، الأسبوع الماضي، عام 2018).",
                thisExampleEn = "I have lost my wallet.",
                thisExampleAr = "أضعت محفظتي (وما زلت أبحث عنها الآن).",
                otherExampleEn = "I lost my wallet yesterday.",
                otherExampleAr = "أضعت محفظتي أمس (حدث محدد في الماضي)."
            ),
            quizQuestions = listOf(
                QuizQuestion("q3_1", 3, "اختر الإجابة الصحيحة:", "She ___ just finished her exam.", listOf("have", "has", "is", "did"), 1, "الفاعل She مفرد يأخذ has مع التصريف الثالث finished.", QuestionType.CHOOSE_CORRECT),
                QuizQuestion("q3_2", 3, "اختر التصريف الثالث الصحيح:", "Have you ever ___ to Sudan?", listOf("go", "went", "been", "going"), 2, "للسؤال عن زيارة مكان والعودة منه نستخدم التصريف الثالث been (أو gone للذهاب دون عودة).", QuestionType.CHOOSE_CORRECT),
                QuizQuestion("q3_3", 3, "اختر الكلمة المناسبة للوقت:", "They have lived in this city ___ ten years.", listOf("since", "for", "ago", "yet"), 1, "نستخدم for قبل المدة الكاملة (ten years)، بينما since تسبق نقطة البداية.", QuestionType.CHOOSE_TENSE),
                QuizQuestion("q3_4", 3, "صحح الخطأ: We have visited Dubai last year.", "We have visited Dubai last year.", listOf("We visited Dubai last year.", "We has visited Dubai last year.", "We are visiting Dubai last year.", "We visit Dubai last year."), 0, "وجود last year (وقت ماضٍ محدد) يمنع المضارع التام ويوجب الماضي البسيط.", QuestionType.FIX_ERROR),
                QuizQuestion("q3_5", 3, "اختر الكلمة الدالة المناسبة لنهاية النفي:", "I haven't received the letter ___.", listOf("just", "already", "ever", "yet"), 3, "تأتي yet في نهاية الجمل المنفية والأسئلة في المضارع التام.", QuestionType.CHOOSE_TENSE),
                QuizQuestion("q3_6", 3, "اختر الترجمة الصحيحة: لم أرَ علي منذ عام 2022.", null, listOf("I didn't see Ali since 2022.", "I haven't seen Ali since 2022.", "I haven't saw Ali since 2022.", "I don't see Ali since 2022."), 1, "وجود since + سنة ماضية يتطلب المضارع التام المنفي haven't + V3 (seen).", QuestionType.TRANSLATE_AR_TO_EN),
                QuizQuestion("q3_7", 3, "اختر التصريف الثالث الصحيح للفعل write:", "He has ___ three stories.", listOf("write", "wrote", "written", "writing"), 2, "التصريف الثالث من write هو written.", QuestionType.CHOOSE_CORRECT),
                QuizQuestion("q3_8", 3, "اختر السؤال الصحيح:", "___ Mona finished her homework?", listOf("Does", "Is", "Have", "Has"), 3, "منى اسم مفرد غائب ومع التصريف الثالث finished نستخدم Has.", QuestionType.CHOOSE_CORRECT)
            )
        ),

        // ==================== LESSON 4: PRESENT PERFECT CONTINUOUS ====================
        TenseLesson(
            id = 4,
            group = TenseGroup.PRESENT,
            englishName = "Present Perfect Continuous",
            arabicName = "المضارع التام المستمر",
            taglineAr = "زمن الاستمرار من الماضي حتى اللحظة مع التركيز على طول المدة",
            introMeaningAr = "المضارع التام المستمر يصف فعلاً بدأ في الماضي وما زال مستمراً حتى هذه اللحظة (أو توقف للتو وترك أثراً واضحاً)، مع التركيز على المدة الزمنية واستمرارية الجهد.",
            introWhenToUseAr = listOf(
                "فعل بدأ في الماضي وما زال يحدث حتى الآن (مثل: أنا أذاكر منذ ساعتين وما زلت أذاكر).",
                "فعل كان مستمراً لفترة وتوقف للتو لكن علاماته واضحة الآن (مثل: يبدو عليك التعب! هل كنت تركض؟).",
                "التركيز على سؤال (كم المدة؟ How long) لعمل ما زال جارياً."
            ),
            introWhyUseAr = "نستخدمه لإبراز طول المدة أو الجهد المبذول في عمل مستمر من الماضي للحاضر، وليس مجرد نتيجة منتهية.",
            dailyLifeExamples = listOf(
                "I have been studying for three hours." to "أدرس منذ ثلاث ساعات (وما زلت أدرس الآن).",
                "It has been raining all morning." to "السماء تمطر طوال الصباح (الشوارع مبللة أو المطر مستمر).",
                "Why are your hands dirty? I have been fixing my bike." to "لماذا يداك متسختان؟ كنت أصلح دراجتي."
            ),
            structure = LessonStructure(
                formula = "Subject + have / has + been + Verb(-ing) + Object",
                subjectNote = "مع (I, You, We, They والجمع) نستخدم (have been)، ومع (He, She, It والمفرد) نستخدم (has been).",
                auxiliaryNote = "الفعل المساعد المركب هو (have been) أو (has been)، ولا يُفصل بينهما في الإثبات.",
                verbFormNote = "شكل الفعل: الفعل الأساسي مضافاً إليه (ing) للدلالة على الاستمرارية.",
                objectNote = "المفعول به ثم تعبير المدة الزمنية مثل (for two hours, since morning, all day).",
                detailedRuleAr = "تذكّر أن الأفعال الساكنة التي لا تقبل الاستمرار (مثل know, love, believe, own) لا تأتي في هذا الزمن بل تبقى في المضارع التام البسيط (I have known him for 5 years)."
            ),
            affirmativeExamples = listOf(
                ExampleItem("I have been waiting for you for an hour.", "أنا أنتظرك منذ ساعة كاملة.", "الانتظار بدأ قبل ساعة وما زال مستمراً الآن."),
                ExampleItem("She has been working at this company since 2021.", "هي تعمل في هذه الشركة منذ عام 2021.", "استمرار العمل من الماضي حتى الآن مع has been."),
                ExampleItem("They have been playing football all afternoon.", "هم يلعبون كرة القدم طوال فترة الظهيرة.", "التركيز على طول مدة اللعب (all afternoon)."),
                ExampleItem("He has been learning English for six months.", "هو يتعلم الإنجليزية منذ ستة أشهر.", "رحلة تعلم مستمرة حتى اليوم."),
                ExampleItem("It has been snowing since midnight.", "الثلج يتساقط منذ منتصف الليل.", "استمرارية التساقط مع الفاعل It."),
                ExampleItem("We have been painting the living room.", "كنا ندهن غرفة المعيشة (والطلاء على ملابسنا الآن).", "أثر الفعل المستمر ظاهر في الحاضر."),
                ExampleItem("Fatima has been cooking since 11 a.m.", "فاطمة تطبخ منذ الساعة 11 صباحاً.", "فاطمة مفرد فأخذت has been + cooking."),
                ExampleItem("My eyes hurt because I have been staring at the screen.", "تؤلمني عيناي لأنني كنت أحدق في الشاشة.", "تفسير سبب حالي بنشاط استمر طويلاً."),
                ExampleItem("The kids have been watching cartoons for two hours.", "الأطفال يشاهدون الرسوم المتحركة منذ ساعتين.", "جمع يأخذ have been + watching."),
                ExampleItem("You have been improving your English recently.", "أنت تطور إنجليزيتك مؤخراً.", "تطور مستمر خلال الفترة الأخيرة.")
            ),
            negativeRuleAr = "للنفي نضع (not) بعد (have) أو (has) مباشرة: (haven't been / hasn't been) + فعل ينتهي بـ (ing).",
            negativeExamples = listOf(
                ExampleItem("I haven't been sleeping well lately.", "لم أكن أنام جيداً في الآونة الأخيرة.", "نفي حالة مستمرة مؤخراً باستخدام haven't been."),
                ExampleItem("She hasn't been feeling well since yesterday.", "هي لا تشعر بتحسن منذ الأمس.", "مع She نستخدم hasn't been + feeling."),
                ExampleItem("They haven't been practicing enough this week.", "هم لم يتدربوا بما فيه الكفاية هذا الأسبوع.", "نفي الاستمرار خلال هذا الأسبوع."),
                ExampleItem("He hasn't been working here for long.", "هو لا يعمل هنا منذ وقت طويل.", "نفي طول المدة مع has not been."),
                ExampleItem("We haven't been watching much TV recently.", "لم نعد نشاهد التلفاز كثيراً مؤخراً.", "We تأخذ haven't been."),
                ExampleItem("It hasn't been raining very hard today.", "لم تكن السماء تمطر بغزارة اليوم.", "نفي شدة الاستمرار مع It."),
                ExampleItem("You haven't been listening to my advice.", "أنت لا تستمع لنصيحتي.", "نفي مستمر مع You."),
                ExampleItem("My phone hasn't been working properly.", "هاتفي لا يعمل بشكل سليم مؤخراً.", "هاتفي مفرد يأخذ hasn't been."),
                ExampleItem("The team hasn't been playing well this season.", "الفريق لا يلعب جيداً هذا الموسم.", "The team كمفرد يأخذ hasn't been."),
                ExampleItem("I haven't been eating sugar for a month.", "لم أتناول السكر منذ شهر.", "امتناع مستمر منذ شهر وحتى الآن.")
            ),
            questionRuleAr = "لتكوين السؤال نبدأ بـ (Have) أو (Has) ثم الفاعل ثم (been) ثم الفعل المنتهي بـ (ing). وغالباً يبدأ السؤال بـ (How long).",
            questionExamples = listOf(
                ExampleItem("How long have you been learning English?", "منذ متى وأنت تتعلم الإنجليزية؟", "I have been learning it for one year. / أتعلمها منذ عام واحد."),
                ExampleItem("Have you been running?", "هل كنت تركض؟ (تبدو متعباً)", "Yes, I have been jogging in the park. / نعم، كنت أركض في الحديقة."),
                ExampleItem("Has she been crying?", "هل كانت تبكي؟", "No, she has been chopping onions! / لا، كانت تقطع البصل!"),
                ExampleItem("How long has it been raining?", "منذ متى وهي تمطر؟", "It has been raining for two hours. / تمطر منذ ساعتين."),
                ExampleItem("Have they been waiting long?", "هل ينتظرون منذ وقت طويل؟", "Yes, since 9 o'clock. / نعم، منذ التاسعة."),
                ExampleItem("What have you been doing all day?", "ماذا كنت تفعل طوال اليوم؟", "I have been cleaning the house. / كنت أنظف المنزل."),
                ExampleItem("Has Ahmed been working on this app?", "هل يعمل أحمد على هذا التطبيق؟", "Yes, he has been coding all week. / نعم، يبرمج طوال الأسبوع."),
                ExampleItem("Where have you been hiding?", "أين كنت تختبئ؟", "I was in the garden! / كنت في الحديقة!"),
                ExampleItem("Have we been driving in the wrong direction?", "هل نسير بالسيارة في الاتجاه الخطأ؟", "No, we are on the right road. / لا، نحن على الطريق الصحيح."),
                ExampleItem("How long has your father been teaching?", "منذ متى ووالدك يُدرّس؟", "He has been teaching for 20 years. / يُدرّس منذ عشرين عاماً.")
            ),
            signalWords = listOf(
                SignalWordItem("for + مدة", "لمدة...", "I have been reading for two hours.", "أقرأ منذ ساعتين."),
                SignalWordItem("since + بداية", "منذ...", "She has been studying since 8 a.m.", "تدرس منذ الثامنة صباحاً."),
                SignalWordItem("all day / all morning", "طوال اليوم / الصباح", "They have been working all day.", "يعملون طوال اليوم."),
                SignalWordItem("how long", "كم المدة", "How long have you been waiting?", "منذ متى وأنت تنتظر؟"),
                SignalWordItem("lately / recently", "مؤخراً", "I have been exercising lately.", "أتمرن رياضياً مؤخراً.")
            ),
            commonMistakes = listOf(
                CommonMistakeItem("I have been knowing him for 5 years.", "I have known him for 5 years.", "الفعل know فعل ساكن لا يقبل ing، نستخدم المضارع التام البسيط."),
                CommonMistakeItem("She has waiting for an hour.", "She has been waiting for an hour.", "لا يجوز حذف been بين has والفعل المنتهي بـ ing."),
                CommonMistakeItem("I am working here since 2020.", "I have been working here since 2020.", "وجود since يربط الماضي بالحاضر فلا نستخدم am بل have been."),
                CommonMistakeItem("How long are you studying?", "How long have you been studying?", "السؤال بـ How long عن عمل ما زال مستمراً يستخدم المضارع التام المستمر.")
            ),
            comparison = TenseComparisonItem(
                comparedTenseId = 3,
                comparedTenseTitle = "المضارع التام (Present Perfect)",
                summaryDifferenceAr = "المضارع التام يركز على (النتيجة والعدد المكتمل)، بينما المضارع التام المستمر يركز على (المدة والنشاط نفسه).",
                whenToUseThisAr = "عندما تسأل (كم من الوقت استغرق النشاط؟) أو تصف نشاطاً مستمراً.",
                whenToUseOtherAr = "عندما تسأل (كم عدد الأشياء التي أنجزتها؟) أو تستخدم أفعالاً ساكنة.",
                thisExampleEn = "I have been reading for two hours.",
                thisExampleAr = "أنا أقرأ منذ ساعتين (التركيز على المدة المستمرة).",
                otherExampleEn = "I have read 50 pages.",
                otherExampleAr = "لقد قرأت 50 صفحة (التركيز على الإنجاز والعدد)."
            ),
            quizQuestions = listOf(
                QuizQuestion("q4_1", 4, "أكمل الجملة بالتكوين الصحيح:", "She ___ been studying since 7 a.m.", listOf("have", "is", "has", "was"), 2, "الفاعل She مفرد يأخذ has ثم been + studying.", QuestionType.CHOOSE_CORRECT),
                QuizQuestion("q4_2", 4, "اختر الكلمة المفقودة:", "They have been ___ football for two hours.", listOf("play", "played", "plays", "playing"), 3, "بعد have been يأتي الفعل مضافاً إليه ing.", QuestionType.CHOOSE_CORRECT),
                QuizQuestion("q4_3", 4, "صحح الخطأ: I have been loving this book since last week.", "I have been loving this book since last week.", listOf("I have loved this book since last week.", "I am loving this book since last week.", "I has loved this book since last week.", "I love this book since last week."), 0, "love من أفعال المشاعر الساكنة ولا تأتي في المستمر؛ نستخدم المضارع التام البسيط.", QuestionType.FIX_ERROR),
                QuizQuestion("q4_4", 4, "اختر التعبير الزمني المناسب للمدة:", "He has been working on the project ___.", listOf("yesterday", "all morning", "last night", "tomorrow"), 1, "all morning (طوال الصباح) يدل على استمرار العمل لفترة ممتدة.", QuestionType.CHOOSE_TENSE),
                QuizQuestion("q4_5", 4, "اختر السؤال الصحيح:", "How long ___ you been waiting here?", listOf("are", "do", "have", "has"), 2, "مع الضمير you والتصريف been نستخدم Have.", QuestionType.CHOOSE_CORRECT),
                QuizQuestion("q4_6", 4, "اختر الترجمة الصحيحة: السماء تمطر منذ ثلاث ساعات.", null, listOf("It is raining for three hours.", "It has been raining for three hours.", "It rained since three hours.", "It has rain for three hours."), 1, "حدث مستمر منذ الماضي وحتى الآن مع تحديد المدة (for three hours).", QuestionType.TRANSLATE_AR_TO_EN),
                QuizQuestion("q4_7", 4, "اختر الجملة المنفية الصحيحة:", "We ___ been sleeping well recently.", listOf("aren't", "didn't", "hasn't", "haven't"), 3, "الضمير We يأخذ haven't قبل been.", QuestionType.CHOOSE_CORRECT),
                QuizQuestion("q4_8", 4, "متى نفضل المضارع التام البسيط على التام المستمر؟", "I ___ three cups of coffee today.", listOf("have been drinking", "have drunk", "am drinking", "drinking"), 1, "عند ذكر عدد المرات أو الكمية المنجزة (three cups) نستخدم المضارع التام البسيط.", QuestionType.CHOOSE_CORRECT)
            )
        )
    )
}
