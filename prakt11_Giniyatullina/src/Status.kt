enum class Status (val opisanie: String) {
    Generated("Заказ создан"),
    Packed("Ваш заказ собирают"),
    Delivery("Ваш заказ передается в доставку"),
    Way("Заказ в пути"),
    Awaiting("Заказ приехал");
    //метод 1. Получить подробное описание статуса заказа
    fun getOpis(): String {
        return opisanie
    }
    //метод 2. Получить примерный путь заказа в процентах
    fun getProgress(): Int {
        return when(this) {
            Generated -> 0
            Packed -> 10
            Delivery -> 30
            Way -> 80
            Awaiting -> 100
        }
    }
    //метод 3. Проверить, приехал ли
    fun getRaedy(): Boolean {
        return this == Awaiting
    }
    //метод 4. Получить следующий статус заказа
    fun getNextStatus(): Status {
        val nextStatus = (ordinal + 1) % 5
        return values()[nextStatus]
    }
}