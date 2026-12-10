package com.screenguard.privacy.screenfilter.learning.data.seed

import com.screenguard.privacy.screenfilter.learning.data.entity.PhraseEntity
import com.screenguard.privacy.screenfilter.learning.data.entity.TopicEntity
import com.screenguard.privacy.screenfilter.learning.data.entity.VocabEntity

object LearningSeedExtraData {

    private const val EN = LearningSeedData.LANG_EN
    private const val ZH = LearningSeedData.LANG_ZH

    fun extraTopics(): List<TopicEntity> = listOf(
        // ==================== EXTRA ENGLISH TOPICS (A1, A2, B1) ====================
        TopicEntity(
            id = "en_family",
            language = EN,
            titleVi = "Gia đình & Con người",
            subtitle = "Family & People",
            emoji = "👨‍👩‍👧‍👦",
            level = "A1 • Cơ bản",
            levelCode = "A1",
            colorHex = "#58CC02",
            orderIndex = 4
        ),
        TopicEntity(
            id = "en_health",
            language = EN,
            titleVi = "Sức khỏe & Đời sống",
            subtitle = "Health & Lifestyle",
            emoji = "🩺",
            level = "A2 • Sơ trung",
            levelCode = "A2",
            colorHex = "#1CB0F6",
            orderIndex = 8
        ),
        TopicEntity(
            id = "en_opinions",
            language = EN,
            titleVi = "Thảo luận & Quan điểm",
            subtitle = "Opinions & Discussion",
            emoji = "💬",
            level = "B1 • Trung cấp",
            levelCode = "B1",
            colorHex = "#CE82FF",
            orderIndex = 9
        ),
        TopicEntity(
            id = "en_tech",
            language = EN,
            titleVi = "Công nghệ & AI",
            subtitle = "Technology & Innovation",
            emoji = "🤖",
            level = "B1 • Trung cấp",
            levelCode = "B1",
            colorHex = "#CE82FF",
            orderIndex = 10
        ),
        TopicEntity(
            id = "en_business",
            language = EN,
            titleVi = "Kinh doanh & Đàm phán",
            subtitle = "Business & Negotiation",
            emoji = "📈",
            level = "B1 • Trung cấp",
            levelCode = "B1",
            colorHex = "#CE82FF",
            orderIndex = 11
        ),

        // ==================== EXTRA CHINESE TOPICS (HSK 2, HSK 3) ====================
        TopicEntity(
            id = "zh_shopping",
            language = ZH,
            titleVi = "Mua sắm & Thanh toán",
            subtitle = "购物与支付 • HSK 2",
            emoji = "🛒",
            level = "HSK 2 • Sơ cấp",
            levelCode = "HSK2",
            colorHex = "#1CB0F6",
            orderIndex = 7
        ),
        TopicEntity(
            id = "zh_health",
            language = ZH,
            titleVi = "Sức khỏe & Thời tiết",
            subtitle = "健康与天气 • HSK 2",
            emoji = "🌤️",
            level = "HSK 2 • Sơ cấp",
            levelCode = "HSK2",
            colorHex = "#1CB0F6",
            orderIndex = 8
        ),
        TopicEntity(
            id = "zh_emotions",
            language = ZH,
            titleVi = "Cảm xúc & Quan điểm",
            subtitle = "情绪与观点 • HSK 3",
            emoji = "💡",
            level = "HSK 3 • Trung cấp",
            levelCode = "HSK3",
            colorHex = "#CE82FF",
            orderIndex = 9
        ),
        TopicEntity(
            id = "zh_culture",
            language = ZH,
            titleVi = "Văn hóa & Đời sống",
            subtitle = "文化与生活 • HSK 3",
            emoji = "🏯",
            level = "HSK 3 • Trung cấp",
            levelCode = "HSK3",
            colorHex = "#CE82FF",
            orderIndex = 10
        ),
        TopicEntity(
            id = "zh_tech",
            language = ZH,
            titleVi = "Công nghệ & Hiện đại",
            subtitle = "科技与现代 • HSK 3",
            emoji = "📱",
            level = "HSK 3 • Trung cấp",
            levelCode = "HSK3",
            colorHex = "#CE82FF",
            orderIndex = 11
        )
    )

