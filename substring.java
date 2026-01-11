import java.util.*;
public class substring{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
//         String s="abc";
// for (int i = 0; i < s.length(); i++) {
//     for (int j = i + 1; j <= s.length(); j++) {     //print all substring
//         System.out.println(s.substring(i, j));
//     }
// }}}
//////////////////////////////////////////////////////////////////////////////////

// String s="hello";
// int n=s.length();
// int total=n*(n+1)/2;           //total substrings
// System.out.print(total);
//     }}

/////////////////////////////////////////////////////////////////////////////////

// String s="abaca";
//  char c = sc.next().charAt(0);
// int count=0;
// for(int i=0;i<s.length();i++){
// for(int j=i+1;j<=s.length();j++){               //count the substring start and ending 
//                                                 //with specific character
//     String sub=s.substring(i,j);
//     if(sub.charAt(0)=='a'&&sub.charAt(sub.length()-1)=='a'){
//         count++;
//     }
// }

// }       //refer substringprac
// System.out.print(count);
//     }}
///////////////////////////////////////////////////////////////////////////////////////

String s="bbcabcab";
int left=0;
int right=0;
int distance=0;
String longsub="";
HashSet<Character> se=new HashSet<>();      //longest substring without repeatin characters
for(int i=0;i<s.length();i++){
    char c=s.charAt(i);
    while(se.contains(c)){
        se.remove(s.charAt(left));
    left++;
    }
   se.add(c);
   right=i;
    
  if (right - left + 1 > distance) {
    distance=right - left + 1;
longsub=s.substring(left,right+1);
  }
}
System.out.print(longsub);
    }}
////////////////////////////////////////////////////////////////////////////////////////


// String s="babad";

//     String longest="";
//     for(int i=1;i<s.length();i++){   //longest palindromic substring
//             int left=i-1;
//     int right=i;
//     while(left>=0&&right<s.length()&&s.charAt(left)==s.charAt(right)){
//         if(right-left+1>longest.length()){
//             longest=s.substring(left,right+1);
//         }
//         left--;
//      right++;
//     }
//     left=i-1;
//     right=i+1;
//      while(left>=0&&right<s.length()&&s.charAt(left)==s.charAt(right)){
//         if(right-left+1>longest.length()){
//             longest=s.substring(left,right+1);
//         }
//         left--;
//      right++;
//     }
// }

//         System.out.println("Longest Palindromic Substring: " + longest);
// }
//     }
///////////////////////////////////////////////////////////////////////////////////////

// String s="babad";
// Set<String> unique=new HashSet<>();
// // int count=1;
// String longest="";
// for(int i=0;i<s.length();i++){
//    unique.add(s.substring(i,i+1));          //unique palindromes
// }                                            //count of unique palindrome
// for(int i=1;i<s.length();i++){
//     // count++;
//       int left=i-1;
//     int right=i;
// while(left>=0&&right<s.length()&& s.charAt(left)== s.charAt(right)){
//     // count++;
// // if(right-left+1>longest.length()){
// //     longest=s.substring(left,right+1);
// // }
// unique.add(s.substring(left,right+1));
// left--;
// right++;
// }
//    left=i-1;
//   right=i+1;
// while(left>=0&&right<s.length()&& s.charAt(left)== s.charAt(right)){
//     // count++;
// // if(right-left+1>longest.length()){
// //     longest=s.substring(left,right+1);
// // }
// unique.add(s.substring(left,right+1));
// left--;
// right++;
// }
// }
// System.out.println(unique.size());
// for(String x:unique){
//     System.out.println(x+" ");
// }
// }}
//////////////////////////////////////////////////////////////////////////////

// String s="NaveenKumar";
// int k=3;
// for(int i=0;i<k;i++){
//     for(int j=i;j<k;j++){
//         for(int p=i;p<=j;p++){
//             System.out.println(s.substring(i,i+1));
//         }
//     }
// }}}
//////////////////////////////////////////////////////////////////////////////////


// String s = "hello";
// if (s.length() > 0 
//     && Character.isUpperCase(s.charAt(0))
//     && s.substring(1).equals(s.substring(1).toLowerCase())) {
//     System.out.println("valid");
// }
// else if(s.substring(1).equals(s.substring(1).toLowerCase())){
//      System.out.println("valid");
// }
// else if(s.substring(1).equals(s.substring(1).toUpperCase())){
//     System.out.println("valid");
// }
// else{
//     System.out.println("Invalid");
// }}}
//////////////////////////////////////////////////////////////////////////////////


























