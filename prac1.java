import java.util.*;
public class prac1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
//         String s=sc.nextLine();
//         for(char c:s.toCharArray()){     //1
// System.out.println(c);
//         }
//         }
//     }
/////////////////////////////////////////////////////////////////////////

// String s=sc.nextLine();
// String rev="";
// for(int i=0;i<s.length();i++){ //2
//     char c=s.charAt(i);
//   rev=c+rev;

// }
// System.out.print(rev);
//     }}
////////////////////////////////////////////////////////////////////////////

// String s=sc.nextLine();
// int countvowel=0;
// int countconst=0;
// String s1=s.toLowerCase();
// for(int i=0;i<s1.length();i++){         //3
// char c=s1.charAt(i);
// if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u'){
// countvowel++;
// }
// else{
//     countconst++;
// }

// }
// System.out.print(countvowel);
// System.out.print(countconst);
//     }}
//////////////////////////////////////////////////////////////////////////


// String s=sc.nextLine();
// String s1=s.replaceAll(" ","");      //4
// System.out.print(s1);
//     }}
//////////////////////////////////////////////////////////////////////

// String s=sc.nextLine();
// int count=0;
// for(char c:s.toCharArray()){           //5
//     count++;
// }
// System.out.print(count);
//     }}
//////////////////////////////////////////////////////////////////////////
  
// String s=sc.nextLine();
// String[] s1=s.split(" ");
// int count=0;
// for(int i=0;i<s1.length;i++){          //6
//     count++;
// }
// System.out.print(count);
//     }}
/////////////////////////////////////////////////////////////////
// String s=sc.nextLine();
// char[] c=s.toCharArray();
// char visited=' ';
// for(int i=0;i<c.length;i++){
//     int count=1;
//     if(c[i]!=visited)
//    {
//     for(int j=i+1;j<c.length;j++){    //7
//         if(c[i]==c[j]){
//            count++;
//          c[j]=visited;
//         }
//         }
//     }
//    if(c[i]!=visited){
//     System.out.println("the count of"+c[i]+"is"+count);}
// }
//     }}
////////////////////////////////////////////////////////////////////////////////

// String s=sc.nextLine();
// ArrayList<Character> a = new ArrayList<>();
// for(int i=0;i<s.length();i++){
// char c=s.charAt(i);
// if(!a.contains(c)){
// a.add(c);
// }
// }
// String res="";
// for(char d:a){
// res=res+d;
// }
// System.out.print(res);
//     }}

/////////////////////////////////////////////////////////////

// String s="BaNAna";
// String ch="";
// for(int i=0;i<s.length();i++){
// char c=s.charAt(i);
// if(c>='a'&& c<='z'){
// ch=ch+(char)(c-32);
// }
// else if(c>='A'&& c<='Z'){
//     ch=ch+(char)(c+32);
// }
// else{
//     ch=ch+c;
// }
// }
// System.out.print(ch);
//     }}
////////////////////////////////////////////////////////////////////////

// String s1=sc.nextLine();
// String s2=sc.nextLine();
// String l1=s1.toLowerCase();
// String l2=s2.toLowerCase();
// char[] d1=l1.toCharArray();
// char[] d2=l2.toCharArray();
// boolean d=true;
// Arrays.sort(d1);
// Arrays.sort(d2);
// for(int i=0;i<d1.length;i++){
//     if(d1[i]!=d2[i]){
// d=false;
// break;
//     }
// }
// if(d){
//     System.out.print("anagram");
// }
// else{
//      System.out.print("not anagram");
// }
//     }
// }
///////////////////////////////////////////////////////////////////////

// String s=sc.nextLine();
// ArrayList<Character> a=new ArrayList<>();
// char[] a1=s.toCharArray();
// char visited='\0';
//     for(int i=0;i<a1.length;i++){
//     int count=1;
//       if(a1[i] != visited)
//       {
//     for(int j=i+1;j<a1.length;j++)
//     {
//         if(a1[i]==a1[j])
//         {
//             count++;
//             a1[j]=visited;          //first non repeating character
//         }
//     }
    
//     if (count == 1) {
//       a.add(a1[i]);   
//     }
//     }

//     }

//         System.out.print(a.get(0));
    
  
//     }}
///////////////////////////////////////////////////////////////////////////////////////////

// String s=sc.nextLine();
// boolean d=true;
// for(int i=0;i<s.length();i++){
//     char c=s.charAt(i);
//     if(!Character.isDigit(c)){
// d=false;
// break;
//     }
// }
// if(d){
//     System.out.print("digit");
// }
// else{
//     System.out.print("not digit");
// }
//     }}
//////////////////////////////////////////////////////////////////////////

// String s=sc.nextLine();
// String[] s1=s.split(" ");
// String temp="";
// for(String d:s1){
//     String rev="";
// for(int i=0;i<d.length();i++){
//     char c=d.charAt(i);
// rev=c+rev;
// }
// temp=temp+rev;
// }
// System.out.print(temp);

//     }}
///////////////////////////////////////////////////////////////////////////

