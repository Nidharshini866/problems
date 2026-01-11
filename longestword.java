import java.util.*;
public class longestword {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

        String[] s1 = s.split(" ");
        String longword = "";
        int longcount = 0;

        for (String r : s1) {
            int l = r.length();
            if (l > longcount) {
                longcount = l;    // update length
                longword = r;     // update word
            }
        }

        System.out.println("Longest word: " + longword);
        System.out.println("Length: " + longcount);
    }
}
