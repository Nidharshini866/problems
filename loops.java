import java.util.*;


public class loops{

    public static void main(String[] args) {
    //     Scanner sc=new Scanner(System.in);
    //     int n=100;                            //for loop print from 1 to 100
    //     for(int i=1;i<=100;i++){
    //         System.out.print(" "+i);
    //     }
    // }}

/////////////////////////////////////////////////////////////////////////

// Scanner sc=new Scanner(System.in);
// int n=50;
// for(int i=0;i<=50;i+=2){                        //even number from 1 to 50
//     System.out.print(" "+i);
// }
//     }}

//////////////////////////////////////////////////////////////////


// Scanner sc=new Scanner(System.in);
// int n=50;
// for(int i=1;i<=50;i+=2){                        //odd number from 1 to 50
//     System.out.print(" "+i);
// }
//     }}

////////////////////////////////////////////////////////////////////////

// Scanner sc=new Scanner(System.in);
// int n=sc.nextInt();
// int t=1;
// for(int row=0;row<n;row++){
//     for(int col=0;col<=n-row;col++){
// System.out.print(" ");
//     }
//      for(int col=0;col<t;col++){
// System.out.print("*");                     //pyramid star
//     }
//     System.out.println();
//     t=t+2;
// }
//     }}

/////////////////////////////////////////////////////////////////////////////////////



// Scanner sc=new Scanner(System.in);
// int n=sc.nextInt();
// int t=1;
// for(int row=0;row<n;row++){
//     for(int col=0;col<=n-row-2;col++){
// System.out.print(" ");
//     }
//      for(int col=0;col<t;col++){
// System.out.print("*");                     //diamond star
//     }
//     System.out.println();
//     t=t+2;
// }
// int r=(2*n)-3;
// for(int row=1;row<n;row++){
//     for(int col=0;col<row;col++){
// System.out.print(" ");
//     }
//      for(int col=0;col<r;col++){
// System.out.print("*");                     //diamond star
//     }
//     System.out.println();
//     r=r-2;
// }
//     }}

///////////////////////////////////////////////////////////////////////////////

// Scanner sc=new Scanner(System.in);
// int n=sc.nextInt();
// for(int row=0;row<n;row++){
//     for(int col=0;col<=row;col++){           //right angled triangle
//         System.out.print("*");
//     }
//         System.out.println();
// }
//     }}

///////////////////////////////////////////////////////////////////////////

// Scanner sc=new Scanner(System.in);
// int n=sc.nextInt();
// int rev=0;
// while(n>0){
//     int digit=n%10;            //reverse a number
//     rev=(rev*10)+digit;
//     n=n/10;
// }
// System./out.print(rev);
//     }}

/////////////////////////////////////////////////////////////////

// Scanner sc=new Scanner(System.in);
// int n=sc.nextInt();
// int a=0;
// int b=1;                               //fibonacci series
// for(int i=0;i<=n;i++){
//     System.out.print(a +" ");
//     int temp=a+b;
//     a=b;
//     b=temp;
// }
//     }}

////////////////////////////////////////////////////////////////////////


// Scanner sc=new Scanner(System.in);
// int n=sc.nextInt();
// int rev=0;
// int original=n;
// while(n>0){
//     int digit=n%10;            //palindrome or not
//     rev=(rev*10)+digit;
//     n=n/10;
// }
// if(rev==original){
//     System.out.print("palindrome");
// }
// else{
//     System.out.print("not palindrome");
// }
//     }}

/////////////////////////////////////////////////////////////////////////////




// Scanner sc=new Scanner(System.in);
// int n=sc.nextInt();
// int sum=0;
// while(n>0){
//     int digit=n%10;            //sum of the digit
//     sum=sum+digit;
//     n=n/10;
// }
// System.out.print(sum);
//     }}

/////////////////////////////////////////


// Scanner sc=new Scanner(System.in);
// int n=sc.nextInt();
// int fact=1;
// for(int i=1;i<=n;i++){
//     fact=fact*i;          //factorial
// }
// System.out.print(fact);
//     }}

///////////////////////////////////////////////////////


// Scanner sc=new Scanner(System.in);
// int n=sc.nextInt();
// int product=1;
// while(n>0){
//     int digit=n%10;            //product of the digit
//     product=product*digit;
//     n=n/10;
// }
// System.out.print(product);
//     }}
/////////////////////////////////////////////////////////////

// Scanner sc=new Scanner(System.in);
// int n=sc.nextInt();
// int count=0;
// while(n>0){
// n=n/10;            //count of the digit
// count++;
// }
// System.out.println(count);
//     }}

/////////////////////////////////////////////////////////////////////////

// Scanner sc=new Scanner(System.in);
// int n=sc.nextInt();
// int sum=0;
// for(int i=0;i<=n;i++){         //sum of natural number
//    sum +=i; 
// }
// System.out.print(sum);
//     }}

//////////////////////////////////////////////////////////

// Scanner sc=new Scanner(System.in);
// int n=sc.nextInt();
// int sum=0;
// for(int i=0;i<=n;i++){ 
//     if(i%2==0){        //sum of even natural number
//    sum +=i; 
//     }
// }
// System.out.print(sum);
//     }}

////////////////////////////////////////////////////////

// Scanner sc=new Scanner(System.in);
// int n=sc.nextInt();
// int sum=0;
// for(int i=0;i<=n;i++){ 
//     if(i%2!=0){        //sum of odd natural number
//    sum +=i; 
//     }
// }
// System.out.print(sum);
//     }}

////////////////////////////////////////////////////////////////////////////////


// Scanner sc=new Scanner(System.in);
// int n=sc.nextInt();
// int s=0;
// int original=n;
// while(n>0){
//     int digit=n%10;            //Armstrong
//     s=s+(digit*digit*digit);
//     n=n/10;
// }
// if(s==original){
//     System.out.print("Armstrong");
// }
// else{
//     System.out.print("not armstrong");
// }
//     }}















