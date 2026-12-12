package Task
import java.util.Scanner;

fun main(){

    var sc = Scanner(System.`in`);
    print("Enter a : ")
    var a = sc.nextDouble();
    print("Enter b : ")
    var b = sc.nextDouble();

    print("Enter operator (+, -, *, /): ")
    var operator = sc.next();

    val result = when (operator) {
        "+" -> a + b
        "-" -> a - b
        "*" -> a * b
        "/" -> a / b
        else -> "Unknown"

    }

    println("Result = $result")
}