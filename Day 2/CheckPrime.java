
/**
 * A prime number is a natural number greater than 1
 * that has no positive divisors other than 1 and itself.
 * Example: 2, 3, 5, 7, 11
 */

package Day3;

import java.util.Scanner;

public class CheckPrime {
    public static void main(String[] args) {

        int num, count = 0;

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        num = sc.nextInt();

        if (num > 1) {
            for (int i = 1; i <= num; i++) {
                if (num % i == 0) {
                    count++;
                }
            }
        }

        if (num > 1 && count == 2) {
            System.out.println(num + " is a Prime Number");
        } else {
            System.out.println(num + " is not a Prime Number");
        }

        sc.close();
    }
}
