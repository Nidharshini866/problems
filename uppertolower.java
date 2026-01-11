import java.util.*;

public class Uppertolower {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter string: ");
        String s = sc.nextLine(); // Input like "BaNana"
        String r = "";

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (c >= 'A' && c <= 'Z') {
                r += (char)(c + 32); // Uppercase → lowercase
            } else if (c >= 'a' && c <= 'z') {
                r += (char)(c - 32); // Lowercase → uppercase
            } else {
                r += c; // Non-letters remain the same
            }
        }

        System.out.println(r);
    }
}
