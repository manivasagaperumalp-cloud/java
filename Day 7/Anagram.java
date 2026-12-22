import java.util.Scanner;
public class Anagram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Sentence 1: ");
        String str1 = sc.nextLine();
        System.out.print("Enter Sentence 2: ");
        String str2 = sc.nextLine();
        str1 = str1.toLowerCase().replace(" ", "");
        str2 = str2.toLowerCase().replace(" ", "");
        char[] a = str1.toCharArray();
        char[] b = str2.toCharArray();
        java.util.Arrays.sort(a);
        java.util.Arrays.sort(b);
        if (java.util.Arrays.equals(a, b)) {
            System.out.println("Both sentences are Anagrams");
        } else {
            System.out.println("Both sentences are Not Anagrams");
        }
    }
}