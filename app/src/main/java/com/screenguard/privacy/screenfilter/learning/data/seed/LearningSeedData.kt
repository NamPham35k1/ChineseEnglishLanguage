package com.screenguard.privacy.screenfilter.learning.data.seed

import com.screenguard.privacy.screenfilter.learning.data.entity.PhraseEntity
import com.screenguard.privacy.screenfilter.learning.data.entity.TopicEntity
import com.screenguard.privacy.screenfilter.learning.data.entity.VocabEntity

object LearningSeedData {

    const val LANG_EN = "EN"
    const val LANG_ZH = "ZH"

    fun topics(): List<TopicEntity> = (listOf(
        // ==================== ENGLISH TOPICS ====================
        TopicEntity(
            id = "en_greetings",
            language = LANG_EN,
            titleVi = "Chào hỏi & Làm quen",
            subtitle = "Greetings & Introductions",
            emoji = "👋",
            level = "A1 • Cơ bản",
            levelCode = "A1",
            colorHex = "#58CC02",
            orderIndex = 1
        ),
        TopicEntity(
            id = "en_food",
            language = LANG_EN,
            titleVi = "Ẩm thực & Gọi món",
            subtitle = "Food & Dining",
            emoji = "🍜",
            level = "A1 • Cơ bản",
            levelCode = "A1",
            colorHex = "#58CC02",
            orderIndex = 2
        ),
        TopicEntity(
            id = "en_daily",
            language = LANG_EN,
            titleVi = "Sinh hoạt hằng ngày",
            subtitle = "Daily Routine",
            emoji = "⏰",
            level = "A1 • Cơ bản",
            levelCode = "A1",
            colorHex = "#58CC02",
            orderIndex = 3
        ),
        TopicEntity(
            id = "en_travel",
            language = LANG_EN,
            titleVi = "Du lịch & Di chuyển",
            subtitle = "Travel & Transport",
            emoji = "✈️",
            level = "A2 • Sơ trung",
            levelCode = "A2",
            colorHex = "#1CB0F6",
            orderIndex = 5
        ),
        TopicEntity(
            id = "en_shopping",
            language = LANG_EN,
            titleVi = "Mua sắm & Giá cả",
            subtitle = "Shopping & Money",
            emoji = "🛍️",
            level = "A2 • Sơ trung",
            levelCode = "A2",
            colorHex = "#1CB0F6",
            orderIndex = 6
        ),
        TopicEntity(
            id = "en_work",
            language = LANG_EN,
            titleVi = "Công việc & Văn phòng",
            subtitle = "Work & Office",
            emoji = "💼",
            level = "A2 • Sơ trung",
            levelCode = "A2",
            colorHex = "#1CB0F6",
            orderIndex = 7
        ),

        // ==================== CHINESE TOPICS ====================
        TopicEntity(
            id = "zh_greetings",
            language = LANG_ZH,
            titleVi = "Chào hỏi cơ bản",
            subtitle = "问候与介绍 • HSK 1",
            emoji = "🏮",
            level = "HSK 1 • Nhập môn",
            levelCode = "HSK1",
            colorHex = "#58CC02",
            orderIndex = 1
        ),
        TopicEntity(
            id = "zh_food",
            language = LANG_ZH,
            titleVi = "Ăn uống & Nhà hàng",
            subtitle = "饮食与点菜 • HSK 1",
            emoji = "🥟",
            level = "HSK 1 • Nhập môn",
            levelCode = "HSK1",
            colorHex = "#58CC02",
            orderIndex = 2
        ),
        TopicEntity(
            id = "zh_numbers",
            language = LANG_ZH,
            titleVi = "Thời gian & Số đếm",
            subtitle = "时间与数字 • HSK 1",
            emoji = "🗓️",
            level = "HSK 1 • Nhập môn",
            levelCode = "HSK1",
            colorHex = "#58CC02",
            orderIndex = 3
        ),
        TopicEntity(
            id = "zh_family",
            language = LANG_ZH,
            titleVi = "Gia đình & Bạn bè",
            subtitle = "家庭与朋友 • HSK 1",
            emoji = "👨‍👩‍👧",
            level = "HSK 1 • Nhập môn",
            levelCode = "HSK1",
            colorHex = "#58CC02",
            orderIndex = 4
        ),
        TopicEntity(
            id = "zh_travel",
            language = LANG_ZH,
            titleVi = "Du lịch & Hỏi đường",
            subtitle = "旅游与问路 • HSK 2",
            emoji = "🚄",
            level = "HSK 2 • Sơ cấp",
            levelCode = "HSK2",
            colorHex = "#1CB0F6",
            orderIndex = 5
        ),
        TopicEntity(
            id = "zh_work",
            language = LANG_ZH,
            titleVi = "Công việc & Học tập",
            subtitle = "工作与学习 • HSK 2",
            emoji = "📚",
            level = "HSK 2 • Sơ cấp",
            levelCode = "HSK2",
            colorHex = "#1CB0F6",
            orderIndex = 6
        )
    ) + LearningSeedExtraData.extraTopics()).sortedBy { it.orderIndex }

