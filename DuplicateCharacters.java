import java.util.*;
public class DuplicateCharacters {
 public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    String s=sc.nextLine();
    char[] c=s.toCharArray();
    for(int i=0;i<c.length;i++){
    for(int j=i+1;j<c.length;j++){
if(c[i]!=c[j]){
    System.out.println(c[i]);
    break;
}}}}   
}
