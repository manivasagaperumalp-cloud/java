
import java.util.Scanner;
public class CheckExist {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine();
        System.out.print("Enter a character: ");
        char ch = sc.next().charAt(0);
        if (str.indexOf(ch) != -1) {
            System.out.println("Character Exists");
        } else {
            System.out.println("Character Not Exists");
        }
    }
}
