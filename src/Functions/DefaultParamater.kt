package Functions

fun printMessageWithPrefixDefault(message: String, prefix: String = "Info") {
    println("[$prefix] $message")
}

fun main() {
    printMessageWithPrefixDefault("Hello", "Log")
    printMessageWithPrefixDefault("Hello")
    printMessageWithPrefixDefault(prefix = "Log", message = "Hello")
}