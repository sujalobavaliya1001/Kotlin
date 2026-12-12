package Task
import java.util.Scanner;

fun main(){
    var get = Scanner(System.`in`);
    print("Enter your Percentage : ")
    var percentage = get.nextFloat();
    println(percentage);

    if (percentage >=80 && percentage <= 100){
        println("Grade A")
    }
    else if (percentage >=60 && percentage < 80){
        println("Grade B")
    }
    else if (percentage >=40 && percentage < 60){
        println("Grade C")
    }
    else if (percentage >=33 && percentage < 40){
        println("Grade D")
    }
    else{
        println("Fail")
    }
}