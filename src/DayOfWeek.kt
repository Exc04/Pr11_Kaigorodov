enum class DayOfWeek {
    MONDAY,
    TUESDAY,
    WEDNESDAY,
    THURSDAY,
    FRIDAY,
    SATURDAY,
    SUNDAY;

    // Метод 1: номер дня (1-7)
    fun getDayNumber(): Int {
        return when (this) {
            MONDAY -> 1
            TUESDAY -> 2
            WEDNESDAY -> 3
            THURSDAY -> 4
            FRIDAY -> 5
            SATURDAY -> 6
            SUNDAY -> 7
        }
    }

    // Метод 2: выходной ли день
    fun isWeekend(): Boolean {
        return this == SATURDAY || this == SUNDAY
    }

    // Метод 3: русское название
    fun getRussianName(): String {
        return when (this) {
            MONDAY -> "Понедельник"
            TUESDAY -> "Вторник"
            WEDNESDAY -> "Среда"
            THURSDAY -> "Четверг"
            FRIDAY -> "Пятница"
            SATURDAY -> "Суббота"
            SUNDAY -> "Воскресенье"
        }
    }

    // Метод 4: сокращенное название
    fun getShortName(): String {
        return when (this) {
            MONDAY -> "ПН"
            TUESDAY -> "ВТ"
            WEDNESDAY -> "СР"
            THURSDAY -> "ЧТ"
            FRIDAY -> "ПТ"
            SATURDAY -> "СБ"
            SUNDAY -> "ВС"
        }
    }
}