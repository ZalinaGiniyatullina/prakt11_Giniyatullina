enum class Color (val rgb: Int) {
    Red(0xFF0000),
    Orange(0xFFA500),
    Yellow(0xFFFF00),
    Green(0x00FF00),
    Blue(0x0000FF),
    Purple(0xEE82EE);
    //метод 1. Получить rgb значение
    fun getRGB(): Int {
        return rgb
    }
    //метод 2. Название цвета на русском
    fun getRussianName(): String {
        return when(this) {
            Red -> "Красный"
            Orange -> "Оранжевый"
            Yellow -> "Желтый"
            Green -> "Зеленый"
            Blue -> "Голубой"
            Purple -> "Фиолетовый"
        }
    }
    //метод 3. Является ли цвет теплым
    fun getHot(): Boolean {
        return this == Red || this == Orange || this == Yellow
    }
    //метод 4. Проверить основной ли цвет
    fun getOsnova(): Boolean {
        return when(this) {
            Red, Yellow, Blue -> true
            else -> false
        }
    }
}