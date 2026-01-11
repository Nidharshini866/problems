import java.util.*;
public class substringprac {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
    //     String s="abc";
    //     char[] c=s.toCharArray();
    //     for(int i=0;i<c.length;i++){
    //         for(int j=i;j<c.length;j++){
    //             for(int k=i;k<=j;k++){
    //                 System.out.print(c[k]+" ");
    //             }
    //             System.out.println();
    //         }
    //     }
    // }}
///////////////////////////////////////////////////////////////////

    //  String s="abc";
    //     char[] c=s.toCharArray();
    //     int count=0;
    //     for(int i=0;i<c.length;i++){
            
    //         for(int j=i;j<c.length;j++){
    //             count++;
              
    //         }
    //     }
    //     System.out.print(count);
    // }}
///////////////////////////////////////////////////////////////

// String s = "abaca";
// String s1="a";
// int count = 0;
// char[] c=s.toCharArray();
// for(int i=0;i<c.length;i++){ //count subarray with start and end with same char
  
//             for(int j=i;j<c.length;j++){
//                 StringBuilder set=new StringBuilder();
//                 for(int k=i;k<=j;k++){
//                    set.append(c[k]);
//                 }
//                 String sb=set.toString();
//                 if(sb.startsWith(String.valueOf(s1))&& sb.endsWith(String.valueOf(s1))){
//                     count++;
//                 }
//             }
//         }
//         System.out.print(count);
//     }}
//////////////////////////////////////////////////////////////////////////////

// String s="babad";
// String longsub="";
// //odd length;
// for(int i=0;i<s.length();i++){
// int left=i;
// int right=i;
// while(left>=0&&right<s.length()&&s.charAt(left)==s.charAt(right)){
//     String sub=s.substring(left,right+1);
//     if(sub.length()>longsub.length()){
//         longsub=sub;
//     }
//     left--;
// right++;
// }


// //even length

// left=i;
// right=i;
// while(left>=0&&right<s.length()&&s.charAt(left)==s.charAt(right)){
//     String sub=s.substring(left,right+1);
//     if(sub.length()>longsub.length()){
//         longsub=sub;
//     }
//     left--;
// right++;
// }


// }
//     System.out.println("Longest Palindromic Substring: " + longsub);
//     }}
///////////////////////////////////////////////////////////////////////////

// String s="babad";

// Set<String> a=new HashSet<>();
// String longpal="";
// for(int i=0;i<s.length();i++){
// int left=i;
// int right=i;
// while(left>=0 && right<s.length() && s.charAt(left)==s.charAt(right)){
// String sub=s.substring(left,right+1);
// if(sub.length()>longpal.length()){
//     longpal=sub;
// }
// left--;
// right++;
// }

// left=i;
// right=i+1;
// while(left>=0 && right<s.length() && s.charAt(left)==s.charAt(right)){
// String sub=s.substring(left,right+1);
// if(sub.length()>longpal.length()){
//     longpal=sub;
// }
// left--;
// right++;
// }
// }
// System.out.println(longpal);

// }

//     }

///////////////////////////////////////////////////////////////////////

// String[] c={"floor","flower","flow"};
// String s=c[0];
// for(int i=1;i<c.length;i++){
//     while(!c[i].startsWith(s)){
//         s=s.substring(0,s.length()-1);
//     }
// }
// System.out.print(s);
//     }}

























