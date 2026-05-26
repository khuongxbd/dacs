package com.example.myapplication.data.model

// ĐỐI TƯỢNG NGƯỜI DÙNG
data class User(
    val uid: String = "",
    val name: String = "",
    val email: String = "",
    val avatarUrl: String = "",
    val role: String = "user"
)

// ĐỐI TƯỢNG LỚP HỌC
data class ClassModel(
    val classId: String = "",
    val className: String = "",
    val code: String? = null,
    val adminId: String = "",
    val memberIds: List<String> = emptyList(),
    val private: Boolean = false,
    val avatarUrl: String = "",
    val maxMembers: Int = -1 // -1 đại diện cho "Không giới hạn" số người tham gia
)

// ĐỐI TƯỢNG THÀNH VIÊN TRONG LỚP
data class ClassMember(
    val userId: String = "",
    val name: String = "",
    val joinedAt: Long = 0L
)

// ĐỐI TƯỢNG BỘ TỪ VỰNG (FLASHCARD SET)
data class FlashcardSet(
    val setId: String = "",
    val title: String = "",
    val words: List<WordItem> = emptyList(),
    val adminId: String = "",
    val assignedClassIds: List<String> = emptyList() // Lưu danh sách ID các lớp được giao bộ từ vựng này
)

data class WordItem(
    val word: String = "",
    val meaning: String = "",
    val imageUrl: String = "" // Thêm trường link ảnh minh họa cho từ vựng sang trọng hơn
)

// ĐỐI TƯỢNG BÀI KIỂM TRA TRONG LỚP
data class ClassQuiz(
    val quizId: String = "",
    val classId: String = "",
    val title: String = "",
    val duration: Int = 15,
    val startTime: Long? = null,
    val endTime: Long? = null,
    val questions: List<QuizQuestion> = emptyList()
)


data class QuizQuestion(
    val questionText: String = "",
    val optionA: String = "",
    val optionB: String = "",
    val optionC: String = "",
    val optionD: String = "",
    val correctOption: String = "",
    val explanation: String = "",
    val imageUrl: String = "" // Thêm dòng này để hỗ trợ đính kèm hình ảnh
)

// ĐỐI TƯỢNG THÔNG BÁO
data class NotificationModel(
    val notiId: String = "",
    val title: String = "",
    val content: String = "",
    val targetClassId: String = "",
    val createdAt: Long = 0L
)