    fun vocabularies(): List<VocabEntity> = listOf(
        // ==================== EN: GREETINGS ====================
        VocabEntity(
            id = "en_g_01", topicId = "en_greetings", language = LANG_EN,
            word = "Hello", phonetic = "/həˈloʊ/",
            meaningVi = "Xin chào",
            exampleTarget = "Hello! Nice to meet you.",
            exampleVi = "Xin chào! Rất vui được gặp bạn."
        ),
        VocabEntity(
            id = "en_g_02", topicId = "en_greetings", language = LANG_EN,
            word = "Thank you", phonetic = "/ˈθæŋk juː/",
            meaningVi = "Cảm ơn bạn",
            exampleTarget = "Thank you so much for your help.",
            exampleVi = "Cảm ơn bạn rất nhiều vì đã giúp đỡ."
        ),
        VocabEntity(
            id = "en_g_03", topicId = "en_greetings", language = LANG_EN,
            word = "Excuse me", phonetic = "/ɪkˈskjuːz miː/",
            meaningVi = "Xin lỗi / Làm phiền một chút",
            exampleTarget = "Excuse me, where is the nearest station?",
            exampleVi = "Xin lỗi, nhà ga gần nhất ở đâu ạ?"
        ),
        VocabEntity(
            id = "en_g_04", topicId = "en_greetings", language = LANG_EN,
            word = "Welcome", phonetic = "/ˈwel.kəm/",
            meaningVi = "Chào mừng / Không có gì",
            exampleTarget = "Welcome to Vietnam!",
            exampleVi = "Chào mừng bạn đến Việt Nam!"
        ),
        VocabEntity(
            id = "en_g_05", topicId = "en_greetings", language = LANG_EN,
            word = "Goodbye", phonetic = "/ɡʊdˈbaɪ/",
            meaningVi = "Tạm biệt",
            exampleTarget = "Goodbye, see you tomorrow!",
            exampleVi = "Tạm biệt, hẹn gặp lại ngày mai!"
        ),
        VocabEntity(
            id = "en_g_06", topicId = "en_greetings", language = LANG_EN,
            word = "Introduce", phonetic = "/ˌɪn.trəˈduːs/",
            meaningVi = "Giới thiệu",
            exampleTarget = "Let me introduce myself.",
            exampleVi = "Để tôi tự giới thiệu về bản thân."
        ),
        VocabEntity(
            id = "en_g_07", topicId = "en_greetings", language = LANG_EN,
            word = "Friend", phonetic = "/frend/",
            meaningVi = "Bạn bè",
            exampleTarget = "She is my best friend from college.",
            exampleVi = "Cô ấy là bạn thân nhất của tôi từ thời đại học."
        ),
        VocabEntity(
            id = "en_g_08", topicId = "en_greetings", language = LANG_EN,
            word = "Pleased", phonetic = "/pliːzd/",
            meaningVi = "Hài lòng / Vui mừng",
            exampleTarget = "I am very pleased to meet you.",
            exampleVi = "Tôi rất vui mừng được gặp bạn."
        ),

        // ==================== EN: FOOD ====================
        VocabEntity(
            id = "en_f_01", topicId = "en_food", language = LANG_EN,
            word = "Delicious", phonetic = "/dɪˈlɪʃ.əs/",
            meaningVi = "Ngon miệng",
            exampleTarget = "Vietnamese pho is really delicious.",
            exampleVi = "Phở Việt Nam thực sự rất ngon."
        ),
        VocabEntity(
            id = "en_f_02", topicId = "en_food", language = LANG_EN,
            word = "Menu", phonetic = "/ˈmen.juː/",
            meaningVi = "Thực đơn",
            exampleTarget = "Could I see the menu, please?",
            exampleVi = "Cho tôi xem thực đơn được không?"
        ),
        VocabEntity(
            id = "en_f_03", topicId = "en_food", language = LANG_EN,
            word = "Beverage", phonetic = "/ˈbev.ər.ɪdʒ/",
            meaningVi = "Đồ uống",
            exampleTarget = "Would you like a hot or cold beverage?",
            exampleVi = "Bạn muốn đồ uống nóng hay lạnh?"
        ),
        VocabEntity(
            id = "en_f_04", topicId = "en_food", language = LANG_EN,
            word = "Spicy", phonetic = "/ˈspaɪ.si/",
            meaningVi = "Cay",
            exampleTarget = "I like spicy food, but not too hot.",
            exampleVi = "Tôi thích đồ ăn cay, nhưng không quá cay."
        ),
        VocabEntity(
            id = "en_f_05", topicId = "en_food", language = LANG_EN,
            word = "Bill", phonetic = "/bɪl/",
            meaningVi = "Hóa đơn tính tiền",
            exampleTarget = "Can we have the bill, please?",
            exampleVi = "Cho chúng tôi xin hóa đơn tính tiền nhé?"
        ),
        VocabEntity(
            id = "en_f_06", topicId = "en_food", language = LANG_EN,
            word = "Breakfast", phonetic = "/ˈbrek.fəst/",
            meaningVi = "Bữa sáng",
            exampleTarget = "I usually have coffee and bread for breakfast.",
            exampleVi = "Tôi thường ăn bánh mì và uống cà phê vào bữa sáng."
        ),
        VocabEntity(
            id = "en_f_07", topicId = "en_food", language = LANG_EN,
            word = "Vegetarian", phonetic = "/ˌvedʒ.əˈter.i.ən/",
            meaningVi = "Người ăn chay / Món chay",
            exampleTarget = "Do you have any vegetarian dishes?",
            exampleVi = "Quán bạn có món chay nào không?"
        ),
        VocabEntity(
            id = "en_f_08", topicId = "en_food", language = LANG_EN,
            word = "Dessert", phonetic = "/dɪˈzɜːrt/",
            meaningVi = "Món tráng miệng",
            exampleTarget = "Let's order mango pudding for dessert.",
            exampleVi = "Hãy gọi bánh pudding xoài để tráng miệng nhé."
        ),

        // ==================== EN: TRAVEL ====================
        VocabEntity(
            id = "en_t_01", topicId = "en_travel", language = LANG_EN,
            word = "Airport", phonetic = "/ˈer.pɔːrt/",
            meaningVi = "Sân bay",
            exampleTarget = "We need to arrive at the airport two hours early.",
            exampleVi = "Chúng ta cần đến sân bay sớm hai tiếng."
        ),
        VocabEntity(
            id = "en_t_02", topicId = "en_travel", language = LANG_EN,
            word = "Passport", phonetic = "/ˈpæs.pɔːrt/",
            meaningVi = "Hộ chiếu",
            exampleTarget = "Don't forget to bring your passport.",
            exampleVi = "Đừng quên mang theo hộ chiếu của bạn."
        ),
        VocabEntity(
            id = "en_t_03", topicId = "en_travel", language = LANG_EN,
            word = "Reservation", phonetic = "/ˌrez.ərˈveɪ.ʃən/",
            meaningVi = "Đặt chỗ trước",
            exampleTarget = "I have a hotel reservation under my name.",
            exampleVi = "Tôi đã đặt phòng khách sạn dưới tên của mình."
        ),
        VocabEntity(
            id = "en_t_04", topicId = "en_travel", language = LANG_EN,
            word = "Luggage", phonetic = "/ˈlʌɡ.ɪdʒ/",
            meaningVi = "Hành lý",
            exampleTarget = "Where can I pick up my luggage?",
            exampleVi = "Tôi có thể lấy hành lý ở đâu?"
        ),
        VocabEntity(
            id = "en_t_05", topicId = "en_travel", language = LANG_EN,
            word = "Ticket", phonetic = "/ˈtɪk.ɪt/",
            meaningVi = "Vé (tàu, xe, máy bay)",
            exampleTarget = "I booked a round-trip ticket to Da Nang.",
            exampleVi = "Tôi đã đặt vé khứ hồi đi Đà Nẵng."
        ),
        VocabEntity(
            id = "en_t_06", topicId = "en_travel", language = LANG_EN,
            word = "Direction", phonetic = "/dəˈrek.ʃən/",
            meaningVi = "Phương hướng / Chỉ đường",
            exampleTarget = "Thank you for giving me directions.",
            exampleVi = "Cảm ơn bạn đã chỉ đường cho tôi."
        ),
        VocabEntity(
            id = "en_t_07", topicId = "en_travel", language = LANG_EN,
            word = "Departure", phonetic = "/dɪˈpɑːr.tʃər/",
            meaningVi = "Sự khởi hành",
            exampleTarget = "Check the departure time on the screen.",
            exampleVi = "Hãy kiểm tra giờ khởi hành trên màn hình."
        ),
        VocabEntity(
            id = "en_t_08", topicId = "en_travel", language = LANG_EN,
            word = "Destination", phonetic = "/ˌdes.tɪˈneɪ.ʃən/",
            meaningVi = "Điểm đến",
            exampleTarget = "Hoi An is a famous tourist destination.",
            exampleVi = "Hội An là một điểm đến du lịch nổi tiếng."
        ),

        // ==================== EN: WORK ====================
        VocabEntity(
            id = "en_w_01", topicId = "en_work", language = LANG_EN,
            word = "Meeting", phonetic = "/ˈmiː.tɪŋ/",
            meaningVi = "Cuộc họp",
            exampleTarget = "We have a team meeting at 9 AM.",
            exampleVi = "Chúng ta có cuộc họp nhóm lúc 9 giờ sáng."
        ),
        VocabEntity(
            id = "en_w_02", topicId = "en_work", language = LANG_EN,
            word = "Deadline", phonetic = "/ˈded.laɪn/",
            meaningVi = "Hạn chót",
            exampleTarget = "We must finish this report before the deadline.",
            exampleVi = "Chúng ta phải hoàn thành báo cáo này trước hạn chót."
        ),
        VocabEntity(
            id = "en_w_03", topicId = "en_work", language = LANG_EN,
            word = "Colleague", phonetic = "/ˈkɑː.liːɡ/",
            meaningVi = "Đồng nghiệp",
            exampleTarget = "My colleagues are very friendly and supportive.",
            exampleVi = "Đồng nghiệp của tôi rất thân thiện và hay giúp đỡ."
        ),
        VocabEntity(
            id = "en_w_04", topicId = "en_work", language = LANG_EN,
            word = "Schedule", phonetic = "/ˈskedʒ.uːl/",
            meaningVi = "Lịch trình",
            exampleTarget = "Let me check my schedule for next week.",
            exampleVi = "Để tôi kiểm tra lịch trình tuần tới của mình."
        ),
        VocabEntity(
            id = "en_w_05", topicId = "en_work", language = LANG_EN,
            word = "Project", phonetic = "/ˈprɑː.dʒekt/",
            meaningVi = "Dự án",
            exampleTarget = "We are launching a new mobile project.",
            exampleVi = "Chúng tôi đang khởi động một dự án di động mới."
        ),
        VocabEntity(
            id = "en_w_06", topicId = "en_work", language = LANG_EN,
            word = "Salary", phonetic = "/ˈsæl.ər.i/",
            meaningVi = "Tiền lương",
            exampleTarget = "He received a salary increase this year.",
            exampleVi = "Anh ấy đã được tăng lương trong năm nay."
        ),
        VocabEntity(
            id = "en_w_07", topicId = "en_work", language = LANG_EN,
            word = "Interview", phonetic = "/ˈɪn.tər.vjuː/",
            meaningVi = "Buổi phỏng vấn",
            exampleTarget = "Good luck with your job interview!",
            exampleVi = "Chúc bạn may mắn với buổi phỏng vấn xin việc!"
        ),
        VocabEntity(
            id = "en_w_08", topicId = "en_work", language = LANG_EN,
            word = "Feedback", phonetic = "/ˈfiːd.bæk/",
            meaningVi = "Phản hồi / Góp ý",
            exampleTarget = "I appreciate your honest feedback.",
            exampleVi = "Tôi rất trân trọng những góp ý chân thành của bạn."
        ),

        // ==================== EN: DAILY ====================
        VocabEntity(
            id = "en_d_01", topicId = "en_daily", language = LANG_EN,
            word = "Wake up", phonetic = "/weɪk ʌp/",
            meaningVi = "Thức dậy",
            exampleTarget = "I wake up at 6:30 every morning.",
            exampleVi = "Tôi thức dậy lúc 6:30 mỗi sáng."
        ),
        VocabEntity(
            id = "en_d_02", topicId = "en_daily", language = LANG_EN,
            word = "Exercise", phonetic = "/ˈek.sər.saɪz/",
            meaningVi = "Tập thể dục",
            exampleTarget = "Regular exercise keeps you healthy.",
            exampleVi = "Tập thể dục đều đặn giúp bạn khỏe mạnh."
        ),
        VocabEntity(
            id = "en_d_03", topicId = "en_daily", language = LANG_EN,
            word = "Commute", phonetic = "/kəˈmjuːt/",
            meaningVi = "Đi lại (đi làm/đi học)",
            exampleTarget = "My daily commute takes about 30 minutes.",
            exampleVi = "Quãng đường đi làm hằng ngày của tôi mất khoảng 30 phút."
        ),
        VocabEntity(
            id = "en_d_04", topicId = "en_daily", language = LANG_EN,
            word = "Relax", phonetic = "/rɪˈlæks/",
            meaningVi = "Thư giãn",
            exampleTarget = "I like to listen to music to relax.",
            exampleVi = "Tôi thích nghe nhạc để thư giãn."
        ),
        VocabEntity(
            id = "en_d_05", topicId = "en_daily", language = LANG_EN,
            word = "Habit", phonetic = "/ˈhæb.ɪt/",
            meaningVi = "Thói quen",
            exampleTarget = "Reading before bed is a great habit.",
            exampleVi = "Đọc sách trước khi ngủ là một thói quen tuyệt vời."
        ),
        VocabEntity(
            id = "en_d_06", topicId = "en_daily", language = LANG_EN,
            word = "Weather", phonetic = "/ˈweð.ər/",
            meaningVi = "Thời tiết",
            exampleTarget = "The weather is sunny and cool today.",
            exampleVi = "Thời tiết hôm nay có nắng và mát mẻ."
        ),
        VocabEntity(
            id = "en_d_07", topicId = "en_daily", language = LANG_EN,
            word = "Prepare", phonetic = "/prɪˈper/",
            meaningVi = "Chuẩn bị",
            exampleTarget = "She is preparing dinner for the family.",
            exampleVi = "Cô ấy đang chuẩn bị bữa tối cho gia đình."
        ),
        VocabEntity(
            id = "en_d_08", topicId = "en_daily", language = LANG_EN,
            word = "Weekend", phonetic = "/ˈwiːk.end/",
            meaningVi = "Cuối tuần",
            exampleTarget = "What are your plans for the weekend?",
            exampleVi = "Kế hoạch cuối tuần của bạn là gì?"
        ),

        // ==================== EN: SHOPPING ====================
        VocabEntity(
            id = "en_s_01", topicId = "en_shopping", language = LANG_EN,
            word = "Discount", phonetic = "/ˈdɪs.kaʊnt/",
            meaningVi = "Giảm giá",
            exampleTarget = "This jacket has a 20% discount today.",
            exampleVi = "Chiếc áo khoác này hôm nay được giảm giá 20%."
        ),
        VocabEntity(
            id = "en_s_02", topicId = "en_shopping", language = LANG_EN,
            word = "Receipt", phonetic = "/rɪˈsiːt/",
            meaningVi = "Biên lai / Hóa đơn",
            exampleTarget = "Please keep your receipt for returns.",
            exampleVi = "Vui lòng giữ biên lai để đổi trả hàng."
        ),
        VocabEntity(
            id = "en_s_03", topicId = "en_shopping", language = LANG_EN,
            word = "Affordable", phonetic = "/əˈfɔːr.də.bəl/",
            meaningVi = "Giá cả phải chăng",
            exampleTarget = "This store offers affordable clothes.",
            exampleVi = "Cửa hàng này bán quần áo giá cả phải chăng."
        ),
        VocabEntity(
            id = "en_s_04", topicId = "en_shopping", language = LANG_EN,
            word = "Cashier", phonetic = "/kæʃˈɪr/",
            meaningVi = "Thu ngân",
            exampleTarget = "You can pay at the cashier over there.",
            exampleVi = "Bạn có thể thanh toán tại quầy thu ngân đằng kia."
        ),
        VocabEntity(
            id = "en_s_05", topicId = "en_shopping", language = LANG_EN,
            word = "Quality", phonetic = "/ˈkwɑː.lə.ti/",
            meaningVi = "Chất lượng",
            exampleTarget = "The quality of this bag is excellent.",
            exampleVi = "Chất lượng của chiếc túi này rất tuyệt vời."
        ),
        VocabEntity(
            id = "en_s_06", topicId = "en_shopping", language = LANG_EN,
            word = "Try on", phonetic = "/traɪ ɑːn/",
            meaningVi = "Mặc thử / Đi thử",
            exampleTarget = "Can I try on this shirt in medium?",
            exampleVi = "Tôi có thể mặc thử chiếc áo này cỡ M không?"
        ),
        VocabEntity(
            id = "en_s_07", topicId = "en_shopping", language = LANG_EN,
            word = "Refund", phonetic = "/ˈriː.fʌnd/",
            meaningVi = "Hoàn tiền",
            exampleTarget = "I would like to ask for a refund.",
            exampleVi = "Tôi muốn yêu cầu hoàn tiền."
        ),
        VocabEntity(
            id = "en_s_08", topicId = "en_shopping", language = LANG_EN,
            word = "Credit card", phonetic = "/ˈkred.ɪt kɑːrd/",
            meaningVi = "Thẻ tín dụng",
            exampleTarget = "Do you accept credit cards here?",
            exampleVi = "Ở đây có chấp nhận thẻ tín dụng không?"
        ),

        // ==================== ZH: GREETINGS ====================
        VocabEntity(
            id = "zh_g_01", topicId = "zh_greetings", language = LANG_ZH,
            word = "你好", phonetic = "nǐ hǎo", hanViet = "Nhĩ hảo",
            meaningVi = "Xin chào",
            exampleTarget = "你好！很高兴认识你。",
            examplePhonetic = "Nǐ hǎo! Hěn gāoxìng rènshi nǐ.",
            exampleVi = "Xin chào! Rất vui được làm quen với bạn."
        ),
        VocabEntity(
            id = "zh_g_02", topicId = "zh_greetings", language = LANG_ZH,
            word = "谢谢", phonetic = "xièxie", hanViet = "Tạ tạ",
            meaningVi = "Cảm ơn",
            exampleTarget = "非常谢谢你的帮助！",
            examplePhonetic = "Fēicháng xièxie nǐ de bāngzhù!",
            exampleVi = "Vô cùng cảm ơn sự giúp đỡ của bạn!"
        ),
        VocabEntity(
            id = "zh_g_03", topicId = "zh_greetings", language = LANG_ZH,
            word = "不客气", phonetic = "bú kèqi", hanViet = "Bất khách khí",
            meaningVi = "Đừng khách sáo / Không có gì",
            exampleTarget = "不客气，这是我应该做的。",
            examplePhonetic = "Bú kèqi, zhè shì wǒ yīnggāi zuò de.",
            exampleVi = "Không có gì, đây là việc tôi nên làm."
        ),
        VocabEntity(
            id = "zh_g_04", topicId = "zh_greetings", language = LANG_ZH,
            word = "对不起", phonetic = "duìbuqǐ", hanViet = "Đối bất khởi",
            meaningVi = "Xin lỗi",
            exampleTarget = "对不起，我来晚了。",
            examplePhonetic = "Duìbuqǐ, wǒ lái wǎn le.",
            exampleVi = "Xin lỗi, tôi đến muộn rồi."
        ),
        VocabEntity(
            id = "zh_g_05", topicId = "zh_greetings", language = LANG_ZH,
            word = "没关系", phonetic = "méi guānxi", hanViet = "Một quan hệ",
            meaningVi = "Không sao đâu",
            exampleTarget = "没关系，别担心。",
            examplePhonetic = "Méi guānxi, bié dānxīn.",
            exampleVi = "Không sao đâu, đừng lo lắng."
        ),
        VocabEntity(
            id = "zh_g_06", topicId = "zh_greetings", language = LANG_ZH,
            word = "再见", phonetic = "zàijiàn", hanViet = "Tái kiến",
            meaningVi = "Tạm biệt / Hẹn gặp lại",
            exampleTarget = "明天见，再见！",
            examplePhonetic = "Míngtiān jiàn, zàijiàn!",
            exampleVi = "Ngày mai gặp lại nhé, tạm biệt!"
        ),
        VocabEntity(
            id = "zh_g_07", topicId = "zh_greetings", language = LANG_ZH,
            word = "请问", phonetic = "qǐngwèn", hanViet = "Thỉnh vấn",
            meaningVi = "Xin hỏi",
            exampleTarget = "请问，你叫什么名字？",
            examplePhonetic = "Qǐngwèn, nǐ jiào shénme míngzi?",
            exampleVi = "Xin hỏi, bạn tên là gì?"
        ),
        VocabEntity(
            id = "zh_g_08", topicId = "zh_greetings", language = LANG_ZH,
            word = "欢迎", phonetic = "huānyíng", hanViet = "Hoan nghênh",
            meaningVi = "Chào mừng / Hoan nghênh",
            exampleTarget = "欢迎你来越南旅游！",
            examplePhonetic = "Huānyíng nǐ lái Yuènán lǚyóu!",
            exampleVi = "Chào mừng bạn đến Việt Nam du lịch!"
        ),

        // ==================== ZH: FOOD ====================
        VocabEntity(
            id = "zh_f_01", topicId = "zh_food", language = LANG_ZH,
            word = "好吃", phonetic = "hǎochī", hanViet = "Hảo ngật",
            meaningVi = "Ngon miệng",
            exampleTarget = "越南河粉非常好吃。",
            examplePhonetic = "Yuènán héfěn fēicháng hǎochī.",
            exampleVi = "Phở Việt Nam vô cùng ngon."
        ),
        VocabEntity(
            id = "zh_f_02", topicId = "zh_food", language = LANG_ZH,
            word = "菜单", phonetic = "càidān", hanViet = "Thái đơn",
            meaningVi = "Thực đơn",
            exampleTarget = "服务员，请给我看一下菜单。",
            examplePhonetic = "Fúwùyuán, qǐng gěi wǒ kàn yíxià càidān.",
            exampleVi = "Phục vụ ơi, cho tôi xem thực đơn một chút."
        ),
        VocabEntity(
            id = "zh_f_03", topicId = "zh_food", language = LANG_ZH,
            word = "喝茶", phonetic = "hē chá", hanViet = "Hát trà",
            meaningVi = "Uống trà",
            exampleTarget = "我喜欢早上喝茶。",
            examplePhonetic = "Wǒ xǐhuan zǎoshang hē chá.",
            exampleVi = "Tôi thích uống trà vào buổi sáng."
        ),
        VocabEntity(
            id = "zh_f_04", topicId = "zh_food", language = LANG_ZH,
            word = "米饭", phonetic = "mǐfàn", hanViet = "Mễ phạn",
            meaningVi = "Cơm trắng",
            exampleTarget = "请给我一碗米饭。",
            examplePhonetic = "Qǐng gěi wǒ yì wǎn mǐfàn.",
            exampleVi = "Cho tôi một bát cơm nhé."
        ),
        VocabEntity(
            id = "zh_f_05", topicId = "zh_food", language = LANG_ZH,
            word = "面条", phonetic = "miàntiáo", hanViet = "Diện điều",
            meaningVi = "Mì sợi",
            exampleTarget = "这家的牛肉面条很香。",
            examplePhonetic = "Zhè jiā de niúròu miàntiáo hěn xiāng.",
            exampleVi = "Mì bò ở quán này rất thơm."
        ),
        VocabEntity(
            id = "zh_f_06", topicId = "zh_food", language = LANG_ZH,
            word = "买单", phonetic = "mǎidān", hanViet = "Mãi đơn",
            meaningVi = "Tính tiền / Thanh toán",
            exampleTarget = "你好，我们要买单。",
            examplePhonetic = "Nǐ hǎo, wǒmen yào mǎidān.",
            exampleVi = "Chào bạn, chúng tôi muốn tính tiền."
        ),
        VocabEntity(
            id = "zh_f_07", topicId = "zh_food", language = LANG_ZH,
            word = "水果", phonetic = "shuǐguǒ", hanViet = "Thủy quả",
            meaningVi = "Hoa quả / Trái cây",
            exampleTarget = "每天吃水果对身体很好。",
            examplePhonetic = "Měitiān chī shuǐguǒ duì shēntǐ hěn hǎo.",
            exampleVi = "Ăn trái cây mỗi ngày rất tốt cho sức khỏe."
        ),
        VocabEntity(
            id = "zh_f_08", topicId = "zh_food", language = LANG_ZH,
            word = "咖啡", phonetic = "kāfēi", hanViet = "Ca phê",
            meaningVi = "Cà phê",
            exampleTarget = "我要一杯冰牛奶咖啡。",
            examplePhonetic = "Wǒ yào yì bēi bīng niúnǎi kāfēi.",
            exampleVi = "Tôi muốn một ly cà phê sữa đá."
        ),

        // ==================== ZH: NUMBERS & TIME ====================
        VocabEntity(
            id = "zh_n_01", topicId = "zh_numbers", language = LANG_ZH,
            word = "今天", phonetic = "jīntiān", hanViet = "Kim thiên",
            meaningVi = "Hôm nay",
            exampleTarget = "今天天气很好。",
            examplePhonetic = "Jīntiān tiānqì hěn hǎo.",
            exampleVi = "Thời tiết hôm nay rất đẹp."
        ),
        VocabEntity(
            id = "zh_n_02", topicId = "zh_numbers", language = LANG_ZH,
            word = "明天", phonetic = "míngtiān", hanViet = "Minh thiên",
            meaningVi = "Ngày mai",
            exampleTarget = "明天上午我有课。",
            examplePhonetic = "Míngtiān shàngwǔ wǒ yǒu kè.",
            exampleVi = "Sáng mai tôi có tiết học."
        ),
        VocabEntity(
            id = "zh_n_03", topicId = "zh_numbers", language = LANG_ZH,
            word = "昨天", phonetic = "zuótiān", hanViet = "Tạc thiên",
            meaningVi = "Hôm qua",
            exampleTarget = "昨天我去超市买了水果。",
            examplePhonetic = "Zuótiān wǒ qù chāoshì mǎi le shuǐguǒ.",
            exampleVi = "Hôm qua tôi đi siêu thị mua trái cây."
        ),
        VocabEntity(
            id = "zh_n_04", topicId = "zh_numbers", language = LANG_ZH,
            word = "现在", phonetic = "xiànzài", hanViet = "Hiện tại",
            meaningVi = "Bây giờ",
            exampleTarget = "请问现在几点了？",
            examplePhonetic = "Qǐngwèn xiànzài jǐ diǎn le?",
            exampleVi = "Xin hỏi bây giờ là mấy giờ rồi?"
        ),
        VocabEntity(
            id = "zh_n_05", topicId = "zh_numbers", language = LANG_ZH,
            word = "星期", phonetic = "xīngqī", hanViet = "Tinh kỳ",
            meaningVi = "Tuần lễ / Thứ",
            exampleTarget = "今天是星期五。",
            examplePhonetic = "Jīntiān shì xīngqīwǔ.",
            exampleVi = "Hôm nay là thứ Sáu."
        ),
        VocabEntity(
            id = "zh_n_06", topicId = "zh_numbers", language = LANG_ZH,
            word = "时间", phonetic = "shíjiān", hanViet = "Thời gian",
            meaningVi = "Thời gian",
            exampleTarget = "你周末有时间吗？",
            examplePhonetic = "Nǐ zhōumò yǒu shíjiān ma?",
            exampleVi = "Cuối tuần bạn có thời gian rảnh không?"
        ),
        VocabEntity(
            id = "zh_n_07", topicId = "zh_numbers", language = LANG_ZH,
            word = "分钟", phonetic = "fēnzhōng", hanViet = "Phân chung",
            meaningVi = "Phút",
            exampleTarget = "请等我十分钟。",
            examplePhonetic = "Qǐng děng wǒ shí fēnzhōng.",
            exampleVi = "Làm ơn đợi tôi mười phút nhé."
        ),
        VocabEntity(
            id = "zh_n_08", topicId = "zh_numbers", language = LANG_ZH,
            word = "多少", phonetic = "duōshao", hanViet = "Đa thiểu",
            meaningVi = "Bao nhiêu",
            exampleTarget = "这个苹果多少钱？",
            examplePhonetic = "Zhège píngguǒ duōshao qián?",
            exampleVi = "Quả táo này bao nhiêu tiền?"
        ),

        // ==================== ZH: TRAVEL ====================
        VocabEntity(
            id = "zh_t_01", topicId = "zh_travel", language = LANG_ZH,
            word = "机场", phonetic = "jīchǎng", hanViet = "Cơ trường",
            meaningVi = "Sân bay",
            exampleTarget = "去机场坐出租车要半小时。",
            examplePhonetic = "Qù jīchǎng zuò chūzūchē yào bàn xiǎoshí.",
            exampleVi = "Đi taxi ra sân bay mất nửa tiếng."
        ),
        VocabEntity(
            id = "zh_t_02", topicId = "zh_travel", language = LANG_ZH,
            word = "酒店", phonetic = "jiǔdiàn", hanViet = "Tửu điếm",
            meaningVi = "Khách sạn",
            exampleTarget = "这家酒店离地铁站很近。",
            examplePhonetic = "Zhè jiā jiǔdiàn lí dìtiězhàn hěn jìn.",
            exampleVi = "Khách sạn này rất gần ga tàu điện ngầm."
        ),
        VocabEntity(
            id = "zh_t_03", topicId = "zh_travel", language = LANG_ZH,
            word = "护照", phonetic = "hùzhào", hanViet = "Hộ chiếu",
            meaningVi = "Hộ chiếu",
            exampleTarget = "请出示您的护照。",
            examplePhonetic = "Qǐng chūshì nín de hùzhào.",
            exampleVi = "Vui lòng xuất trình hộ chiếu của quý khách."
        ),
        VocabEntity(
            id = "zh_t_04", topicId = "zh_travel", language = LANG_ZH,
            word = "地铁", phonetic = "dìtiě", hanViet = "Địa thiết",
            meaningVi = "Tàu điện ngầm",
            exampleTarget = "坐地铁既快又便宜。",
            examplePhonetic = "Zuò dìtiě jì kuài yòu piányi.",
            exampleVi = "Đi tàu điện ngầm vừa nhanh vừa rẻ."
        ),
        VocabEntity(
            id = "zh_t_05", topicId = "zh_travel", language = LANG_ZH,
            word = "旅游", phonetic = "lǚyóu", hanViet = "Lữ du",
            meaningVi = "Du lịch",
            exampleTarget = "我打算明年去中国旅游。",
            examplePhonetic = "Wǒ dǎsuàn míngnián qù Zhōngguó lǚyóu.",
            exampleVi = "Tôi dự định năm sau đi du lịch Trung Quốc."
        ),
        VocabEntity(
            id = "zh_t_06", topicId = "zh_travel", language = LANG_ZH,
            word = "地图", phonetic = "dìtú", hanViet = "Địa đồ",
            meaningVi = "Bản đồ",
            exampleTarget = "我们可以用手机看地图。",
            examplePhonetic = "Wǒmen kěyǐ yòng shǒujī kàn dìtú.",
            exampleVi = "Chúng ta có thể dùng điện thoại xem bản đồ."
        ),
        VocabEntity(
            id = "zh_t_07", topicId = "zh_travel", language = LANG_ZH,
            word = "火车站", phonetic = "huǒchēzhàn", hanViet = "Hỏa xa trạm",
            meaningVi = "Ga tàu hỏa",
            exampleTarget = "请问去火车站怎么走？",
            examplePhonetic = "Qǐngwèn qù huǒchēzhàn zěnme zǒu?",
            exampleVi = "Xin hỏi đi đến ga tàu hỏa đi như thế nào?"
        ),
        VocabEntity(
            id = "zh_t_08", topicId = "zh_travel", language = LANG_ZH,
            word = "行李", phonetic = "xíngli", hanViet = "Hành lý",
            meaningVi = "Hành lý",
            exampleTarget = "我的行李箱很重。",
            examplePhonetic = "Wǒ de xínglixiāng hěn zhòng.",
            exampleVi = "Vali hành lý của tôi rất nặng."
        ),

        // ==================== ZH: FAMILY ====================
        VocabEntity(
            id = "zh_fm_01", topicId = "zh_family", language = LANG_ZH,
            word = "爸爸", phonetic = "bàba", hanViet = "Ba ba",
            meaningVi = "Bố / Cha",
            exampleTarget = "我爸爸是一名医生。",
            examplePhonetic = "Wǒ bàba shì yì míng yīshēng.",
            exampleVi = "Bố tôi là một bác sĩ."
        ),
        VocabEntity(
            id = "zh_fm_02", topicId = "zh_family", language = LANG_ZH,
            word = "妈妈", phonetic = "māma", hanViet = "Ma ma",
            meaningVi = "Mẹ / Má",
            exampleTarget = "妈妈做的菜最好吃。",
            examplePhonetic = "Māma zuò de cài zuì hǎochī.",
            exampleVi = "Món ăn mẹ nấu là ngon nhất."
        ),
        VocabEntity(
            id = "zh_fm_03", topicId = "zh_family", language = LANG_ZH,
            word = "朋友", phonetic = "péngyou", hanViet = "Bằng hữu",
            meaningVi = "Bạn bè",
            exampleTarget = "他是我的好朋友。",
            examplePhonetic = "Tā shì wǒ de hǎo péngyou.",
            exampleVi = "Anh ấy là bạn tốt của tôi."
        ),
        VocabEntity(
            id = "zh_fm_04", topicId = "zh_family", language = LANG_ZH,
            word = "哥哥", phonetic = "gēge", hanViet = "Ca ca",
            meaningVi = "Anh trai",
            exampleTarget = "我哥哥在胡志明市工作。",
            examplePhonetic = "Wǒ gēge zài Húzhìmíngshì gōngzuò.",
            exampleVi = "Anh trai tôi làm việc ở TP. Hồ Chí Minh."
        ),
        VocabEntity(
            id = "zh_fm_05", topicId = "zh_family", language = LANG_ZH,
            word = "姐姐", phonetic = "jiějie", hanViet = "Tỷ tỷ",
            meaningVi = "Chị gái",
            exampleTarget = "我姐姐会说英语和汉语。",
            examplePhonetic = "Wǒ jiějie huì shuō Yīngyǔ hé Hànyǔ.",
            exampleVi = "Chị gái tôi biết nói tiếng Anh và tiếng Trung."
        ),
        VocabEntity(
            id = "zh_fm_06", topicId = "zh_family", language = LANG_ZH,
            word = "家庭", phonetic = "jiātíng", hanViet = "Gia đình",
            meaningVi = "Gia đình",
            exampleTarget = "我有一个幸福的家庭。",
            examplePhonetic = "Wǒ yǒu yígè xìngfú de jiātíng.",
            exampleVi = "Tôi có một gia đình hạnh phúc."
        ),
        VocabEntity(
            id = "zh_fm_07", topicId = "zh_family", language = LANG_ZH,
            word = "老师", phonetic = "lǎoshī", hanViet = "Lão sư",
            meaningVi = "Giáo viên / Thầy cô",
            exampleTarget = "王老师教我们汉语。",
            examplePhonetic = "Wáng lǎoshī jiāo wǒmen Hànyǔ.",
            exampleVi = "Thầy Vương dạy chúng tôi tiếng Trung."
        ),
        VocabEntity(
            id = "zh_fm_08", topicId = "zh_family", language = LANG_ZH,
            word = "同学", phonetic = "tóngxué", hanViet = "Đồng học",
            meaningVi = "Bạn cùng lớp",
            exampleTarget = "我们是大学同学。",
            examplePhonetic = "Wǒmen shì dàxué tóngxué.",
            exampleVi = "Chúng tôi là bạn học đại học."
        ),

        // ==================== ZH: WORK & STUDY ====================
        VocabEntity(
            id = "zh_w_01", topicId = "zh_work", language = LANG_ZH,
            word = "学习", phonetic = "xuéxí", hanViet = "Học tập",
            meaningVi = "Học tập",
            exampleTarget = "我每天学习三十分钟汉语。",
            examplePhonetic = "Wǒ měitiān xuéxí sānshí fēnzhōng Hànyǔ.",
            exampleVi = "Mỗi ngày tôi học tiếng Trung 30 phút."
        ),
        VocabEntity(
            id = "zh_w_02", topicId = "zh_work", language = LANG_ZH,
            word = "工作", phonetic = "gōngzuò", hanViet = "Công tác",
            meaningVi = "Công việc / Làm việc",
            exampleTarget = "你的工作忙吗？",
            examplePhonetic = "Nǐ de gōngzuò máng ma?",
            exampleVi = "Công việc của bạn có bận không?"
        ),
        VocabEntity(
            id = "zh_w_03", topicId = "zh_work", language = LANG_ZH,
            word = "公司", phonetic = "gōngsī", hanViet = "Công ty",
            meaningVi = "Công ty",
            exampleTarget = "我在一家科技公司上班。",
            examplePhonetic = "Wǒ zài yì jiā kējì gōngsī shàngbān.",
            exampleVi = "Tôi làm việc tại một công ty công nghệ."
        ),
        VocabEntity(
            id = "zh_w_04", topicId = "zh_work", language = LANG_ZH,
            word = "电脑", phonetic = "diànnǎo", hanViet = "Điện não",
            meaningVi = "Máy tính",
            exampleTarget = "我用电脑写报告。",
            examplePhonetic = "Wǒ yòng diànnǎo xiě bàogào.",
            exampleVi = "Tôi dùng máy tính để viết báo cáo."
        ),
        VocabEntity(
            id = "zh_w_05", topicId = "zh_work", language = LANG_ZH,
            word = "开会", phonetic = "kāihuì", hanViet = "Khai hội",
            meaningVi = "Họp / Mở cuộc họp",
            exampleTarget = "下午两点我们要开会。",
            examplePhonetic = "Xiàwǔ liǎng diǎn wǒmen yào kāihuì.",
            exampleVi = "2 giờ chiều nay chúng tôi phải họp."
        ),
        VocabEntity(
            id = "zh_w_06", topicId = "zh_work", language = LANG_ZH,
            word = "问题", phonetic = "wèntí", hanViet = "Vấn đề",
            meaningVi = "Câu hỏi / Vấn đề",
            exampleTarget = "如果你有问题，可以问我。",
            examplePhonetic = "Rúguǒ nǐ yǒu wèntí, kěyǐ wèn wǒ.",
            exampleVi = "Nếu bạn có câu hỏi, có thể hỏi tôi."
        ),
        VocabEntity(
            id = "zh_w_07", topicId = "zh_work", language = LANG_ZH,
            word = "准备", phonetic = "zhǔnbèi", hanViet = "Chuẩn bị",
            meaningVi = "Chuẩn bị",
            exampleTarget = "我正在准备HSK考试。",
            examplePhonetic = "Wǒ zhèngzài zhǔnbèi HSK kǎoshì.",
            exampleVi = "Tôi đang chuẩn bị cho kỳ thi HSK."
        ),
        VocabEntity(
            id = "zh_w_08", topicId = "zh_work", language = LANG_ZH,
            word = "成功", phonetic = "chénggōng", hanViet = "Thành công",
            meaningVi = "Thành công",
            exampleTarget = "祝你工作顺利，早日成功！",
            examplePhonetic = "Zhù nǐ gōngzuò shùnlì, zǎorì chénggōng!",
            exampleVi = "Chúc bạn công việc thuận lợi, sớm ngày thành công!"
        )
    ) + LearningSeedExtraData.extraVocabularies()

