package com.screenguard.privacy.screenfilter.learning.ui.alphabet

data class AlphabetItem(
    val symbol: String,
    val phonetic: String,
    val viGuide: String,
    val example: String,
    val speakText: String,
    val language: String // "EN" or "ZH"
)

object AlphabetData {

    val englishLetters: List<AlphabetItem> = listOf(
        AlphabetItem("A", "/eɪ/", "Đọc gần như 'ây'", "🍎 Apple (Quả táo)", "A. Apple", "EN"),
        AlphabetItem("B", "/biː/", "Đọc như 'bi' kéo dài", "📖 Book (Quyển sách)", "B. Book", "EN"),
        AlphabetItem("C", "/siː/", "Đọc như 'xi' kéo dài", "🐱 Cat (Con mèo)", "C. Cat", "EN"),
        AlphabetItem("D", "/diː/", "Đọc như 'đi' kéo dài", "🐶 Dog (Con chó)", "D. Dog", "EN"),
        AlphabetItem("E", "/iː/", "Đọc như 'i' kéo dài", "🥚 Egg (Quả trứng)", "E. Egg", "EN"),
        AlphabetItem("F", "/ef/", "Đọc 'ép', răng trên chạm môi dưới", "🐟 Fish (Con cá)", "F. Fish", "EN"),
        AlphabetItem("G", "/dʒiː/", "Đọc 'gi' tròn môi", "🍇 Grape (Quả nho)", "G. Grape", "EN"),
        AlphabetItem("H", "/eɪtʃ/", "Đọc 'ây-ch'", "🏠 House (Ngôi nhà)", "H. House", "EN"),
        AlphabetItem("I", "/aɪ/", "Đọc như 'ai'", "🍦 Ice cream (Kem)", "I. Ice cream", "EN"),
        AlphabetItem("J", "/dʒeɪ/", "Đọc 'giây' tròn môi", "🧃 Juice (Nước ép)", "J. Juice", "EN"),
        AlphabetItem("K", "/keɪ/", "Đọc 'khây' có bật hơi", "🔑 Key (Chìa khóa)", "K. Key", "EN"),
        AlphabetItem("L", "/el/", "Đọc 'eo', đầu lưỡi chạm lợi trên", "🍋 Lemon (Quả chanh)", "L. Lemon", "EN"),
        AlphabetItem("M", "/em/", "Đọc 'em', mím hai môi", "🎵 Music (Âm nhạc)", "M. Music", "EN"),
        AlphabetItem("N", "/en/", "Đọc 'en'", "📓 Notebook (Sổ tay)", "N. Notebook", "EN"),
        AlphabetItem("O", "/oʊ/", "Đọc 'âu'", "🍊 Orange (Quả cam)", "O. Orange", "EN"),
        AlphabetItem("P", "/piː/", "Đọc 'phi' bật hơi mạnh", "✏️ Pen (Cây bút)", "P. Pen", "EN"),
        AlphabetItem("Q", "/kjuː/", "Đọc 'kiu'", "👑 Queen (Nữ hoàng)", "Q. Queen", "EN"),
        AlphabetItem("R", "/ɑːr/", "Đọc 'a' rồi cong lưỡi", "🌧️ Rain (Cơn mưa)", "R. Rain", "EN"),
        AlphabetItem("S", "/es/", "Đọc 'ét-xì', bật âm /s/", "☀️ Sun (Mặt trời)", "S. Sun", "EN"),
        AlphabetItem("T", "/tiː/", "Đọc 'thi' bật hơi nhẹ", "🍵 Tea (Trà)", "T. Tea", "EN"),
        AlphabetItem("U", "/juː/", "Đọc 'diu'", "☂️ Umbrella (Cái ô)", "U. Umbrella", "EN"),
        AlphabetItem("V", "/viː/", "Đọc 'vi', răng trên chạm môi dưới", "🇻🇳 Vietnam (Việt Nam)", "V. Vietnam", "EN"),
        AlphabetItem("W", "/ˈdʌb.əl.juː/", "Đọc 'đắp-bồ-diu'", "💧 Water (Nước)", "W. Water", "EN"),
        AlphabetItem("X", "/eks/", "Đọc 'ếch-xì'", "📦 Box (Cái hộp)", "X. Box", "EN"),
        AlphabetItem("Y", "/waɪ/", "Đọc 'oai'", "💛 Yellow (Màu vàng)", "Y. Yellow", "EN"),
        AlphabetItem("Z", "/ziː/", "Đọc 'di' rung nhẹ (Anh Mỹ)", "🦓 Zoo (Sở thú)", "Z. Zoo", "EN")
    )

