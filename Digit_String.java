import java.util.*;
public class Digit_String {
   public static void main(String[] args) {
       Scanner sc=new Scanner(System.in);
       String s=sc.nextLine();
         boolean p=false;
      
        for(int i=0;i<s.length();i++){
           
           char c=s.charAt(i);
           if(Character.isDigit(c)){
           p=true;
           break;

           }
           
           
        }
        if (p) {
            System.out.print("yes");
        } 
        else{
            System.out.print("no");
        }
        
       }
   }

