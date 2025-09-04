package Functions

fun main() {
    val upperCaseString: (String) -> String = { text -> text.uppercase()}
    println(upperCaseString("hello"))
}