    val chineseTones: List<AlphabetItem> = listOf(
        AlphabetItem(
            symbol = "ā (Thanh 1)",
            phonetic = "55 • Ngang cao",
            viGuide = "Giữ giọng cao và thẳng đều từ đầu đến cuối (như hát nốt cao).",
            example = "妈 (mā) — Mẹ",
            speakText = "妈",
            language = "ZH"
        ),
        AlphabetItem(
            symbol = "á (Thanh 2)",
            phonetic = "35 • Lên cao",
            viGuide = "Đi từ giọng trung bình lên cao nhanh (gần giống dấu sắc tiếng Việt khi hỏi 'hả?').",
            example = "麻 (má) — Cây gai / Tê",
            speakText = "麻",
            language = "ZH"
        ),
        AlphabetItem(
            symbol = "ǎ (Thanh 3)",
            phonetic = "214 • Xuống rồi lên",
            viGuide = "Hạ giọng trầm xuống cổ họng rồi vòng nhẹ lên (gần giống dấu hỏi tiếng Việt).",
            example = "马 (mǎ) — Con ngựa",
            speakText = "马",
            language = "ZH"
        ),
        AlphabetItem(
            symbol = "à (Thanh 4)",
            phonetic = "51 • Xuống dứt khoát",
            viGuide = "Đọc từ cao tụt mạnh xuống thấp thật dứt khoát (như khi quát 'không!').",
            example = "骂 (mà) — Mắng",
            speakText = "骂",
            language = "ZH"
        )
    )

    val chineseInitials: List<AlphabetItem> = listOf(
        AlphabetItem("b", "bo", "Đọc như 'p' tiếng Việt, KHÔNG bật hơi", "爸 (bà — Bố)", "爸", "ZH"),
        AlphabetItem("p", "po", "Đọc như 'p' nhưng BẬT HƠI mạnh", "怕 (pà — Sợ)", "怕", "ZH"),
        AlphabetItem("m", "mo", "Đọc giống 'm' tiếng Việt", "妈 (mā — Mẹ)", "妈", "ZH"),
        AlphabetItem("f", "fo", "Đọc giống 'ph' tiếng Việt", "发 (fā — Phát)", "发", "ZH"),
        AlphabetItem("d", "de", "Đọc như 't' tiếng Việt, không bật hơi", "大 (dà — To)", "大", "ZH"),
        AlphabetItem("t", "te", "Đọc như 'th' tiếng Việt, bật hơi mạnh", "他 (tā — Anh ấy)", "他", "ZH"),
        AlphabetItem("n", "ne", "Đọc giống 'n' tiếng Việt", "你 (nǐ — Bạn)", "你", "ZH"),
        AlphabetItem("l", "le", "Đọc giống 'l' tiếng Việt", "来 (lái — Đến)", "来", "ZH"),
        AlphabetItem("g", "ge", "Đọc như 'c/k' tiếng Việt, không bật hơi", "哥 (gē — Anh trai)", "哥", "ZH"),
        AlphabetItem("k", "ke", "Đọc như 'kh' bật hơi mạnh từ cuống họng", "看 (kàn — Nhìn)", "看", "ZH"),
        AlphabetItem("h", "he", "Đọc giữa 'h' và 'kh' nhẹ", "好 (hǎo — Tốt)", "好", "ZH"),
        AlphabetItem("j", "ji", "Đọc như 'ch' nhẹ, đầu lưỡi chạm răng dưới", "家 (jiā — Nhà)", "家", "ZH"),
        AlphabetItem("q", "qi", "Đọc như 'ch' nhưng BẬT HƠI mạnh", "去 (qù — Đi)", "去", "ZH"),
        AlphabetItem("x", "xi", "Đọc như 'x' tiếng Việt nhẹ nhàng", "谢 (xiè — Cảm ơn)", "谢", "ZH"),
        AlphabetItem("zh", "zhi", "Đọc như 'tr' cong lưỡi, không bật hơi", "中 (zhōng — Giữa)", "中", "ZH"),
        AlphabetItem("ch", "chi", "Đọc như 'tr' cong lưỡi, BẬT HƠI mạnh", "吃 (chī — Ăn)", "吃", "ZH"),
        AlphabetItem("sh", "shi", "Đọc như 's' cong lưỡi mạnh", "是 (shì — Là)", "是", "ZH"),
        AlphabetItem("r", "ri", "Đọc như 'r' cong lưỡi, không rung", "人 (rén — Người)", "人", "ZH"),
        AlphabetItem("z", "zi", "Đọc như 'ch' thẳng lưỡi, không bật hơi", "在 (zài — Ở)", "在", "ZH"),
        AlphabetItem("c", "ci", "Đọc như 'x/ch' thẳng lưỡi, BẬT HƠI mạnh", "菜 (cài — Món ăn)", "菜", "ZH"),
        AlphabetItem("s", "si", "Đọc giống 'x' thẳng lưỡi", "三 (sān — Số 3)", "三", "ZH"),
        AlphabetItem("y", "yi", "Đọc như 'i/d' nhẹ", "一 (yī — Số 1)", "一", "ZH"),
        AlphabetItem("w", "wu", "Đọc như 'u/qu' tròn môi", "我 (wǒ — Tôi)", "我", "ZH")
    )

