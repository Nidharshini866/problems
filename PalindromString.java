
import java.util.*;
public class PalindromString {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        String original=s;
        String rev="";
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            rev=c+rev;
        }
        if(rev.equals(original)){
            System.out.print("palindrome");
        }
        else{
            System.out.print("not palindrome");
        }

    }
    
}
