class Fleet {
    var budget: Double = 0.0

    private val _staff = mutableListOf<Employee>()
    private val _clients = mutableListOf<Client>()
    private val _stock = mutableListOf<Vehicle>()

    val stock: List<Vehicle>
        get() = _stock

    fun hireEmployee(
        user: User,
        baseSalary: Double,
        commissionRate: Double,
        employmentDate: String? = null
    ) {
        val employee = Employee(user, baseSalary, commissionRate, employmentDate)
        _staff.add(employee)
        println("[Fleet] Сотрудник ${employee.shortName} (ID: ${employee.id}) успешно нанят в штат. Дата приема: ${employee.employmentDate}")
    }

    fun fireEmployee(id: Int) {
        val employee = _staff.find { it.id == id }
        if (employee != null) {
            _staff.remove(employee)
            println("[Fleet] Сотрудник ${employee.shortName} (ID: $id) уволен.")
        } else {
            println("[Предупреждение] Сотрудник с ID: $id не найден.")
        }
    }

    fun registerClient(user: User, initialBudget: Double, phoneNumber: String) {
        val client = Client(user, initialBudget, phoneNumber)
        _clients.add(client)
        println("[Fleet] Клиент ${client.shortName} (ID: ${client.id}) зарегистрирован в базе данных с бюджетом ${client.budget} руб.")
    }

    fun addVehicle(vehicle: Vehicle) {
        _stock.add(vehicle)
        println("[Fleet] ТС ${vehicle.brand} ${vehicle.model} (VIN: ${vehicle.vin}) принято на склад шоурума.")
    }

    fun removeVehicle(vehicle: Vehicle) {
        _stock.remove(vehicle)
    }

    fun findEmployeeById(id: Int): Employee? {
        return _staff.find { it.id == id }
    }

    fun makeDeal(employeeId: Int, clientId: Int, vin: String) {
        val employee = _staff.find { it.id == employeeId }
        val client = _clients.find { it.id == clientId }
        val vehicle = _stock.find { it.vin == vin }

        if (employee == null || client == null || vehicle == null) {
            println("[Критическая ошибка] Сделка сорвана: один или несколько участников/ТС не найдены в системе.")
            return
        }

        if (client.budget < vehicle.price) {
            println("[Ошибка транзакции] У клиента ${client.shortName} недостаточно средств (${client.budget} руб.) для покупки ${vehicle.brand} за ${vehicle.price} руб.")
            return
        }

        client.budget -= vehicle.price
        budget += vehicle.price
        employee.dealsCount++
        removeVehicle(vehicle)

        println("[Успех] Сделка проведена успешно!")
        println(" - Продавец: ${employee.fullName}")
        println(" - Покупатель: ${client.fullName}")
        println(" - Автомобиль: ${vehicle.brand} ${vehicle.model} продан за ${vehicle.price} руб.")
    }
}
