enum class DayOfWeek(val dayNumber: Int) {
    Monday(1),
    Tuesday(2),
    Wednesday(3),
    Thursday(4),
    Friday(5),
    Saturday(6),
    Sunday(7);
    //метод 1. получить порядковый номер
    fun getDay(): Int {
        return dayNumber
    }
    //метод 2. Узнать рабочий ли день
    fun getWorkDay(): Boolean {
        return this != Saturday && this != Sunday
    }
    //метод 3. Получить сокращенное название
    fun getShortName(): String {
        return this.name.substring(0, 3)
    }
    //метод 4. Получить следующий день
    fun getNextDay(): DayOfWeek {
        val nextDay = (dayNumber + 1) % 8
        return values()[nextDay]
    }
}