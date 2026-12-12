fun main() {
    // 1. Inclusive range (1 to 5)
    println("--- Inclusive Range ---")
    for (i in 1..5) {
        print("$i ")
    }
    println("\n")

    // 2. Exclusive range with step (0 to 8, skipping by 2)
    println("--- Exclusive Range with Step ---")
    for (i in 0..<10 step 2) {
        print("$i ")
    }
    println("\n")

    // 3. Countdown using downTo
    println("--- Countdown ---")
    for (i in 5 downTo 1) {
        print("$i ")
    }
    println("\n")

    // 4. Iterating over a List with index and value
    println("--- List with Index ---")
    val languages = listOf("Kotlin", "Java", "Python")
    for ((index, lang) in languages.withIndex()) {
        println("Index $index: $lang")
    }
    println()

    // 5. Iterating over a Map (Key-Value pairs)
    println("--- Map Iteration ---")
    val userAges = mapOf("Aarav" to 25, "Diya" to 28, "Rohan" to 22)
    for ((name, age) in userAges) {
        println("$name is $age years old")
    }
    println()

    // 6. Loop Control (continue and break)
    println("--- Loop Control (Skip 3, Stop at 7) ---")
    for (num in 1..10) {
        if (num == 3) continue // Skips printing 3
        if (num == 7) break    // Exits the loop completely at 7
        print("$num ")
    }
}
