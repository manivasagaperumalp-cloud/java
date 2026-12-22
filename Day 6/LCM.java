import java.util.Scanner;
class LCM {
    public static void main(String[] args) {
        Scanner sc = n ew Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int lcm = (a > b) ? a : b;
        while (true) {
            if (lcm % a == 0 && lcm % b == 0) {
                System.out.println("LCM = " + lcm);
                break;
            }
            lcm++;
        }
    }
}