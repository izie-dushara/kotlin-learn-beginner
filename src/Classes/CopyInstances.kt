package Classes

data class Userr(val name: String, val id: Int)

fun main() {
    val user = Userr("Alex", 1)

    val copiedUser = user.copy()
    println(copiedUser)

    val copiedUserChangeProp = user.copy(name = "Max")
    println(copiedUserChangeProp)

    val copiedUserChangeProps = user.copy(name = "Max", id = 2)
    println(copiedUserChangeProps)
}