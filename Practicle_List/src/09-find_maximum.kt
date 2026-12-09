import java.util.Scanner;

fun main() {

    var sc = Scanner(System.`in`);
    print("Enter first number: ")
    val a = sc.nextInt()

    print("Enter second number: ")
    val b = sc.nextInt()

    print("Enter third number: ")
    val c = sc.nextInt()

    if (a > b) {
        if (a > c) {
            println("$a is Maximum")
        } else {
            println("$c is Maximum")
        }
    } else {
        if (b > c) {
            println("$b is Maximum")
        } else {
            println("$c is Maximum")
        }
    }
}