    fun extraVocabularies(): List<VocabEntity> = listOf(
        // ==================== EN A1: FAMILY ====================
        VocabEntity(
            id = "en_fm_01", topicId = "en_family", language = EN,
            word = "Parents", phonetic = "/ˈper.ənts/",
            meaningVi = "Bố mẹ / Phụ huynh",
            exampleTarget = "I call my parents every Sunday evening.",
            exampleVi = "Tôi gọi điện cho bố mẹ mỗi tối Chủ nhật."
        ),
        VocabEntity(
            id = "en_fm_02", topicId = "en_family", language = EN,
            word = "Sibling", phonetic = "/ˈsɪb.lɪŋ/",
            meaningVi = "Anh chị em ruột",
            exampleTarget = "Do you have any siblings?",
            exampleVi = "Bạn có anh chị em ruột nào không?"
        ),
        VocabEntity(
            id = "en_fm_03", topicId = "en_family", language = EN,
            word = "Neighbor", phonetic = "/ˈneɪ.bər/",
            meaningVi = "Hàng xóm",
            exampleTarget = "Our new neighbors are very polite.",
            exampleVi = "Hàng xóm mới của chúng tôi rất lịch sự."
        ),
        VocabEntity(
            id = "en_fm_04", topicId = "en_family", language = EN,
            word = "Relative", phonetic = "/ˈrel.ə.tɪv/",
            meaningVi = "Họ hàng / Người thân",
            exampleTarget = "We visit our relatives during Tet holiday.",
            exampleVi = "Chúng tôi đi thăm họ hàng vào dịp lễ Tết."
        ),
        VocabEntity(
            id = "en_fm_05", topicId = "en_family", language = EN,
            word = "Generous", phonetic = "/ˈdʒen.ər.əs/",
            meaningVi = "Hào phóng / Rộng lượng",
            exampleTarget = "My uncle is always generous with his time.",
            exampleVi = "Chú tôi luôn rộng lượng dành thời gian giúp người khác."
        ),
        VocabEntity(
            id = "en_fm_06", topicId = "en_family", language = EN,
            word = "Patient", phonetic = "/ˈpeɪ.ʃənt/",
            meaningVi = "Kiên nhẫn",
            exampleTarget = "A good teacher needs to be patient.",
            exampleVi = "Một giáo viên giỏi cần phải kiên nhẫn."
        ),
        VocabEntity(
            id = "en_fm_07", topicId = "en_family", language = EN,
            word = "Supportive", phonetic = "/səˈpɔːr.tɪv/",
            meaningVi = "Luôn ủng hộ / Giúp đỡ",
            exampleTarget = "My family is very supportive of my career.",
            exampleVi = "Gia đình tôi rất ủng hộ sự nghiệp của tôi."
        ),
        VocabEntity(
            id = "en_fm_08", topicId = "en_family", language = EN,
            word = "Childhood", phonetic = "/ˈtʃaɪld.hʊd/",
            meaningVi = "Thời thơ ấu",
            exampleTarget = "I have many happy childhood memories.",
            exampleVi = "Tôi có rất nhiều kỷ niệm thời thơ ấu vui vẻ."
        ),

        // ==================== EN A2: HEALTH ====================
        VocabEntity(
            id = "en_h_01", topicId = "en_health", language = EN,
            word = "Symptom", phonetic = "/ˈsɪmp.təm/",
            meaningVi = "Triệu chứng",
            exampleTarget = "A fever is a common symptom of the flu.",
            exampleVi = "Sốt là một triệu chứng phổ biến của bệnh cúm."
        ),
        VocabEntity(
            id = "en_h_02", topicId = "en_health", language = EN,
            word = "Prescription", phonetic = "/prɪˈskrɪp.ʃən/",
            meaningVi = "Đơn thuốc",
            exampleTarget = "The doctor gave me a prescription for antibiotics.",
            exampleVi = "Bác sĩ đã kê cho tôi một đơn thuốc kháng sinh."
        ),
        VocabEntity(
            id = "en_h_03", topicId = "en_health", language = EN,
            word = "Nutrition", phonetic = "/nuːˈtrɪʃ.ən/",
            meaningVi = "Dinh dưỡng",
            exampleTarget = "Good nutrition is essential for energy.",
            exampleVi = "Dinh dưỡng tốt rất cần thiết để có năng lượng."
        ),
        VocabEntity(
            id = "en_h_04", topicId = "en_health", language = EN,
            word = "Appointment", phonetic = "/əˈpɔɪnt.mənt/",
            meaningVi = "Cuộc hẹn (khám bệnh/gặp mặt)",
            exampleTarget = "I booked a dental appointment for Friday.",
            exampleVi = "Tôi đã đặt lịch hẹn nha khoa vào thứ Sáu."
        ),
        VocabEntity(
            id = "en_h_05", topicId = "en_health", language = EN,
            word = "Recover", phonetic = "/rɪˈkʌv.ər/",
            meaningVi = "Hồi phục / Khỏi bệnh",
            exampleTarget = "She recovered quickly after taking some rest.",
            exampleVi = "Cô ấy đã hồi phục nhanh chóng sau khi nghỉ ngơi."
        ),
        VocabEntity(
            id = "en_h_06", topicId = "en_health", language = EN,
            word = "Allergy", phonetic = "/ˈæl.ər.dʒi/",
            meaningVi = "Dị ứng",
            exampleTarget = "He has a serious peanut allergy.",
            exampleVi = "Anh ấy bị dị ứng đậu phộng nghiêm trọng."
        ),
        VocabEntity(
            id = "en_h_07", topicId = "en_health", language = EN,
            word = "Balanced", phonetic = "/ˈbæl.ənst/",
            meaningVi = "Cân bằng",
            exampleTarget = "Try to eat a balanced diet every day.",
            exampleVi = "Hãy cố gắng ăn một chế độ ăn cân bằng mỗi ngày."
        ),
        VocabEntity(
            id = "en_h_08", topicId = "en_health", language = EN,
            word = "Pharmacy", phonetic = "/ˈfɑːr.mə.si/",
            meaningVi = "Hiệu thuốc / Nhà thuốc",
            exampleTarget = "Is there a 24-hour pharmacy nearby?",
            exampleVi = "Gần đây có hiệu thuốc mở cửa 24 giờ không?"
        ),

        // ==================== EN B1: OPINIONS ====================
        VocabEntity(
            id = "en_op_01", topicId = "en_opinions", language = EN,
            word = "Perspective", phonetic = "/pərˈspek.tɪv/",
            meaningVi = "Góc nhìn / Quan điểm",
            exampleTarget = "Traveling abroad gives you a new perspective on life.",
            exampleVi = "Đi du lịch nước ngoài mang lại cho bạn góc nhìn mới về cuộc sống."
        ),
        VocabEntity(
            id = "en_op_02", topicId = "en_opinions", language = EN,
            word = "Convince", phonetic = "/kənˈvɪns/",
            meaningVi = "Thuyết phục",
            exampleTarget = "Her presentation convinced the entire team.",
            exampleVi = "Bài thuyết trình của cô ấy đã thuyết phục cả nhóm."
        ),
        VocabEntity(
            id = "en_op_03", topicId = "en_opinions", language = EN,
            word = "Advantage", phonetic = "/ədˈvæn.tɪdʒ/",
            meaningVi = "Lợi thế / Ưu điểm",
            exampleTarget = "Speaking both English and Chinese is a huge advantage.",
            exampleVi = "Nói được cả tiếng Anh và tiếng Trung là một lợi thế lớn."
        ),
        VocabEntity(
            id = "en_op_04", topicId = "en_opinions", language = EN,
            word = "Compromise", phonetic = "/ˈkɑːm.prə.maɪz/",
            meaningVi = "Thỏa hiệp / Dung hòa",
            exampleTarget = "We reached a fair compromise after the discussion.",
            exampleVi = "Chúng tôi đã đạt được thỏa hiệp công bằng sau cuộc thảo luận."
        ),
        VocabEntity(
            id = "en_op_05", topicId = "en_opinions", language = EN,
            word = "Consider", phonetic = "/kənˈsɪd.ər/",
            meaningVi = "Cân nhắc / Xem xét",
            exampleTarget = "You should consider all options before deciding.",
            exampleVi = "Bạn nên cân nhắc tất cả các lựa chọn trước khi quyết định."
        ),
        VocabEntity(
            id = "en_op_06", topicId = "en_opinions", language = EN,
            word = "Essential", phonetic = "/ɪˈsen.ʃəl/",
            meaningVi = "Thiết yếu / Cực kỳ quan trọng",
            exampleTarget = "Consistent practice is essential for fluency.",
            exampleVi = "Luyện tập đều đặn là yếu tố thiết yếu để nói trôi chảy."
        ),
        VocabEntity(
            id = "en_op_07", topicId = "en_opinions", language = EN,
            word = "Debate", phonetic = "/dɪˈbeɪt/",
            meaningVi = "Tranh luận",
            exampleTarget = "There is an ongoing debate about remote work.",
            exampleVi = "Đang có một cuộc tranh luận sôi nổi về việc làm việc từ xa."
        ),
        VocabEntity(
            id = "en_op_08", topicId = "en_opinions", language = EN,
            word = "Clarify", phonetic = "/ˈkler.ə.faɪ/",
            meaningVi = "Làm rõ",
            exampleTarget = "Could you clarify your last point, please?",
            exampleVi = "Bạn có thể làm rõ ý cuối cùng của bạn được không?"
        ),

        // ==================== EN B1: TECH & AI ====================
        VocabEntity(
            id = "en_tc_01", topicId = "en_tech", language = EN,
            word = "Algorithm", phonetic = "/ˈæl.ɡə.rɪ.ðəm/",
            meaningVi = "Thuật toán",
            exampleTarget = "The app uses a smart algorithm to schedule reviews.",
            exampleVi = "Ứng dụng sử dụng thuật toán thông minh để lên lịch ôn tập."
        ),
        VocabEntity(
            id = "en_tc_02", topicId = "en_tech", language = EN,
            word = "Automation", phonetic = "/ˌɔː.təˈmeɪ.ʃən/",
            meaningVi = "Tự động hóa",
            exampleTarget = "Automation helps companies save time and reduce errors.",
            exampleVi = "Tự động hóa giúp công ty tiết kiệm thời gian và giảm sai sót."
        ),
        VocabEntity(
            id = "en_tc_03", topicId = "en_tech", language = EN,
            word = "Cybersecurity", phonetic = "/ˌsaɪ.bər.sɪˈkjʊr.ə.ti/",
            meaningVi = "An ninh mạng",
            exampleTarget = "Cybersecurity is a top priority for online banking.",
            exampleVi = "An ninh mạng là ưu tiên hàng đầu của ngân hàng trực tuyến."
        ),
        VocabEntity(
            id = "en_tc_04", topicId = "en_tech", language = EN,
            word = "Innovation", phonetic = "/ˌɪn.əˈveɪ.ʃən/",
            meaningVi = "Đổi mới sáng tạo",
            exampleTarget = "AI is driving rapid innovation in education.",
            exampleVi = "AI đang thúc đẩy sự đổi mới nhanh chóng trong giáo dục."
        ),
        VocabEntity(
            id = "en_tc_05", topicId = "en_tech", language = EN,
            word = "Interface", phonetic = "/ˈɪn.tər.feɪs/",
            meaningVi = "Giao diện",
            exampleTarget = "The new user interface is clean and intuitive.",
            exampleVi = "Giao diện người dùng mới rất gọn gàng và trực quan."
        ),
        VocabEntity(
            id = "en_tc_06", topicId = "en_tech", language = EN,
            word = "Reliable", phonetic = "/rɪˈlaɪ.ə.bəl/",
            meaningVi = "Đáng tin cậy / Ổn định",
            exampleTarget = "We need a reliable internet connection for the call.",
            exampleVi = "Chúng ta cần kết nối mạng ổn định cho cuộc gọi."
        ),
        VocabEntity(
            id = "en_tc_07", topicId = "en_tech", language = EN,
            word = "Optimize", phonetic = "/ˈɑːp.tə.maɪz/",
            meaningVi = "Tối ưu hóa",
            exampleTarget = "Engineers are working to optimize battery life.",
            exampleVi = "Các kỹ sư đang làm việc để tối ưu hóa thời lượng pin."
        ),
        VocabEntity(
            id = "en_tc_08", topicId = "en_tech", language = EN,
            word = "Feature", phonetic = "/ˈfiː.tʃər/",
            meaningVi = "Tính năng",
            exampleTarget = "Camera translation is my favorite feature in this app.",
            exampleVi = "Dịch qua camera là tính năng yêu thích nhất của tôi trong app này."
        ),

        // ==================== EN B1: BUSINESS ====================
        VocabEntity(
            id = "en_bz_01", topicId = "en_business", language = EN,
            word = "Negotiate", phonetic = "/nəˈɡoʊ.ʃi.eɪt/",
            meaningVi = "Đàm phán / Thương lượng",
            exampleTarget = "We will negotiate the contract terms next Monday.",
            exampleVi = "Chúng tôi sẽ đàm phán các điều khoản hợp đồng vào thứ Hai tới."
        ),
        VocabEntity(
            id = "en_bz_02", topicId = "en_business", language = EN,
            word = "Strategy", phonetic = "/ˈstræt.ə.dʒi/",
            meaningVi = "Chiến lược",
            exampleTarget = "Our marketing strategy focuses on young professionals.",
            exampleVi = "Chiến lược tiếp thị của chúng tôi tập trung vào người đi làm trẻ."
        ),
        VocabEntity(
            id = "en_bz_03", topicId = "en_business", language = EN,
            word = "Revenue", phonetic = "/ˈrev.ə.nuː/",
            meaningVi = "Doanh thu",
            exampleTarget = "Annual revenue grew by 25 percent this year.",
            exampleVi = "Doanh thu hằng năm tăng 25% trong năm nay."
        ),
        VocabEntity(
            id = "en_bz_04", topicId = "en_business", language = EN,
            word = "Partnership", phonetic = "/ˈpɑːrt.nər.ʃɪp/",
            meaningVi = "Quan hệ đối tác",
            exampleTarget = "Both companies signed a long-term partnership.",
            exampleVi = "Cả hai công ty đã ký kết quan hệ đối tác lâu dài."
        ),
        VocabEntity(
            id = "en_bz_05", topicId = "en_business", language = EN,
            word = "Proposal", phonetic = "/prəˈpoʊ.zəl/",
            meaningVi = "Đề xuất / Bản chào giá",
            exampleTarget = "The client approved our project proposal.",
            exampleVi = "Khách hàng đã phê duyệt bản đề xuất dự án của chúng tôi."
        ),
        VocabEntity(
            id = "en_bz_06", topicId = "en_business", language = EN,
            word = "Budget", phonetic = "/ˈbʌdʒ.ɪt/",
            meaningVi = "Ngân sách",
            exampleTarget = "We need to complete the event within budget.",
            exampleVi = "Chúng ta cần hoàn thành sự kiện trong phạm vi ngân sách."
        ),
        VocabEntity(
            id = "en_bz_07", topicId = "en_business", language = EN,
            word = "Efficient", phonetic = "/ɪˈfɪʃ.ənt/",
            meaningVi = "Hiệu quả / Năng suất",
            exampleTarget = "This workflow is much more efficient than before.",
            exampleVi = "Quy trình làm việc này hiệu quả hơn trước rất nhiều."
        ),
        VocabEntity(
            id = "en_bz_08", topicId = "en_business", language = EN,
            word = "Expand", phonetic = "/ɪkˈspænd/",
            meaningVi = "Mở rộng",
            exampleTarget = "The startup plans to expand into Southeast Asia.",
            exampleVi = "Công ty khởi nghiệp dự định mở rộng sang Đông Nam Á."
        ),

        // ==================== ZH HSK 2: SHOPPING ====================
        VocabEntity(
            id = "zh_sh_01", topicId = "zh_shopping", language = ZH,
            word = "便宜", phonetic = "piányi", hanViet = "Tiện nghi",
            meaningVi = "Rẻ",
            exampleTarget = "这件衣服既好看又便宜。",
            examplePhonetic = "Zhè jiàn yīfu jì hǎokàn yòu piányi.",
            exampleVi = "Bộ quần áo này vừa đẹp vừa rẻ."
        ),
        VocabEntity(
            id = "zh_sh_02", topicId = "zh_shopping", language = ZH,
            word = "打折", phonetic = "dǎzhé", hanViet = "Đả chiết",
            meaningVi = "Giảm giá / Chiết khấu",
            exampleTarget = "周末商场里很多品牌打折。",
            examplePhonetic = "Zhōumò shāngchǎng lǐ hěn duō pǐnpái dǎzhé.",
            exampleVi = "Cuối tuần trong trung tâm thương mại rất nhiều hãng giảm giá."
        ),
        VocabEntity(
            id = "zh_sh_03", topicId = "zh_shopping", language = ZH,
            word = "付款", phonetic = "fùkuǎn", hanViet = "Phó khoản",
            meaningVi = "Thanh toán / Trả tiền",
            exampleTarget = "请问可以用手机扫码付款吗？",
            examplePhonetic = "Qǐngwèn kěyǐ yòng shǒujī sǎomǎ fùkuǎn ma?",
            exampleVi = "Xin hỏi có thể dùng điện thoại quét mã thanh toán không?"
        ),
        VocabEntity(
            id = "zh_sh_04", topicId = "zh_shopping", language = ZH,
            word = "质量", phonetic = "zhìliàng", hanViet = "Chất lượng",
            meaningVi = "Chất lượng",
            exampleTarget = "这个包的质量非常好。",
            examplePhonetic = "Zhège bāo de zhìliàng fēicháng hǎo.",
            exampleVi = "Chất lượng của chiếc túi này vô cùng tốt."
        ),
        VocabEntity(
            id = "zh_sh_05", topicId = "zh_shopping", language = ZH,
            word = "颜色", phonetic = "yánsè", hanViet = "Nhan sắc",
            meaningVi = "Màu sắc",
            exampleTarget = "你喜欢什么颜色的鞋子？",
            examplePhonetic = "Nǐ xǐhuan shénme yánsè de xiézi?",
            exampleVi = "Bạn thích đôi giày màu gì?"
        ),
        VocabEntity(
            id = "zh_sh_06", topicId = "zh_shopping", language = ZH,
            word = "试穿", phonetic = "shìchuān", hanViet = "Thí xuyên",
            meaningVi = "Mặc thử",
            exampleTarget = "我可以试穿一下这件外套吗？",
            examplePhonetic = "Wǒ kěyǐ shìchuān yíxià zhè jiàn wàitào ma?",
            exampleVi = "Tôi có thể mặc thử chiếc áo khoác này một chút không?"
        ),
        VocabEntity(
            id = "zh_sh_07", topicId = "zh_shopping", language = ZH,
            word = "发票", phonetic = "fāpiào", hanViet = "Phát phiếu",
            meaningVi = "Hóa đơn",
            exampleTarget = "请帮我开一张发票。",
            examplePhonetic = "Qǐng bāng wǒ kāi yì zhāng fāpiào.",
            exampleVi = "Làm ơn xuất giúp tôi một tờ hóa đơn."
        ),
        VocabEntity(
            id = "zh_sh_08", topicId = "zh_shopping", language = ZH,
            word = "快递", phonetic = "kuàidì", hanViet = "Khoái đệ",
            meaningVi = "Chuyển phát nhanh / Giao hàng",
            exampleTarget = "我网上买的东西快递已经到了。",
            examplePhonetic = "Wǒ wǎngshàng mǎi de dōngxi kuàidì yǐjīng dào le.",
            exampleVi = "Đồ tôi mua online đã được giao tới rồi."
        ),

        // ==================== ZH HSK 2: HEALTH & WEATHER ====================
        VocabEntity(
            id = "zh_hl_01", topicId = "zh_health", language = ZH,
            word = "身体", phonetic = "shēntǐ", hanViet = "Thân thể",
            meaningVi = "Cơ thể / Sức khỏe",
            exampleTarget = "祝你身体健康，天天开心！",
            examplePhonetic = "Zhù nǐ shēntǐ jiànkāng, tiāntiān kāixīn!",
            exampleVi = "Chúc bạn sức khỏe dồi dào, mỗi ngày đều vui vẻ!"
        ),
        VocabEntity(
            id = "zh_hl_02", topicId = "zh_health", language = ZH,
            word = "感冒", phonetic = "gǎnmào", hanViet = "Cảm mạo",
            meaningVi = "Cảm cúm",
            exampleTarget = "天气变冷了，注意别感冒。",
            examplePhonetic = "Tiānqì biàn lěng le, zhùyì bié gǎnmào.",
            exampleVi = "Thời tiết trở lạnh rồi, chú ý đừng để bị cảm nhé."
        ),
        VocabEntity(
            id = "zh_hl_03", topicId = "zh_health", language = ZH,
            word = "休息", phonetic = "xiūxi", hanViet = "Hưu tức",
            meaningVi = "Nghỉ ngơi",
            exampleTarget = "你太累了，早点休息吧。",
            examplePhonetic = "Nǐ tài lèi le, zǎodiǎn xiūxi ba.",
            exampleVi = "Bạn mệt quá rồi, nghỉ ngơi sớm đi nhé."
        ),
        VocabEntity(
            id = "zh_hl_04", topicId = "zh_health", language = ZH,
            word = "运动", phonetic = "yùndòng", hanViet = "Vận động",
            meaningVi = "Thể thao / Tập thể dục",
            exampleTarget = "我每周运动三次。",
            examplePhonetic = "Wǒ měi zhōu yùndòng sān cì.",
            exampleVi = "Mỗi tuần tôi tập thể dục ba lần."
        ),
        VocabEntity(
            id = "zh_hl_05", topicId = "zh_health", language = ZH,
            word = "下雨", phonetic = "xiàyǔ", hanViet = "Hạ vũ",
            meaningVi = "Trời mưa",
            exampleTarget = "外面正在下雨，记得带伞。",
            examplePhonetic = "Wàimiàn zhèngzài xiàyǔ, jìde dài sǎn.",
            exampleVi = "Bên ngoài đang mưa, nhớ mang theo ô nhé."
        ),
        VocabEntity(
            id = "zh_hl_06", topicId = "zh_health", language = ZH,
            word = "医院", phonetic = "yīyuàn", hanViet = "Y viện",
            meaningVi = "Bệnh viện",
            exampleTarget = "发烧的话应该去医院检查。",
            examplePhonetic = "Fāshāo dehuà yīnggāi qù yīyuàn jiǎnchá.",
            exampleVi = "Nếu bị sốt thì nên đến bệnh viện kiểm tra."
        ),
        VocabEntity(
            id = "zh_hl_07", topicId = "zh_health", language = ZH,
            word = "晴天", phonetic = "qíngtiān", hanViet = "Tình thiên",
            meaningVi = "Trời nắng đẹp",
            exampleTarget = "明天是晴天，我们去公园吧。",
            examplePhonetic = "Míngtiān shì qíngtiān, wǒmen qù gōngyuán ba.",
            exampleVi = "Ngày mai trời nắng đẹp, chúng ta đi công viên nhé."
        ),
        VocabEntity(
            id = "zh_hl_08", topicId = "zh_health", language = ZH,
            word = "舒服", phonetic = "shūfu", hanViet = "Thư phục",
            meaningVi = "Thoải mái / Dễ chịu",
            exampleTarget = "喝完热茶觉得很舒服。",
            examplePhonetic = "Hē wán rè chá juéde hěn shūfu.",
            exampleVi = "Uống xong trà nóng cảm thấy rất dễ chịu."
        ),

        // ==================== ZH HSK 3: EMOTIONS & OPINIONS ====================
        VocabEntity(
            id = "zh_em_01", topicId = "zh_emotions", language = ZH,
            word = "认为", phonetic = "rènwéi", hanViet = "Nhận vi",
            meaningVi = "Cho rằng / Nghĩ rằng",
            exampleTarget = "我认为每天坚持学习最重要。",
            examplePhonetic = "Wǒ rènwéi měitiān jiānchí xuéxí zuì zhòngyào.",
            exampleVi = "Tôi cho rằng kiên trì học mỗi ngày là quan trọng nhất."
        ),
        VocabEntity(
            id = "zh_em_02", topicId = "zh_emotions", language = ZH,
            word = "同意", phonetic = "tóngyì", hanViet = "Đồng ý",
            meaningVi = "Đồng ý",
            exampleTarget = "我完全同意你的看法。",
            examplePhonetic = "Wǒ wánquán tóngyì nǐ de kànfǎ.",
            exampleVi = "Tôi hoàn toàn đồng ý với quan điểm của bạn."
        ),
        VocabEntity(
            id = "zh_em_03", topicId = "zh_emotions", language = ZH,
            word = "担心", phonetic = "dānxīn", hanViet = "Đam tâm",
            meaningVi = "Lo lắng",
            exampleTarget = "别担心，一切都会好起来的。",
            examplePhonetic = "Bié dānxīn, yíqiè dōu huì hǎo qǐlái de.",
            exampleVi = "Đừng lo lắng, mọi chuyện rồi sẽ tốt đẹp cả thôi."
        ),
        VocabEntity(
            id = "zh_em_04", topicId = "zh_emotions", language = ZH,
            word = "满意", phonetic = "mǎnyì", hanViet = "Mãn ý",
            meaningVi = "Hài lòng",
            exampleTarget = "客户对我们的服务很满意。",
            examplePhonetic = "Kèhù duì wǒmen de fúwù hěn mǎnyì.",
            exampleVi = "Khách hàng rất hài lòng với dịch vụ của chúng tôi."
        ),
        VocabEntity(
            id = "zh_em_05", topicId = "zh_emotions", language = ZH,
            word = "决定", phonetic = "juédìng", hanViet = "Quyết định",
            meaningVi = "Quyết định",
            exampleTarget = "我决定今年考过HSK三级。",
            examplePhonetic = "Wǒ juédìng jīnnián kǎoguò HSK sān jí.",
            exampleVi = "Tôi quyết định năm nay thi đỗ HSK cấp 3."
        ),
        VocabEntity(
            id = "zh_em_06", topicId = "zh_emotions", language = ZH,
            word = "明白", phonetic = "míngbai", hanViet = "Minh bạch",
            meaningVi = "Hiểu rõ",
            exampleTarget = "听完解释，我终于明白了。",
            examplePhonetic = "Tīng wán jiěshì, wǒ zhōngyú míngbai le.",
            exampleVi = "Nghe xong giải thích, cuối cùng tôi cũng hiểu rồi."
        ),
        VocabEntity(
            id = "zh_em_07", topicId = "zh_emotions", language = ZH,
            word = "认真", phonetic = "rènzhēn", hanViet = "Nhận chân",
            meaningVi = "Nghiêm túc / Chăm chỉ",
            exampleTarget = "她做任何事情都非常认真。",
            examplePhonetic = "Tā zuò rènhé shìqing dōu fēicháng rènzhēn.",
            exampleVi = "Cô ấy làm bất cứ việc gì cũng vô cùng nghiêm túc."
        ),
        VocabEntity(
            id = "zh_em_08", topicId = "zh_emotions", language = ZH,
            word = "变化", phonetic = "biànhuà", hanViet = "Biến hóa",
            meaningVi = "Thay đổi / Biến đổi",
            exampleTarget = "这几年越南的发展变化很大。",
            examplePhonetic = "Zhè jǐ nián Yuènán de fāzhǎn biànhuà hěn dà.",
            exampleVi = "Mấy năm gần đây sự phát triển của Việt Nam thay đổi rất lớn."
        ),

        // ==================== ZH HSK 3: CULTURE & LIFE ====================
        VocabEntity(
            id = "zh_cu_01", topicId = "zh_culture", language = ZH,
            word = "文化", phonetic = "wénhuà", hanViet = "Văn hóa",
            meaningVi = "Văn hóa",
            exampleTarget = "我对中国传统文化很感兴趣。",
            examplePhonetic = "Wǒ duì Zhōngguó chuántǒng wénhuà hěn gǎn xìngqù.",
            exampleVi = "Tôi rất có hứng thú với văn hóa truyền thống Trung Quốc."
        ),
        VocabEntity(
            id = "zh_cu_02", topicId = "zh_culture", language = ZH,
            word = "习惯", phonetic = "xíguàn", hanViet = "Tập quán",
            meaningVi = "Thói quen / Quen với",
            exampleTarget = "我已经习惯早起背单词了。",
            examplePhonetic = "Wǒ yǐjīng xíguàn zǎoqǐ bèi dāncí le.",
            exampleVi = "Tôi đã quen dậy sớm học thuộc từ vựng rồi."
        ),
        VocabEntity(
            id = "zh_cu_03", topicId = "zh_culture", language = ZH,
            word = "节日", phonetic = "jiérì", hanViet = "Tiết nhật",
            meaningVi = "Ngày lễ / Lễ hội",
            exampleTarget = "春节是最重要的传统节日。",
            examplePhonetic = "Chūnjié shì zuì zhòngyào de chuántǒng jiérì.",
            exampleVi = "Tết Nguyên đán là ngày lễ truyền thống quan trọng nhất."
        ),
        VocabEntity(
            id = "zh_cu_04", topicId = "zh_culture", language = ZH,
            word = "历史", phonetic = "lìshǐ", hanViet = "Lịch sử",
            meaningVi = "Lịch sử",
            exampleTarget = "河内是一座历史悠久的城市。",
            examplePhonetic = "Hénèi shì yí zuò lìshǐ yōujiǔ de chéngshì.",
            exampleVi = "Hà Nội là một thành phố có lịch sử lâu đời."
        ),
        VocabEntity(
            id = "zh_cu_05", topicId = "zh_culture", language = ZH,
            word = "环境", phonetic = "huánjìng", hanViet = "Hoàn cảnh",
            meaningVi = "Môi trường",
            exampleTarget = "保护环境是每个人的责任。",
            examplePhonetic = "Bǎohù huánjìng shì měi gè rén de zérèn.",
            exampleVi = "Bảo vệ môi trường là trách nhiệm của mỗi người."
        ),
        VocabEntity(
            id = "zh_cu_06", topicId = "zh_culture", language = ZH,
            word = "经验", phonetic = "jīngyàn", hanViet = "Kinh nghiệm",
            meaningVi = "Kinh nghiệm",
            exampleTarget = "他有丰富的工作经验。",
            examplePhonetic = "Tā yǒu fēngfù de gōngzuò jīngyàn.",
            exampleVi = "Anh ấy có kinh nghiệm làm việc rất phong phú."
        ),
        VocabEntity(
            id = "zh_cu_07", topicId = "zh_culture", language = ZH,
            word = "影响", phonetic = "yǐngxiǎng", hanViet = "Ảnh hưởng",
            meaningVi = "Ảnh hưởng",
            exampleTarget = "好书会对人产生积极的影响。",
            examplePhonetic = "Hǎo shū huì duì rén chǎnshēng jījí de yǐngxiǎng.",
            exampleVi = "Sách hay sẽ tạo ra ảnh hưởng tích cực đến con người."
        ),
        VocabEntity(
            id = "zh_cu_08", topicId = "zh_culture", language = ZH,
            word = "交流", phonetic = "jiāoliú", hanViet = "Giao lưu",
            meaningVi = "Giao lưu / Trao đổi",
            exampleTarget = "学外语让我们能更好地交流。",
            examplePhonetic = "Xué wàiyǔ ràng wǒmen néng gèng hǎo de jiāoliú.",
            exampleVi = "Học ngoại ngữ giúp chúng ta có thể giao lưu tốt hơn."
        ),

        // ==================== ZH HSK 3: TECH & MODERN ====================
        VocabEntity(
            id = "zh_tc_01", topicId = "zh_tech", language = ZH,
            word = "人工智能", phonetic = "réngōng zhìnéng", hanViet = "Nhân công trí năng",
            meaningVi = "Trí tuệ nhân tạo (AI)",
            exampleTarget = "人工智能让学习语言更高效。",
            examplePhonetic = "Réngōng zhìnéng ràng xuéxí yǔyán gèng gāoxiào.",
            exampleVi = "Trí tuệ nhân tạo giúp việc học ngôn ngữ hiệu quả hơn."
        ),
        VocabEntity(
            id = "zh_tc_02", topicId = "zh_tech", language = ZH,
            word = "软件", phonetic = "ruǎnjiàn", hanViet = "Nhuyễn kiện",
            meaningVi = "Phần mềm / Ứng dụng",
            exampleTarget = "这款学习软件非常好用。",
            examplePhonetic = "Zhè kuǎn xuéxí ruǎnjiàn fēicháng hǎoyòng.",
            exampleVi = "Phần mềm học tập này cực kỳ dễ dùng."
        ),
        VocabEntity(
            id = "zh_tc_03", topicId = "zh_tech", language = ZH,
            word = "网络", phonetic = "wǎngluò", hanViet = "Võng lạc",
            meaningVi = "Mạng Internet",
            exampleTarget = "现在没有网络很不方便。",
            examplePhonetic = "Xiànzài méiyǒu wǎngluò hěn bù fāngbiàn.",
            exampleVi = "Bây giờ không có mạng thì rất bất tiện."
        ),
        VocabEntity(
            id = "zh_tc_04", topicId = "zh_tech", language = ZH,
            word = "方便", phonetic = "fāngbiàn", hanViet = "Phương tiện",
            meaningVi = "Tiện lợi / Thuận tiện",
            exampleTarget = "用手机拍照翻译太方便了。",
            examplePhonetic = "Yòng shǒujī pāizhào fānyì tài fāngbiàn le.",
            exampleVi = "Dùng điện thoại chụp ảnh dịch thật quá tiện lợi."
        ),
        VocabEntity(
            id = "zh_tc_05", topicId = "zh_tech", language = ZH,
            word = "提高", phonetic = "tígāo", hanViet = "Đề cao",
            meaningVi = "Nâng cao / Cải thiện",
            exampleTarget = "多听多说能快速提高口语水平。",
            examplePhonetic = "Duō tīng duō shuō néng kuàisù tígāo kǒuyǔ shuǐpíng.",
            exampleVi = "Nghe nhiều nói nhiều giúp nâng cao trình độ khẩu ngữ nhanh chóng."
        ),
        VocabEntity(
            id = "zh_tc_06", topicId = "zh_tech", language = ZH,
            word = "信息", phonetic = "xìnxī", hanViet = "Tín tức",
            meaningVi = "Thông tin / Tin nhắn",
            exampleTarget = "收到信息后请尽快回复我。",
            examplePhonetic = "Shōudào xìnxī hòu qǐng jǐnkuài huífù wǒ.",
            exampleVi = "Sau khi nhận được tin nhắn vui lòng trả lời tôi sớm nhé."
        ),
        VocabEntity(
            id = "zh_tc_07", topicId = "zh_tech", language = ZH,
            word = "发展", phonetic = "fāzhǎn", hanViet = "Phát triển",
            meaningVi = "Phát triển",
            exampleTarget = "科技的发展改变了我们的生活。",
            examplePhonetic = "Kējì de fāzhǎn gǎibiàn le wǒmen de shēnghuó.",
            exampleVi = "Sự phát triển của công nghệ đã thay đổi cuộc sống của chúng ta."
        ),
        VocabEntity(
            id = "zh_tc_08", topicId = "zh_tech", language = ZH,
            word = "解决", phonetic = "jiějué", hanViet = "Giải quyết",
            meaningVi = "Giải quyết",
            exampleTarget = "我们一起想办法解决这个问题。",
            examplePhonetic = "Wǒmen yìqǐ xiǎng bànfǎ jiějué zhège wèntí.",
            exampleVi = "Chúng ta cùng nhau tìm cách giải quyết vấn đề này."
        )
    )

