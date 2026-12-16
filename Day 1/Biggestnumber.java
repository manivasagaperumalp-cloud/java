
import java.util.Scanner;
class Biggestnumber {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.println("Enter a first number:");
int a = sc.nextInt();
System.out.println("Enter a second number:");
int b = sc.nextInt();
System.out.println("Enter a third number:");
int c = sc.nextInt();
if (a > b && a > c) {
 System.out.println(a + " is the biggest number");
}
else if (b > a && b > c) {
 System.out.println(b + " is the biggest number");
}
else if (c > a && c > b) {
 System.out.println(c + " is the biggest number");
}
else {
 System.out.println("Two or more numbers are equal to the biggest number");
}
 sc.close();
}
}
