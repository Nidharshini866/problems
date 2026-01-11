import java.util.Scanner;
public class Occurrence {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String s = sc.nextLine();
        
        for (char c = 'a'; c <= 'z'; c++) {
            int count = 0;

            for (int i = 0; i < s.length(); i++) {
                if (s.charAt(i) == c) {
                    count++;
                }
            }

            if (count > 0) {
                System.out.println("The occurrence of " + c + " : " + count);
            }
        }
    }
}
