import java.util.Scanner;

public class ArmstrongNumber {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number: ");
        int num = sc.nextInt();

        if (isArmstrong(num)) {
            System.out.println(num + " is an Armstrong Number");
        } else {
            System.out.println(num + " is not an Armstrong Number");
        }
    }

    public static boolean isArmstrong(int num) {

        int number = num;  
        int sum = 0;

        int count = String.valueOf(num).length();

        while (number > 0) {
            int value = number % 10;
            sum += Math.pow(value, count);
            number /= 10;
        }

        return sum == num;
    }
}