    fun extraPhrases(): List<PhraseEntity> = listOf(
        // EXTRA EN PHRASES (B1 / Professional & Natural)
        PhraseEntity(
            id = "en_p_15", language = EN, category = "Công việc",
            textTarget = "From my perspective, this approach is more efficient.",
            phonetic = "/frʌm maɪ pərˈspek.tɪv ðɪs əˈproʊtʃ ɪz mɔːr ɪˈfɪʃ.ənt/",
            meaningVi = "Theo góc nhìn của tôi, cách tiếp cận này hiệu quả hơn.",
            contextNote = "Trình độ B1: Dùng rất hay khi nêu ý kiến trong cuộc họp."
        ),
        PhraseEntity(
            id = "en_p_16", language = EN, category = "Công việc",
            textTarget = "Could we reschedule our meeting to Thursday afternoon?",
            phonetic = "/kʊd wiː ˌriːˈskedʒ.uːl ˈaʊ.ər ˈmiː.tɪŋ tuː ˈθɜːrz.deɪ ˌæf.tərˈnuːn/",
            meaningVi = "Chúng ta có thể dời cuộc họp sang chiều thứ Năm được không?",
            contextNote = "Lịch sự và chuyên nghiệp khi cần đổi lịch hẹn."
        ),
        PhraseEntity(
            id = "en_p_17", language = EN, category = "Du lịch",
            textTarget = "My flight has been delayed by two hours.",
            phonetic = "/maɪ flaɪt hæz biːn dɪˈleɪd baɪ tuː ˈaʊ.ərz/",
            meaningVi = "Chuyến bay của tôi đã bị hoãn hai tiếng.",
            contextNote = "Câu thực tế hay dùng khi báo tin hoặc trao đổi ở sân bay."
        ),
        PhraseEntity(
            id = "en_p_18", language = EN, category = "Chào hỏi",
            textTarget = "Long time no see! What have you been up to?",
            phonetic = "/lɔːŋ taɪm noʊ siː wʌt hæv juː biːn ʌp tuː/",
            meaningVi = "Lâu rồi không gặp! Dạo này bạn đang làm gì thế?",
            contextNote = "Cực kỳ tự nhiên như người bản xứ khi gặp lại bạn cũ."
        ),

        // EXTRA ZH PHRASES (HSK 2 - HSK 3)
        PhraseEntity(
            id = "zh_p_15", language = ZH, category = "Công việc",
            textTarget = "从我的角度来看，这个方案更合适。",
            phonetic = "Cóng wǒ de jiǎodù lái kàn, zhège fāng'àn gèng héshì.",
            hanViet = "Tùng ngã đích giác độ lai khán, giá cá phương án cánh hợp thích.",
            meaningVi = "Từ góc độ của tôi mà nói, phương án này phù hợp hơn.",
            contextNote = "Trình độ HSK 3: Mẫu câu chuẩn mực khi phát biểu ý kiến."
        ),
        PhraseEntity(
            id = "zh_p_16", language = ZH, category = "Công việc",
            textTarget = "不好意思，我们能把会议改到周四下午吗？",
            phonetic = "Bù hǎoyìsi, wǒmen néng bǎ huìyì gǎi dào Zhōusì xiàwǔ ma?",
            hanViet = "Bất hảo ý tứ, ngã môn năng bả hội nghị cải đáo Chu Tứ hạ ngọ ma?",
            meaningVi = "Xin lỗi, chúng ta có thể dời cuộc họp sang chiều thứ Năm không?",
            contextNote = "Cách xin đổi lịch họp lịch sự trong công ty Trung Quốc."
        ),
        PhraseEntity(
            id = "zh_p_17", language = ZH, category = "Chào hỏi",
            textTarget = "好久不见！你最近忙什么呢？",
            phonetic = "Hǎojiǔ bújiàn! Nǐ zuìjìn máng shénme ne?",
            hanViet = "Hảo cửu bất kiến! Nhĩ tối cận mang thập ma ni?",
            meaningVi = "Lâu rồi không gặp! Dạo này bạn đang bận việc gì thế?",
            contextNote = "Câu chào hỏi thân mật cực kỳ phổ biến."
        ),
        PhraseEntity(
            id = "zh_p_18", language = ZH, category = "Mua sắm",
            textTarget = "这件有大一号的吗？我想试穿一下。",
            phonetic = "Zhè jiàn yǒu dà yí hào de ma? Wǒ xiǎng shìchuān yíxià.",
            hanViet = "Giá kiện hữu đại nhất hiệu đích ma? Ngã tưởng thí xuyên nhất hạ.",
            meaningVi = "Cái này có cỡ lớn hơn một size không? Tôi muốn mặc thử một chút.",
            contextNote = "Rất thực dụng khi mua sắm quần áo."
        )
    )
}
