import java.util.*;
public class Reverse_Sentence {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        String rev="";
        for(char c:s.toCharArray()){
            rev=c+rev;
        }
        System.out.println(rev);
    }
}


Scanner sc=new Scanner(System.in);
    String s=sc.nextLine();
    String[] s1=s.split(" ");
   
String rev = "";
for(String r : s1){
    String temp = "";
    for(int i = 0; i < r.length(); i++){
        temp = r.charAt(i) + temp;
    }
    rev += temp ;
}
System.out.print(rev);
