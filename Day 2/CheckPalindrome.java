


import java.util.Scanner;

public class CheckPalindrome {
    public static void main(String[] args) {

        int num, rem, rev = 0, temp;

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        num = sc.nextInt();

        temp = num;

        while (num > 0) {
            rem = num % 10;
            rev = rev * 10 + rem;
            num = num / 10;
        }

        if (temp == rev) {
            System.out.println(temp + " is a Palindrome Number");
        } else {
            System.out.println(temp + " is not a Palindrome Number");
        }

        sc.close();
    }
}
