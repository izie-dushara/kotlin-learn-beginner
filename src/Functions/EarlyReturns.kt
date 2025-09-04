package Functions

val registeredUserNames = mutableListOf("john_doe", "jane_smith")
val registeredEmails = mutableListOf("john@example.com", "jane@example.com")

fun registerUser(username: String, email: String) : String {
    if (username in registeredUserNames) {
        return "Username is already taken. Please choose a different username."
    }

    if (email in registeredEmails) {
        return "Email is already registered. Please use a different email."
    }

    registeredUserNames.add(username)
    registeredEmails.add(email)

    return "User registered successfully: $username"
}

fun main() {
    println(registerUser("john_doe", "newjohn@example.com"))
    println(registerUser("new_user", "newuser@example.com"))
}