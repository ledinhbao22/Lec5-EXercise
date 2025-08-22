
package Lec5;
import java.util.Scanner;



public class Exercise12PrimeNumberCheck {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter an int number bigger than 1: ");
        int n = keyboard.nextInt();

        boolean isPrime = true; 

        if (n <= 1) {
            isPrime = false;
        } else {
           
            for (int i = 2; i * i <= n; i++) {
                if (n % i == 0) {
                    isPrime = false;
                    break;
                }
            }
        }

        if (isPrime) {
            System.out.println("La so nguyen to");
        } else {
            System.out.println("Khong phai so nguyen to");
        }

        keyboard.close();
    }
}
