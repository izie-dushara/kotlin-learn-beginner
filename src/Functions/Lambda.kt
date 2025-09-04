package Functions

fun main() {
    val upperCaseString = { text: String -> text.uppercase()}
    println(upperCaseString("hello"));
//    Lambda function without parameters
    { println("Log message") }
}