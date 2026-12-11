package com.screenguard.privacy.screenfilter.learning.ui.hanzi

data class BeginnerHanzi(
    val char: String,
    val pinyin: String,
    val hanViet: String,
    val meaningVi: String,
    val emoji: String,
    val strokeCount: Int,
    val strokeOrderVi: String,
    val visualStoryVi: String,
    val compoundExample: String
)

object HanziBeginnerData {

    val items: List<BeginnerHanzi> = listOf(
        BeginnerHanzi(
            char = "一", pinyin = "yī", hanViet = "Nhất", meaningVi = "Số 1 / Một",
            emoji = "1️⃣", strokeCount = 1,
            strokeOrderVi = "1 nét: Ngang (trái → phải)",
            visualStoryVi = "Một gạch ngang duy nhất tượng trưng cho số 1 — nét cơ bản đầu tiên của chữ Hán.",
            compoundExample = "一个 (yígè — một cái), 第一 (dì-yī — thứ nhất)"
        ),
        BeginnerHanzi(
            char = "二", pinyin = "èr", hanViet = "Nhị", meaningVi = "Số 2 / Hai",
            emoji = "2️⃣", strokeCount = 2,
            strokeOrderVi = "2 nét: Ngang ngắn trên → Ngang dài dưới",
            visualStoryVi = "Hai nét ngang song song: nét trên ngắn hơn, nét dưới dài hơn để làm đế vững chắc.",
            compoundExample = "十二 (shí'èr — 12), 二月 (èryuè — tháng 2)"
        ),
        BeginnerHanzi(
            char = "三", pinyin = "sān", hanViet = "Tam", meaningVi = "Số 3 / Ba",
            emoji = "3️⃣", strokeCount = 3,
            strokeOrderVi = "3 nét: Ngang vừa → Ngang ngắn → Ngang dài nhất",
            visualStoryVi = "Ba nét ngang tượng trưng cho Thiên (Trời) – Nhân (Người) – Địa (Đất).",
            compoundExample = "三天 (sān tiān — 3 ngày), 星期三 (thứ Tư)"
        ),
        BeginnerHanzi(
            char = "十", pinyin = "shí", hanViet = "Thập", meaningVi = "Số 10 / Mười",
            emoji = "🔟", strokeCount = 2,
            strokeOrderVi = "2 nét: Ngang trước (trái → phải) → Sổ sau (trên → dưới)",
            visualStoryVi = "Giống dấu cộng (+) hay chữ thập — quy tắc vàng: Ngang trước, Sổ sau!",
            compoundExample = "十分 (shífēn — vô cùng), 十月 (tháng 10)"
        ),
        BeginnerHanzi(
            char = "人", pinyin = "rén", hanViet = "Nhân", meaningVi = "Con người",
            emoji = "🚶", strokeCount = 2,
            strokeOrderVi = "2 nét: Phẩy (trên → trái) → Mác (giữa → phải)",
            visualStoryVi = "Hình dáng một người đang sải hai chân bước đi. Quy tắc: Phẩy trước, Mác sau!",
            compoundExample = "中国人 (người Trung Quốc), 越南人 (người Việt Nam)"
        ),
        BeginnerHanzi(
            char = "大", pinyin = "dà", hanViet = "Đại", meaningVi = "To lớn",
            emoji = "🙆", strokeCount = 3,
            strokeOrderVi = "3 nét: Ngang → Phẩy → Mác",
            visualStoryVi = "Chữ Người (人) dang rộng hai tay (一) biểu thị sự to lớn, vĩ đại!",
            compoundExample = "大学 (dàxué — Đại học), 大家 (mọi người)"
        ),
        BeginnerHanzi(
            char = "天", pinyin = "tiān", hanViet = "Thiên", meaningVi = "Bầu trời / Ngày",
            emoji = "☁️", strokeCount = 4,
            strokeOrderVi = "4 nét: Ngang ngắn trên → Ngang dài dưới → Phẩy → Mác",
            visualStoryVi = "Thêm một nét ngang trên đầu chữ Đại (大): thứ cao hơn cả người lớn chính là Bầu trời (Thiên).",
            compoundExample = "今天 (hôm nay), 天气 (tiānqì — thời tiết)"
        ),
        BeginnerHanzi(
            char = "口", pinyin = "kǒu", hanViet = "Khẩu", meaningVi = "Cái miệng / Cửa",
            emoji = "👄", strokeCount = 3,
            strokeOrderVi = "3 nét: Sổ trái → Ngang-Gập phải → Ngang đóng đáy",
            visualStoryVi = "Hình vuông mở ra giống hệt cái miệng. Quy tắc viết khung: Trái → Trên-Phải → Đóng đáy.",
            compoundExample = "人口 (rénkǒu — nhân khẩu), 出口 (lối ra)"
        ),
        BeginnerHanzi(
            char = "日", pinyin = "rì", hanViet = "Nhật", meaningVi = "Mặt trời / Ngày",
            emoji = "☀️", strokeCount = 4,
            strokeOrderVi = "4 nét: Sổ trái → Ngang-Gập → Ngang giữa → Đóng đáy",
            visualStoryVi = "Hình tròn mặt trời với tia sáng ở giữa được vuông hóa thành 4 nét. Vào trước, đóng cửa sau!",
            compoundExample = "生日 (shēngrì — sinh nhật), 日本 (Nhật Bản)"
        ),
        BeginnerHanzi(
            char = "月", pinyin = "yuè", hanViet = "Nguyệt", meaningVi = "Mặt trăng / Tháng",
            emoji = "🌙", strokeCount = 4,
            strokeOrderVi = "4 nét: Phẩy trái → Ngang-Gập-Móc → Ngang trên → Ngang dưới",
            visualStoryVi = "Hình vầng trăng khuyết có hai vệt mây vắt ngang. Ghép 日 + 月 = 明 (Minh — Sáng sủa)!",
            compoundExample = "月亮 (yuèliang — mặt trăng), 一月 (tháng 1)"
        ),
        BeginnerHanzi(
            char = "山", pinyin = "shān", hanViet = "Sơn", meaningVi = "Ngọn núi",
            emoji = "⛰️", strokeCount = 3,
            strokeOrderVi = "3 nét: Sổ giữa trước → Sổ-Gập-Ngang trái → Sổ phải",
            visualStoryVi = "Ba nét dựng thẳng đứng giống hệt 3 đỉnh núi nhấp nhô (giữa cao nhất).",
            compoundExample = "火山 (huǒshān — núi lửa), 山水 (sơn thủy)"
        ),
        BeginnerHanzi(
            char = "水", pinyin = "shuǐ", hanViet = "Thủy", meaningVi = "Nước",
            emoji = "💧", strokeCount = 4,
            strokeOrderVi = "4 nét: Sổ-Móc giữa → Ngang-Phẩy trái → Phẩy phải → Mác phải",
            visualStoryVi = "Dòng suối chảy ở giữa kèm các giọt nước bắn sang hai bên. Quy tắc: Giữa trước, hai bên sau!",
            compoundExample = "水果 (shuǐguǒ — trái cây), 喝水 (uống nước)"
        ),
        BeginnerHanzi(
            char = "火", pinyin = "huǒ", hanViet = "Hỏa", meaningVi = "Ngọn lửa",
            emoji = "🔥", strokeCount = 4,
            strokeOrderVi = "4 nét: Chấm trái → Phẩy ngắn phải → Phẩy dài giữa → Mác phải",
            visualStoryVi = "Giống hình ngọn lửa bập bùng với hai tia lửa nhỏ bắn lên ở hai bên chữ 人.",
            compoundExample = "火车 (huǒchē — tàu hỏa), 火山 (núi lửa)"
        ),
        BeginnerHanzi(
            char = "木", pinyin = "mù", hanViet = "Mộc", meaningVi = "Cây / Gỗ",
            emoji = "🌳", strokeCount = 4,
            strokeOrderVi = "4 nét: Ngang → Sổ giữa → Phẩy trái → Mác phải",
            visualStoryVi = "Thân cây thẳng đứng, cành vươn ngang và hai rễ cắm xuống đất. 2 cây 木+木 = 林 (Rừng)!",
            compoundExample = "木头 (mùtou — gỗ), 树木 (cây cối)"
        ),
        BeginnerHanzi(
            char = "中", pinyin = "zhōng", hanViet = "Trung", meaningVi = "Ở giữa / Trung tâm",
            emoji = "🎯", strokeCount = 4,
            strokeOrderVi = "4 nét: Sổ trái → Ngang-Gập → Ngang đáy → Sổ dài xuyên giữa",
            visualStoryVi = "Một nét sổ thẳng xuyên chính giữa hình chữ nhật — nghĩa là 'chính giữa'!",
            compoundExample = "中国 (Zhōngguó — Trung Quốc), 中文 (tiếng Trung)"
        ),
        BeginnerHanzi(
            char = "女", pinyin = "nǚ", hanViet = "Nữ", meaningVi = "Phụ nữ / Con gái",
            emoji = "👩", strokeCount = 3,
            strokeOrderVi = "3 nét: Phẩy-Chấm → Phẩy dài → Ngang",
            visualStoryVi = "Hình người phụ nữ ngồi duyên dáng chắp tay. Ghép 女 + 子 = 好 (Hảo — Tốt đẹp)!",
            compoundExample = "女儿 (nǚ'ér — con gái), 女孩 (cô gái)"
        ),
        BeginnerHanzi(
            char = "子", pinyin = "zǐ", hanViet = "Tử", meaningVi = "Em bé / Con cái",
            emoji = "👶", strokeCount = 3,
            strokeOrderVi = "3 nét: Ngang-Phẩy → Cong-Móc giữa → Ngang dài",
            visualStoryVi = "Hình em bé quấn tã dang hai tay (nét ngang) đòi bế.",
            compoundExample = "儿子 (érzi — con trai), 孩子 (trẻ em)"
        ),
        BeginnerHanzi(
            char = "心", pinyin = "xīn", hanViet = "Tâm", meaningVi = "Trái tim / Tấm lòng",
            emoji = "❤️", strokeCount = 4,
            strokeOrderVi = "4 nét: Chấm trái → Nét nằm-Móc → Chấm giữa → Chấm phải",
            visualStoryVi = "Hình trái tim nằm nghiêng với 3 chấm như nhịp tim đập. Rất nhiều chữ cảm xúc có bộ Tâm!",
            compoundExample = "开心 (kāixīn — vui vẻ), 关心 (quan tâm)"
        ),
        BeginnerHanzi(
            char = "手", pinyin = "shǒu", hanViet = "Thủ", meaningVi = "Bàn tay",
            emoji = "✋", strokeCount = 4,
            strokeOrderVi = "4 nét: Phẩy ngang trên → Ngang ngắn → Ngang dài → Cong-Móc giữa",
            visualStoryVi = "Hình các ngón tay xòe ra gắn liền với cổ tay.",
            compoundExample = "手机 (shǒujī — điện thoại), 洗手 (rửa tay)"
        ),
        BeginnerHanzi(
            char = "门", pinyin = "mén", hanViet = "Môn", meaningVi = "Cánh cửa",
            emoji = "🚪", strokeCount = 3,
            strokeOrderVi = "3 nét: Chấm trái trên → Sổ trái → Ngang-Gập-Móc phải",
            visualStoryVi = "Hình khung cửa lớn với hai cánh đối xứng hai bên.",
            compoundExample = "开门 (kāimén — mở cửa), 门口 (cổng vào)"
        )
    )
}
