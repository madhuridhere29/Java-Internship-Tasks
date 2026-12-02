package Day2;
import java.util.Scanner;
public class PrimeCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = sc.nextInt();
        boolean isPrime = number > 1;
        for (int i = 2; i <= number / i && isPrime; i++) {
            if (number % i == 0) isPrime = false;
        }
        if (isPrime)
            System.out.println(number + " is a prime number");
        else
            System.out.println(number + " is not a prime number");
        sc.close();
    }
}
