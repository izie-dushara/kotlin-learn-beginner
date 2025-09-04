package Classes

import kotlin.random.Random

data class Employeee(val name: String, var Salary: Int)
data class RandomEmployeeGenerator(var minSalary: Int, var maxSalary: Int) {
   val names = listOf("Harry", "Maguire", "Erling", "Haaland", "Lionel", "Messi")

    fun generateEmployee(): Employee = Employee(names.random(), Random.nextInt(from = minSalary, until = maxSalary))


}

fun main() {
    val empGen = RandomEmployeeGenerator(10, 30)
    println(empGen.generateEmployee())
    println(empGen.generateEmployee())
    println(empGen.generateEmployee())
    empGen.minSalary = 50
    empGen.maxSalary = 100
    println(empGen.generateEmployee())
}
