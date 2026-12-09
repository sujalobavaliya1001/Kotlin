import java.util.Scanner;

fun main(){

    var sc = Scanner(System.`in`);

    print("Enter Year : ")
    var year = sc.nextInt();
    println("Year : $year")

    if(year %4 == 0){
        println("Year is Leap Year")
    }
    else{
        println("Year is Not Leap Year")
    }
}