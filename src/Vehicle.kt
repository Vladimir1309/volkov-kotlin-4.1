import java.util.UUID

fun generateRandomVin(): String {
    return UUID.randomUUID()
        .toString()
        .replace("-", "")
        .take(17)
        .uppercase()
}

open class Vehicle(
    val vin: String = generateRandomVin(),
    val brand: String,
    val model: String,
    var color: String,
    initialPrice: Double
) {
    var price: Double = 1.0
        set(value) {
            if (value > 0.0) {
                field = value
            } else {
                println("[Защита данных] Ошибка: Цена для $brand $model должна быть строго больше нуля! Попытка записать: $value")
            }
        }

    init {
        price = initialPrice
    }
}

class Car(
    vin: String = generateRandomVin(),
    brand: String,
    model: String,
    color: String,
    price: Double,
    val bodyType: String
) : Vehicle(vin, brand, model, color, price)

class Truck(
    vin: String = generateRandomVin(),
    brand: String,
    model: String,
    color: String,
    price: Double,
    val loadCapacity: Double
) : Vehicle(vin, brand, model, color, price)

class Bus(
    vin: String = generateRandomVin(),
    brand: String,
    model: String,
    color: String,
    price: Double,
    val passengerCapacity: Int
) : Vehicle(vin, brand, model, color, price)
