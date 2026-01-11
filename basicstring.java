import java.util.*;
public class basicstring {
   public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
//     String s=sc.nextLine();
//     String rev="";
//     for(int i=0;i<s.length();i++){        //reverse string
//         char c=s.charAt(i);
//         rev=c+rev;
//     }
//     System.out.print(rev);
//    }
// }
//////////////////////////////////////////////////////////////////////////////////

// String s=sc.nextLine();
// String temp=s;
// String rev="";
// for(int i=0;i<s.length();i++){        //palindrome
//     char c=s.charAt(i);
//     rev=c+rev;
// }
// if(rev.equals(temp)){
//     System.out.print("palindrome");
// }
// else{
//     System.out.print("Not palindrome");
// }
//    }}
////////////////////////////////////////////////////////////////////////////

// String s=sc.nextLine();
// s=s.toLowerCase();
// int vowel=0;
// int cons=0;
// for(int i=0;i<s.length();i++){
//     char c=s.charAt(i);
//     if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u'){    //count of vowel and consonant
//         vowel++;
//     }
//     else{
//         cons++;
//     }
// }
// System.out.println("The count of vowels:"+vowel);
// System.out.println("The count of consonant:"+cons);
//    }}
//////////////////////////////////////////////////////////////////////////////////////

// String s=sc.nextLine();
// int count=0;
// for(char c:s.toCharArray()){    //count of string without using length()
//    count++;
// }
// System.out.print(count);
//    }}

//////////////////////////////////////////////////////////////////////////////////////


// String s =sc.nextLine();
// int count=1;
// for(int i=0;i<s.length();i++){
// if(s.charAt(i)==' '&& s.charAt(i+1)!=' '){    //count word
//     count++;
// }
// }
    // System.out.print(count);
//    }}

////////////////////////////////////////////////////////////////////////////////////

// String s=sc.nextLine();
// Set<Character> a=new LinkedHashSet<>();
//     char[] c=s.toCharArray();
//   for(int i=0;i<c.length;i++){
//     for(int j=i+1;j<c.length;j++){        //display the duplicate element
//         if(c[i]==c[j]){
//             a.add(c[i]);
//         }
//     }
//   }
//  for(char x:a){
//     System.out.print(x+" ");
//  }

//    }}
////////////////////////////////////////////////////////////////////////////////////////

// String s=sc.nextLine();
// boolean d=true;
// for(int i=0;i<s.length();i++){
//     char[] c=s.toCharArray();
//     if(!Character.isDigit(c[i])){       //given string is digit or not
// System.out.print("not digit");
// d=false;
// break;
//     }
// }
// if(d){
//   System.out.print("digit");
// }

// }}
/////////////////////////////////////////////////////////////////////////////////

// String s=sc.nextLine();
// char[] c=s.toCharArray();
// char visited='\0';

// for(int i=0;i<c.length;i++){
//     if(c[i]!=visited){
//         int count=1;                    // frequency
//     for(int j=i+1;j<c.length;j++){
//         if(c[i]==c[j]){
//             count++;
//             c[j]=visited;
//         }}
//         System.out.println("The frequency of"+c[i]+"is"+count);
//     }
// }}}
////////////////////////////////////////////////////////////////////////////////////////

// String s=sc.nextLine();
// String s1=sc.nextLine();
// s=s.toLowerCase();
// s1=s1.toLowerCase();
// char[] c1=s.toCharArray();
// char[] c2=s1.toCharArray();           //anagram
// Arrays.sort(c1);
// Arrays.sort(c2);
// if(Arrays.equals(c1,c2)){
//     System.out.print("anagram");
// }
// else{
//      System.out.print("not anagram");
// }
//    }}
///////////////////////////////////////////////////////////////////////////

// String s=sc.nextLine();
// String[] words = s.split(" ");
// String rev="";
// for(int i=0;i<words.length-1;i++){    //reverse a word
//     rev=words+rev;
// }
// for( x:rev){
//     System.out.print(x+" ");
// }
//    }}

//////////////////////////////////////////////////////////////////////////////////////

// String s=sc.nextLine();
// char[] c=s.toCharArray();
// int i=0;
// int j=c.length-1;     //reverse first and last
// char temp=c[i];
// c[i]=c[j];
// c[j]=temp;
// System.out.print(c);
//    }}
///////////////////////////////////////////////////////////////////////////////

// String s="Naveen is my best friend";
// String[] a=s.split(" ");
// String longword=a[0];
// int longcount=a[0].length();
// for(int i=0;i<a.length;i++){
//     if(a[i].length()>longcount){
//         longcount=a[i].length();         //longest word
//         longword=a[i];

//     }

// }
// System.out.print(longword);
//    }}
///////////////////////////////////////////////////////////////////////////////////////


// String s="naveen is my bestest frnd";
// String[] a=s.split(" ");
// String min=a[0];
// int minimumcount=a[0].length();
// for(int i=0;i<a.length;i++){
//     if(a[i].length()<minimumcount){        //smallest word
//         minimumcount=a[i].length();
//         min=a[i];
//     }
// }
// System.out.print(min);
//    }}

/////////////////////////////////////////////////////////////////////////////////

// String s="naveen kumar";
// String[] a=s.split(" ");                              //first char as uppercase in string
// StringBuilder result=new StringBuilder();
// for(int i=0;i<a.length;i++){
//     if(a[i].length()>0){
// result.append(a[i].substring(0,1).toUpperCase()).append(a[i].substring(1)).append(" ");

//     }
// }
// System.out.print(result.toString().trim());
//    }}
///////////////////////////////////////////////////////////////////////////////////////////


// String s=sc.nextLine();
// char[] c=s.toCharArray();
// List<Character> result=new ArrayList<>();
// for(int i=0;i<c.length;i++){
//     if(Character.isUpperCase(c[i])){
//         result.add(Character.toLowerCase(c[i]));

//     }else{
//         result.add(Character.toUpperCase(c[i]));     //upper to lower ,lower to upper
//     }
// }
// for(char x:result){
// System.out.print(x+" ");
// }

//    }}

/////////////////////////////////////////////////////////////////////////////////////

// String s = "Hello";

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
// }
/////////////////////////////////////////

String s2="hello world";
String[] a=s2.split(" ");
for(int i=0;i<a.length;i++){
 String s=a[i];
String rev=""; 
for(int j=0;j<s.length();j++){       //reverse string without stringbuilder
    char c=s.charAt(j);
    rev=c+rev;
}
System.out.print(rev+" ");
}
	}
}





























































































































































































































































































































































