class Client(
    baseUser: User,
    initialBudget: Double,
    var phoneNumber: String
) : User(baseUser) {
    var budget: Double = 0.0
        set(value) {
            if (value >= 0.0) {
                field = value
            } else {
                println("[Защита данных] Ошибка: бюджет клиента $shortName не может быть отрицательным! Попытка записать: $value")
            }
        }

    init {
        budget = initialBudget
    }
}