// String s=sc.nextLine();
// String[] s1=s.split(" ");
// String longword="";
// String shortword="";
// int longcount=0;
// int shortcount=Integer.MAX_VALUE;
// if(s1[0].length()>s1[1].length()){
//     shortword = s1[1];
//      longword = s1[0];
//     longcount=s1[0].length();
//     shortcount=s1[1].length();
// }
// else{
//     if(s1[0].length()<s1[1].length()){
//           shortword = s1[0];
//      longword = s1[1];
//     longcount=s1[1].length();
//     shortcount=s1[0].length();
// }}
// for(int i=2;i<s1.length;i++){
//     if(s1[i].length()>longcount){
// longcount=s1[i].length();
// longword=s1[i];
//     }
//     if(s1[i].length()<shortcount){
// shortcount=s1[i].length();
// shortword=s1[i];
//     }
    
// }
// System.out.println(shortword+" "+shortcount);
// System.out.println();
// System.out.println(longword+" "+longcount);
// }
// }
//////////////////////////////////////////////////////////////////////

////////////////////looooooooooooooooooooooopppppppppppp/////////////////

// int n=100;
// for(int i=1;i<=100;i++){
// System.out.print(i+" ");
// }
//     }}
//////////////////////////////////////////////////////////////

// int n=100;
// for(int i=1;i<=100;i++){
//     if(i%2==0){
// System.out.print(i+" ");
//     }
// }
//     }}
/////////////////////////////////////////////////////////////////////

// int n=100;
// for(int i=1;i<=100;i++){
//     if(i%2!=0){
// System.out.print(i+" ");
//     }
// }
//     }}
//////////////////////////////////////////////////////////////////////////

// int n=3;
// for(int i=1;i<=10;i++){
//     System.out.println(+n+" * "+i+" = "+(n*i));
// }
//     }}
/////////////////////////////////////////////////////////

// int n=10;
// int sum=0;
// for(int i=0;i<=n;i++){
//     sum=sum+i;
// }
// System.out.print(sum);
//     }}
//////////////////////////////////////////////////////////////

// int n=10;
// int sum=0;
// for(int i=1;i<=10;i++){
//     if(i%2==0){
//         sum=sum+i;
//     }
// }
// System.out.print(sum);
//     }}
///////////////////////////////////////////////////////////////

// int n=10;
// int sum=0;
// for(int i=1;i<=10;i++){
//     if(i%2!=0){
//         sum=sum+i;
//     }
// }
// System.out.print(sum);
//     }}
////////////////////////////////////////////////////////////////

// int n=5;
// int fact=1;
// for(int i=1;i<=n;i++){
//     fact=fact*i;
// }
// System.out.print(fact);
//     }}
///////////////////////////////////////////////////////////////

// int n=10;
// int a=0;
// int b=1;
// for(int i=0;i<n;i++){
//     if(a<=n){
//  System.out.print(a+" ");
//     int temp=a+b;
//     a=b;
//     b=temp;
//     }
   
// }
//     }}

////////////////////////////////////////////////////////////////////////

// int n=23465;
// int count=0;
// int temp=n;
// while(temp!=0){
//  temp=temp/10;
//   count++;
 
// }
// System.out.print(count);

//     }}
//////////////////////////////////////////////////////////////////////////////

// int n=54321;
// int temp=n;
// int rev=0;
// while(temp!=0){
//     int digit=temp%10;
//     rev=(rev*10)+digit;
//     temp=temp/10;
// }
// System.out.print(rev);
//     }}
///////////////////////////////////////////////////////////////////////

// int n=111;
// int temp=n;
// int rev=0;
// while(temp!=0){
//     int digit=temp%10;
//     rev=(rev*10)+digit;
//     temp=temp/10;
// }
// if(n==rev){
//     System.out.print("palindrome");
// }
// else{
//     System.out.print("not palindrome");
// }
//     }}
///////////////////////////////////////////////////////////////////////

// int n=370;
// int temp=n;
// int temp1=n;
// int rev=0;
// int count=0;
// while(temp!=0){
//     temp=temp/10;
//     count++;
// }
// while(temp1!=0){
//     int digit=temp1%10;
//     rev+=Math.pow(digit,count);
//     temp1=temp1/10;
// }
// if(rev==n){
//     System.out.print("Armstrong");
// }
// else{
//         System.out.print("Not Armstrong");
// }
//     }}
////////////////////////////////////////////////////////////////////

// int n=370;
// int temp=n;
// int sum=0;

// while(temp!=0){
//     int digit=temp%10;
//    sum=sum+digit;
//     temp=temp/10;
// }

//     System.out.print(sum);

//     }}
/////////////////////////////////////////////////////////////////////

// int n=370;
// int temp=n;
// int prod=1;

// while(temp!=0){
//     int digit=temp%10;
//    prod=prod*digit;
//     temp=temp/10;
// }

//     System.out.print(prod);

//     }}
////////////////////////////////////////////////////////////////////////

// int start=1;
// int end=100;
// for(int n=start;n<=end;n++){
// boolean isprime=true;
//     if(n==2){
//         isprime=true;
//     }
//     else if(n<=1){
//         isprime=false;
//     }
//     else if(n%2==0){
//         isprime=false;
//     }else{
//         for(int i=3;i*i<=n;i+=2){
//             if(n%i==0){
//                isprime=false;
//                break;  
//             }
//         }
//     }
//     if(isprime){
//      System.out.print(n+" ");
//     }
       

//     }
// }}
////////////////////////////////////////////////////////////////////////////











