    fun phrases(): List<PhraseEntity> = listOf(
        // ==================== EN PHRASES ====================
        PhraseEntity(
            id = "en_p_01", language = LANG_EN, category = "Chào hỏi",
            textTarget = "How have you been lately?",
            phonetic = "/haʊ hæv juː biːn ˈleɪt.li/",
            meaningVi = "Dạo này bạn thế nào rồi?",
            contextNote = "Dùng thân mật khi gặp lại bạn bè hoặc đồng nghiệp."
        ),
        PhraseEntity(
            id = "en_p_02", language = LANG_EN, category = "Chào hỏi",
            textTarget = "I'm from Vietnam. Nice to meet you!",
            phonetic = "/aɪm frʌm ˌvjetˈnæm. naɪs tuː miːt juː/",
            meaningVi = "Tôi đến từ Việt Nam. Rất vui được gặp bạn!",
            contextNote = "Câu giới thiệu tự nhiên khi làm quen người nước ngoài."
        ),
        PhraseEntity(
            id = "en_p_03", language = LANG_EN, category = "Chào hỏi",
            textTarget = "Could you speak a bit slower, please?",
            phonetic = "/kʊd juː spiːk ə bɪt ˈsloʊ.ər pliːz/",
            meaningVi = "Bạn có thể nói chậm lại một chút được không?",
            contextNote = "Rất hữu ích khi đối phương nói tiếng Anh quá nhanh."
        ),
        PhraseEntity(
            id = "en_p_04", language = LANG_EN, category = "Nhà hàng",
            textTarget = "A table for two, please.",
            phonetic = "/ə ˈteɪ.bəl fɔːr tuː pliːz/",
            meaningVi = "Cho tôi một bàn cho hai người nhé.",
            contextNote = "Dùng khi vừa bước vào nhà hàng."
        ),
        PhraseEntity(
            id = "en_p_05", language = LANG_EN, category = "Nhà hàng",
            textTarget = "What do you recommend here?",
            phonetic = "/wʌt duː juː ˌrek.əˈmend hɪr/",
            meaningVi = "Ở đây bạn gợi ý món nào ngon?",
            contextNote = "Hỏi nhân viên phục vụ món đặc sản của quán."
        ),
        PhraseEntity(
            id = "en_p_06", language = LANG_EN, category = "Nhà hàng",
            textTarget = "Could I get this to go?",
            phonetic = "/kʊd aɪ ɡet ðɪs tuː ɡoʊ/",
            meaningVi = "Cho tôi gói món này mang về được không?",
            contextNote = "Tiếng Anh Mỹ dùng 'to go', tiếng Anh Anh hay dùng 'takeaway'."
        ),
        PhraseEntity(
            id = "en_p_07", language = LANG_EN, category = "Du lịch",
            textTarget = "How do I get to the city center?",
            phonetic = "/haʊ duː aɪ ɡet tuː ðə ˈsɪt.i ˈsen.tər/",
            meaningVi = "Làm sao để tôi đi tới trung tâm thành phố?",
            contextNote = "Dùng khi hỏi đường hoặc phương tiện công cộng."
        ),
        PhraseEntity(
            id = "en_p_08", language = LANG_EN, category = "Du lịch",
            textTarget = "Is Wi-Fi available in the room?",
            phonetic = "/ɪz ˈwaɪ.faɪ əˈveɪ.lə.bəl ɪn ðə ruːm/",
            meaningVi = "Trong phòng có Wi-Fi không?",
            contextNote = "Hỏi lễ tân khi làm thủ tục nhận phòng khách sạn."
        ),
        PhraseEntity(
            id = "en_p_09", language = LANG_EN, category = "Du lịch",
            textTarget = "Could you take a photo for us?",
            phonetic = "/kʊd juː teɪk ə ˈfoʊ.toʊ fɔːr ʌs/",
            meaningVi = "Bạn có thể chụp giúp chúng tôi một tấm ảnh không?",
            contextNote = "Lịch sự nhờ người qua đường chụp ảnh kỷ niệm."
        ),
        PhraseEntity(
            id = "en_p_10", language = LANG_EN, category = "Công việc",
            textTarget = "Let's touch base tomorrow morning.",
            phonetic = "/lets tʌtʃ beɪs təˈmɔːr.oʊ ˈmɔːr.nɪŋ/",
            meaningVi = "Sáng mai chúng ta trao đổi nhanh lại nhé.",
            contextNote = "'Touch base' là cụm rất phổ biến trong môi trường công sở."
        ),
        PhraseEntity(
            id = "en_p_11", language = LANG_EN, category = "Công việc",
            textTarget = "I'll get back to you as soon as possible.",
            phonetic = "/aɪl ɡet bæk tuː juː æz suːn æz ˈpɑː.sə.bəl/",
            meaningVi = "Tôi sẽ phản hồi lại bạn sớm nhất có thể.",
            contextNote = "Dùng khi cần thời gian kiểm tra thông tin trước khi trả lời."
        ),
        PhraseEntity(
            id = "en_p_12", language = LANG_EN, category = "Mua sắm",
            textTarget = "How much does this cost?",
            phonetic = "/haʊ mʌtʃ dʌz ðɪs kɔːst/",
            meaningVi = "Cái này giá bao nhiêu tiền?",
            contextNote = "Câu hỏi giá cơ bản nhất khi đi mua sắm."
        ),
        PhraseEntity(
            id = "en_p_13", language = LANG_EN, category = "Mua sắm",
            textTarget = "I'm just looking around, thanks.",
            phonetic = "/aɪm dʒʌst ˈlʊk.ɪŋ əˈraʊnd θæŋks/",
            meaningVi = "Tôi chỉ đang xem qua thôi, cảm ơn nhé.",
            contextNote = "Lịch sự từ chối khi nhân viên bán hàng hỏi có cần giúp không."
        ),
        PhraseEntity(
            id = "en_p_14", language = LANG_EN, category = "Khẩn cấp",
            textTarget = "I need help. Could you call a doctor?",
            phonetic = "/aɪ niːd help. kʊd juː kɔːl ə ˈdɑːk.tər/",
            meaningVi = "Tôi cần giúp đỡ. Bạn có thể gọi bác sĩ giúp không?",
            contextNote = "Dùng trong tình huống y tế khẩn cấp khi đi nước ngoài."
        ),

        // ==================== ZH PHRASES ====================
        PhraseEntity(
            id = "zh_p_01", language = LANG_ZH, category = "Chào hỏi",
            textTarget = "你最近怎么样？",
            phonetic = "Nǐ zuìjìn zěnmeyàng?",
            hanViet = "Nhĩ tối cận chẩm ma dạng?",
            meaningVi = "Dạo này bạn thế nào rồi?",
            contextNote = "Câu hỏi thăm phổ biến nhất khi gặp bạn bè."
        ),
        PhraseEntity(
            id = "zh_p_02", language = LANG_ZH, category = "Chào hỏi",
            textTarget = "我是越南人，很高兴认识你！",
            phonetic = "Wǒ shì Yuènán rén, hěn gāoxìng rènshi nǐ!",
            hanViet = "Ngã thị Việt Nam nhân, ngận cao hứng nhận thức nhĩ!",
            meaningVi = "Tôi là người Việt Nam, rất vui được làm quen với bạn!",
            contextNote = "Dùng khi giới thiệu bản thân với người Trung Quốc."
        ),
        PhraseEntity(
            id = "zh_p_03", language = LANG_ZH, category = "Chào hỏi",
            textTarget = "请说慢一点，我听不太懂。",
            phonetic = "Qǐng shuō màn yìdiǎn, wǒ tīng bú tài dǒng.",
            hanViet = "Thỉnh thuyết mạn nhất điểm, ngã thính bất thái đổng.",
            meaningVi = "Làm ơn nói chậm một chút, tôi nghe không hiểu lắm.",
            contextNote = "Cực kỳ hữu ích cho người mới học giao tiếp tiếng Trung."
        ),
        PhraseEntity(
            id = "zh_p_04", language = LANG_ZH, category = "Nhà hàng",
            textTarget = "我们两位，有空位吗？",
            phonetic = "Wǒmen liǎng wèi, yǒu kòngwèi ma?",
            hanViet = "Ngã môn lưỡng vị, hữu không vị ma?",
            meaningVi = "Chúng tôi đi hai người, còn bàn trống không?",
            contextNote = "Dùng khi bước vào nhà hàng đông khách."
        ),
        PhraseEntity(
            id = "zh_p_05", language = LANG_ZH, category = "Nhà hàng",
            textTarget = "不要太辣，谢谢。",
            phonetic = "Bú yào tài là, xièxie.",
            hanViet = "Bất yếu thái lạt, tạ tạ.",
            meaningVi = "Đừng cay quá nhé, cảm ơn.",
            contextNote = "Rất cần thiết khi ăn ẩm thực Tứ Xuyên hoặc lẩu Trung Quốc."
        ),
        PhraseEntity(
            id = "zh_p_06", language = LANG_ZH, category = "Nhà hàng",
            textTarget = "服务员，请帮我打包。",
            phonetic = "Fúwùyuán, qǐng bāng wǒ dǎbāo.",
            hanViet = "Phục vụ viên, thỉnh bang ngã đả bao.",
            meaningVi = "Phục vụ ơi, làm ơn gói mang về giúp tôi.",
            contextNote = "'打包 (dǎbāo)' nghĩa là gói đồ ăn mang về."
        ),
        PhraseEntity(
            id = "zh_p_07", language = LANG_ZH, category = "Du lịch",
            textTarget = "请问，最近的地铁站在哪儿？",
            phonetic = "Qǐngwèn, zuìjìn de dìtiězhàn zài nǎr?",
            hanViet = "Thỉnh vấn, tối cận đích địa thiết trạm tại na nhi?",
            meaningVi = "Xin hỏi, ga tàu điện ngầm gần nhất ở đâu?",
            contextNote = "Dùng khi hỏi đường di chuyển trong thành phố."
        ),
        PhraseEntity(
            id = "zh_p_08", language = LANG_ZH, category = "Du lịch",
            textTarget = "我要办理入住。",
            phonetic = "Wǒ yào bànlǐ rùzhù.",
            hanViet = "Ngã yếu biện lý nhập trú.",
            meaningVi = "Tôi muốn làm thủ tục nhận phòng (check-in).",
            contextNote = "Dùng tại quầy lễ tân khách sạn."
        ),
        PhraseEntity(
            id = "zh_p_09", language = LANG_ZH, category = "Du lịch",
            textTarget = "可以帮我们拍张照片吗？",
            phonetic = "Kěyǐ bāng wǒmen pāi zhāng zhàopiàn ma?",
            hanViet = "Khả dĩ bang ngã môn phách trương chiếu phiến ma?",
            meaningVi = "Có thể chụp giúp chúng tôi một tấm ảnh không?",
            contextNote = "Lịch sự nhờ người khác chụp ảnh khi đi du lịch."
        ),
        PhraseEntity(
            id = "zh_p_10", language = LANG_ZH, category = "Công việc",
            textTarget = "辛苦了！谢谢你的配合。",
            phonetic = "Xīnkǔ le! Xièxie nǐ de pèihé.",
            hanViet = "Tân khổ liễu! Tạ tạ nhĩ đích phối hợp.",
            meaningVi = "Vất vả rồi! Cảm ơn sự phối hợp của bạn.",
            contextNote = "'辛苦了' là câu nói cửa miệng rất lịch sự trong công sở Trung Quốc."
        ),
        PhraseEntity(
            id = "zh_p_11", language = LANG_ZH, category = "Công việc",
            textTarget = "没问题，我马上处理。",
            phonetic = "Méi wèntí, wǒ mǎshàng chǔlǐ.",
            hanViet = "Một vấn đề, ngã mã thượng xử lý.",
            meaningVi = "Không vấn đề gì, tôi xử lý ngay đây.",
            contextNote = "Thể hiện sự chuyên nghiệp và nhanh nhẹn khi nhận việc."
        ),
        PhraseEntity(
            id = "zh_p_12", language = LANG_ZH, category = "Mua sắm",
            textTarget = "这个可以便宜一点吗？",
            phonetic = "Zhège kěyǐ piányi yìdiǎn ma?",
            hanViet = "Giá cá khả dĩ tiện nghi nhất điểm ma?",
            meaningVi = "Cái này có thể bớt một chút không?",
            contextNote = "Dùng khi mặc cả ở chợ hoặc cửa hàng nhỏ."
        ),
        PhraseEntity(
            id = "zh_p_13", language = LANG_ZH, category = "Mua sắm",
            textTarget = "可以用微信或者支付宝付款吗？",
            phonetic = "Kěyǐ yòng Wēixìn huòzhě Zhīfùbǎo fùkuǎn ma?",
            hanViet = "Khả dĩ dụng Vi Tín hoặc giả Chi Phó Bảo phó khoản ma?",
            meaningVi = "Có thể thanh toán bằng WeChat hoặc Alipay không?",
            contextNote = "Hai phương thức thanh toán phổ biến nhất tại Trung Quốc."
        ),
        PhraseEntity(
            id = "zh_p_14", language = LANG_ZH, category = "Khẩn cấp",
            textTarget = "我迷路了，请问你能帮我吗？",
            phonetic = "Wǒ mílù le, qǐngwèn nǐ néng bāng wǒ ma?",
            hanViet = "Ngã mê lộ liễu, thỉnh vấn nhĩ năng bang ngã ma?",
            meaningVi = "Tôi bị lạc đường rồi, xin hỏi bạn có thể giúp tôi không?",
            contextNote = "Dùng khi cần sự trợ giúp khẩn cấp trên đường."
        )
    ) + LearningSeedExtraData.extraPhrases()
}
