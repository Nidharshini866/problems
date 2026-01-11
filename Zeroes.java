import java.util.*;
public class Zeroes {
        public static void main(String[] args){
Scanner sc=new Scanner(System.in);
String s=sc.nextLine();
  while (s.length() > 1 && s.charAt(0) == '0' && s.charAt(1) != '.') {
            s = s.substring(1);
        }
      while (s.contains(".") && s.endsWith("0")) {
            s = s.substring(0, s.length() - 1);
        }
        if (s.endsWith(".")) {
            s = s.substring(0, s.length()-1 );
        }
        System.out.print(s);
    }
}
