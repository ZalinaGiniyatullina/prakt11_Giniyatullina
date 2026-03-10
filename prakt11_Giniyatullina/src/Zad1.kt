fun main() {
    println("------ДНИ НЕДЕЛИ------")
    println("Введите день недели на английском (с большой буквы): ")
    val today = readLine()
    try {
        val day = DayOfWeek.valueOf(today.toString())
        println("Сегодня: ${day.name}")
        println("Порядковый номер дня: ${day.getDay()}")
        println("Рабочий ли день? ${if (day.getWorkDay()) "Да" else "Нет"}")
        println("Сокращенное название: ${day.getShortName()}")
        println("Следующий день: ${day.getNextDay()}")

    } catch (e: IllegalArgumentException) {
        println("Ошибка, дня '$today' не существует")
    }
    println()

    println("------ЦВЕТА------")
    println("Введите название цвета на английском (с большой буквы): ")
    val colour = readLine()
    try {
        val color = Color.valueOf(colour.toString())
        println("Цвет: ${color.name}")
        println("RGB значение: ${color.getRGB()}")
        println("Название на русском: ${color.getRussianName()}")
        println("Является ли цвет теплым? ${if (color.getHot()) "Да" else "Нет"}")
        println("Является ли цвет основным? ${if (color.getOsnova()) "Да" else "Нет"}")

    } catch (e: IllegalArgumentException) {
        println("Ошибка, цвета '$colour' не существует")
    }
    println()

    println("------СТАСТУ ЗАКАЗА------")
    println("Существующие статусы заказа: Generated, Packed, Delivery, Way, Awaiting")
    println("Введите название статуса на английском (с большой буквы): ")
    val stat = readLine()
    try {
        val status = Status.valueOf(stat.toString())
        println("Статус заказа: ${status.name}")
        println("Подробное описание заказа: ${status.getOpis()}")
        println("Примерный путь заказа в %: ${status.getProgress()}")
        println("Заказ приехал? ${if (status.getRaedy()) "Да" else "Нет"}")
        println("Следующий статус заказа: ${status.getNextStatus()}")

    } catch (e: IllegalArgumentException) {
        println("Ошибка, статуса '$stat' не существует")
    }
    println()
}