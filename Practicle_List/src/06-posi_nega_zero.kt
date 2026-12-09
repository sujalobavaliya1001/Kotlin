import java.util.Scanner

fun main() {

    var sc = Scanner(System.`in`);
    print("Enter a number: ")
    val num = sc.nextInt();

    if (num > 0) {
        println("Number is Positive")
    } else if (num < 0) {
        println("Number is Negative")
    } else {
        println("Number is Zero")
    }
}