    val chineseFinals: List<AlphabetItem> = listOf(
        AlphabetItem("a", "a", "Mở rộng miệng đọc 'a' như tiếng Việt", "啊 (a)", "啊", "ZH"),
        AlphabetItem("o", "o", "Tròn môi đọc 'ua/ô' nhẹ", "哦 (o)", "哦", "ZH"),
        AlphabetItem("e", "e", "Đọc giữa 'ơ' và 'ưa' tiếng Việt", "饿 (è — Đói)", "饿", "ZH"),
        AlphabetItem("i", "i", "Đọc giống 'i' (đi với z,c,s,zh,ch,sh,r đọc 'ư')", "衣 (yī — Áo)", "衣", "ZH"),
        AlphabetItem("u", "u", "Tròn môi đọc 'u' tiếng Việt", "五 (wǔ — Số 5)", "五", "ZH"),
        AlphabetItem("ü", "yu", "Môi tròn chữ 'u' nhưng phát âm chữ 'i'", "鱼 (yú — Con cá)", "鱼", "ZH"),
        AlphabetItem("ai", "ai", "Đọc giống 'ai' tiếng Việt", "爱 (ài — Yêu)", "爱", "ZH"),
        AlphabetItem("ei", "ei", "Đọc gần như 'ây' tiếng Việt", "杯 (bēi — Cái cốc)", "杯", "ZH"),
        AlphabetItem("ao", "ao", "Đọc giống 'ao' tiếng Việt", "好 (hǎo — Tốt)", "好", "ZH"),
        AlphabetItem("ou", "ou", "Đọc giống 'âu' tiếng Việt", "口 (kǒu — Miệng)", "口", "ZH"),
        AlphabetItem("an", "an", "Đọc giống 'an' tiếng Việt", "安 (ān — An bình)", "安", "ZH"),
        AlphabetItem("en", "en", "Đọc giống 'ân' tiếng Việt", "门 (mén — Cửa)", "门", "ZH"),
        AlphabetItem("ang", "ang", "Đọc giống 'ang' tiếng Việt", "忙 (máng — Bận)", "忙", "ZH"),
        AlphabetItem("eng", "eng", "Đọc giống 'âng' tiếng Việt", "冷 (lěng — Lạnh)", "冷", "ZH"),
        AlphabetItem("ong", "ong", "Đọc gần như 'ung' tròn môi", "东 (dōng — Phía Đông)", "东", "ZH"),
        AlphabetItem("ia", "ia", "Đọc nối nhanh 'i-a'", "家 (jiā — Gia đình)", "家", "ZH"),
        AlphabetItem("ie", "ie", "Đọc gần như 'i-ê'", "谢 (xiè — Cảm ơn)", "谢", "ZH"),
        AlphabetItem("uo", "uo", "Đọc gần như 'ua/uô'", "国 (guó — Quốc gia)", "国", "ZH")
    )
}
