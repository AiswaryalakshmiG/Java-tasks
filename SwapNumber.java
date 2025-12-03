import java.util.Scanner;
public class SwapNumber{
public static void main(String[] args){
Scanner sc= new Scanner(System.in);
System.out.println("Enter the 1st number: ");
int number1 = sc.nextInt();

System.out.println("Enter the 2nd number: ");
int number2 = sc.nextInt();

int temp = number1;
number1= number2;
number2= temp;

System.out.println("After swap: ");
System.out.println("1st number: "+ number1);
System.out.println("2st number: "+ number2);
}
}
