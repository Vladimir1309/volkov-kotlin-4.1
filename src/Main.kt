fun main() {
    println("=== Запуск бизнес-симуляции дилерского центра «В движении» ===\n")

    val dlcFleet = Fleet()
    dlcFleet.budget = 10000000.0

    val person1 = User("best_seller", "p@ss123", "Петр", "Николаев")
    person1.email = "petr@v-dvizhenii.ru"

    val person2 = User("senior_seller", "boss777", "Мария", "Иванова")
    person2.email = "maria@v-dvizhenii.ru"

    val person3 = User("rich_buyer", "123456", "Алексей", "Смирнов")
    val person4 = User("budget_buyer", "654321", "Иван", "Петров")

    dlcFleet.hireEmployee(person1, baseSalary = 60000.0, commissionRate = 0.05)
    dlcFleet.hireEmployee(person2, baseSalary = 90000.0, commissionRate = 0.07, employmentDate = "15.05.2025")

    dlcFleet.registerClient(person3, initialBudget = 5000000.0, phoneNumber = "+79991112233")
    dlcFleet.registerClient(person4, initialBudget = 300000.0, phoneNumber = "+79995554433")

    val carVin = "2HGES16515H559795"
    val truckVin = "YV1RS592382627952"
    val busVin = generateRandomVin()

    val car = Car(carVin, "Volvo", "XC90", "серебро", 3000000.0, "Внедорожник")
    val truck = Truck(truckVin, "KAMAZ", "54901", "белый", 7000000.0, 20.0)
    val bus = Bus(busVin, "Yutong", "ZK6122H", "красный", 4000000.0, 53)

    dlcFleet.addVehicle(car)
    dlcFleet.addVehicle(truck)
    dlcFleet.addVehicle(bus)

    println("\n--- [Тест] Проверка механизмов инкапсуляции и валидации ---")
    val initialCarPrice = car.price
    car.price = -500.0
    println("Изменение цены на отрицательную. Текущая цена: ${car.price} (Ожидается: $initialCarPrice)")

    person1.email = "bad_email_without_at"
    println("----------------------------------------------------------\n")

    println("[Сделка №1] Тест: Попытка продать машину по поддельному VIN")
    dlcFleet.makeDeal(employeeId = 1, clientId = 3, vin = "NON_EXISTENT_VIN_123")

    println("\n[Сделка №2] Тест: Попытка покупки грузовика клиентом с нехваткой средств")
    dlcFleet.makeDeal(employeeId = 1, clientId = 4, vin = truckVin)

    println("\n[Сделка №3] Тест: Оформление успешной продажи легкового автомобиля")
    dlcFleet.makeDeal(employeeId = 1, clientId = 3, vin = carVin)

    println("\n=== Финансовый аудит по итогам симуляции ===")
    println("Баланс компании Fleet: ${String.format(java.util.Locale.US, "%.1f", dlcFleet.budget)} руб. (Ожидается: 13000000.0)")

    val manager1 = dlcFleet.findEmployeeById(1)
    if (manager1 != null) {
        println("Зарплата сотрудника ${manager1.shortName} за месяц: ${manager1.calculateMonthlyPay()} руб. (Ожидается: 62500.0)")
    }
    println("=============================================")
}
