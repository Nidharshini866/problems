import java.util.*;
public class nidhu {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
 s=s.replaceAll("(?i)[a,e,i,o,u]","*");
 System.out.println(s);
    }
    
}

