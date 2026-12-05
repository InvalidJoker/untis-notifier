package config

import kotlinx.datetime.DayOfWeek
import kotlinx.datetime.serializers.DayOfWeekSerializer
import kotlinx.datetime.toKotlinLocalDate
import kotlinx.serialization.Serializable
import java.time.LocalDate

// lesson times on a weekday to never send notifications for, e.g. THURSDAY lessons 7 and 8
@Serializable
data class IgnoredLessonConfig(
    @Serializable(with = DayOfWeekSerializer::class)
    val day: DayOfWeek,
    val lessons: Set<Int>
) {
    fun matches(date: LocalDate, lessonTime: Int): Boolean =
        date.toKotlinLocalDate().dayOfWeek == day && lessonTime in lessons
}
