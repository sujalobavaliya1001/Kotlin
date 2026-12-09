import java.util.Scanner;

fun main() {
    var sc = Scanner(System.`in`);
    print("Enter day number (1-7): ")
    val day = sc.nextInt();

    when (day) {
        1 -> println("Monday")
        2 -> println("Tuesday")
        3 -> println("Wednesday")
        4 -> println("Thursday")
        5 -> println("Friday")
        6 -> println("Saturday")
        7 -> println("Sunday")
        else -> println("Invalid Day Number")
    }
}