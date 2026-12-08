var userIdCounter = 1

open class User private constructor(
    val id: Int,
    val login: String,
    private val password: String,
    var name: String,
    var surname: String,
    var patronymic: String? = null,
    var birthDate: String? = null,
    var address: String? = null
) {
    constructor(
        login: String,
        password: String,
        name: String,
        surname: String,
        patronymic: String? = null,
        birthDate: String? = null,
        address: String? = null
    ) : this(userIdCounter++, login, password, name, surname, patronymic, birthDate, address)

    protected constructor(baseUser: User) : this(
        baseUser.id,
        baseUser.login,
        baseUser.password,
        baseUser.name,
        baseUser.surname,
        baseUser.patronymic,
        baseUser.birthDate,
        baseUser.address
    ) {
        if (baseUser.email.isNotEmpty()) {
            this.email = baseUser.email
        }
    }

    var email: String = ""
        set(value) {
            if (value.contains("@")) {
                field = value
            } else {
                println("[Ошибка валидации] Некорректный email для пользователя $login: $value (отсутствует '@')")
            }
        }

    val fullName: String
        get() = if (patronymic != null) {
            "$surname $name $patronymic"
        } else {
            "$surname $name"
        }

    val shortName: String
        get() {
            val nameInitial = name.firstOrNull()?.let { "$it." } ?: ""
            val patronymicInitial = patronymic?.firstOrNull()?.let { " $it." } ?: ""
            return "$surname $nameInitial$patronymicInitial".trim()
        }
}
