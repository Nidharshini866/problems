import java.util.*;
public class PalindromNumber{
    public static void main(String[] args) {
       Scanner sc=new Scanner(System.in);
       int a=sc.nextInt();
       int originalnum=a;
       int rev=0;
       while(a>0){
       int digit=a%10;
       rev=(rev*10)+digit;
       a=a/10;
       }
   if(rev==originalnum){
    System.out.println("palindrom");
   }
   else{
System.out.println("not palindrom");
   }
       

    }}