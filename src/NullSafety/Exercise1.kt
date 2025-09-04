package NullSafety

data class EmployeeNull (val name: String, var salary: Int)

fun employeeById(id: Int) = when(id) {
    1 -> EmployeeNull("Mary", 20)
    2 -> null
    3 -> EmployeeNull("John", 21)
    4 -> EmployeeNull("Ann", 23)
    else -> null
}

fun salaryById(id: Int) = employeeById(id)?.salary ?: 0
fun main() {
    println((1..5).sumOf { id -> salaryById(id) })
}