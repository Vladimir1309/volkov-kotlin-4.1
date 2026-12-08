import java.time.LocalDate
import java.time.format.DateTimeFormatter

class Employee(
    baseUser: User,
    protected var baseSalary: Double,
    private val commissionRate: Double,
    employmentDate: String? = null
) : User(baseUser) {
    val employmentDate: String = employmentDate
        ?: LocalDate.now().format(DateTimeFormatter.ofPattern("dd.MM.yyyy"))

    var isOnDuty: Boolean = false
    var dealsCount: Int = 0

    fun calculateMonthlyPay(): Double {
        return baseSalary + (dealsCount * 50000.0 * commissionRate)
    }
}
