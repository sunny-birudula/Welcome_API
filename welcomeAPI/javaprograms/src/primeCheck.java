import java.util.Scanner;

public class primeCheck {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("enter a number to checck:");
        int number = scanner.nextInt();
        boolean flag = true;
        for (int i = 2; i < Math.sqrt(number); i++) {
            if (number % i == 0) {
                flag = false;
            }
        }
        if(flag == true){
            System.out.println("The number is prime");

        }
        else{
            System.out.println("The number is not prime");
        }
    }
}