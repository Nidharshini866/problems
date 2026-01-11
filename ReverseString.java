import java.util.*;
public class ReverseString{
    public static void main(String[] args) {
Scanner sc=new Scanner(System.in);
String s=sc.nextLine();
 String reversedstr="";
 for(int i=0;i<s.length();i++){
    char c=s.charAt(i);
    reversedstr=c+reversedstr;
 }
 System.out.print(reversedstr);


    }
}
