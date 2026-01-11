import java.util.*;
public class basicarray {
  
        public static void main(String[] args){
            Scanner sc=new Scanner(System.in);
    //         int n=sc.nextInt();
    //         int[] a=new int[n];
    //         for(int i=0;i<a.length-1;i++){  //largest element in array
    //          a[i]=sc.nextInt();
    //         }
    //         int max=a[0];
    //         for(int i=0;i<n;i++){
    //             if(a[i]>max){
    //                 max=a[i];
    //             }
    //         }
    //         System.out.print(max);
    //     }
    // }
////////////////////////////////////////////////////////////////////////////////

// int n=sc.nextInt();
// int[] a=new int[n];
// for(int i=0;i<n;i++){
//     a[i]=sc.nextInt();               //smallest number
// }
// int min=a[0];
// for(int i=0;i<a.length;i++){
//     if(a[i]<min){
//         min=a[i];
//     }
// }
// System.out.print(min);
//         }}

/////////////////////////////////////////////////////////////////////////////////////

// int n=sc.nextInt();
// int[] a=new int[n];
// for(int i=0;i<n;i++){
//     a[i]=sc.nextInt();
// }
// int firstlargest=a[0];
// int secondlargest=a[1];
// if(a[0]>a[1]){
//     firstlargest=a[0];
//     secondlargest=a[1];
// }
// else{
//     firstlargest=a[1];
//     secondlargest=a[0];                     //second largest
// }
// for(int i=2;i<a.length;i++){
//     if(a[i]>firstlargest){
//        secondlargest =firstlargest;
//        firstlargest=a[i];
//     }
//     else{
//         secondlargest =a[i];
//     }
// }
// System.out.print(secondlargest);
//         }}
//////////////////////////////////////////////////////////////////////////////////

// int n=sc.nextInt();
// int[] a=new int[n];
// for(int i=0;i<n;i++){
//     a[i]=sc.nextInt();
// }
// int firstmin=a[0];
// int secondmin=a[1];
// if(a[0]<a[1]){
//     firstmin=a[0];
//     secondmin=a[1];
// }
// else{
//     firstmin=a[1];
//     secondmin=a[0];                     //second min
// }
// for(int i=2;i<a.length;i++){
//     if(a[i]<firstmin){
//        secondmin =firstmin;
//        firstmin=a[i];
//     }
//     else{
//         secondmin =a[i];
//     }
// }
// System.out.print(secondmin);
//         }}

//////////////////////////////////////////////////////////////////////////////////////

// int n=sc.nextInt();
// int[] a=new int[n];                    //sum of array
// for(int i=0;i<n;i++){
//     a[i]=sc.nextInt();
// }
// int sum=0;
// for(int i=0;i<a.length;i++){
//     sum=sum+a[i];
// }
// System.out.print(sum);
//         }}
///////////////////////////////////////////////////////////////////////////////////


// int n=sc.nextInt();
// int[] a=new int[n];                    //Average
// for(int i=0;i<n;i++){
//     a[i]=sc.nextInt();
// }
// int elements=a.length;
// int average;
// int sum=0;
// int temp=n;

// for(int i=0;i<a.length;i++){
//     sum=sum+a[i];
// }
// average=sum/elements;
// System.out.print(average);
//         }}
//////////////////////////////////////////////////////////////////////////////////////

// int n=sc.nextInt();
// int[] a=new int[n];
// for(int i=0;i<n;i++){
//     a[i]=sc.nextInt();
// }
// int i=0;
// int j=a.length-1;
// while(j>i){                            //reverse a number
//     int temp=a[i];
//     a[i]=a[j];
//     a[j]=temp;
//     i++;
//     j--;
// }
// for(int x:a){
//     System.out.print(x+" ");
// }
//         }}
////////////////////////////////////////////////////////////////////////////////

// int n=sc.nextInt();
// int[] a=new int[n];
// List<Integer> store=new ArrayList<>();
// for(int i=0;i<n;i++){
//     a[i]=sc.nextInt();
// }
// for(int i=0;i<a.length;i++){              //left rotation
//     store.add(a[i]);
// }
// int k=1;
// Collections.rotate(store,k);
// for(int x:store){
//     System.out.print(x+" ");
// }
//         }}

//////////////////////////////////////////////////////////////////////////////


// int n=sc.nextInt();
// int[] a=new int[n];
// List<Integer> store=new ArrayList<>();
// for(int i=0;i<n;i++){
//     a[i]=sc.nextInt();
// }
// for(int i=0;i<a.length;i++){              //right rotation
//     store.add(a[i]);
// }
// int k=1;
// Collections.rotate(store,-k);
// for(int x:store){
//     System.out.print(x+" ");
// }
//         }}

////////////////////////////////////////////////////////////////////////////////////

// int n=sc.nextInt();
// ArrayList<Integer> b=new ArrayList<>();
// int[] a=new int[n];
// for(int i=0;i<n;i++){
//     a[i]=sc.nextInt();
// }
// for(int i=0;i<a.length;i++){                  //duplicate elements
//     if(!b.contains(a[i])){
//         b.add(a[i]);
//     }
// }
// for(int x:b){
//     System.out.print(x+" ");
// }}}
///////////////////////////////////////////////////////////////////////////////////

// int n=sc.nextInt();
// int[] a=new int[n];
// for(int i=0;i<n;i++){
//     a[i]=sc.nextInt();
// }
// int visited=-1;

// for(int i=0;i<a.length;i++){
//     int count=1;
//     if(a[i]!=-1){
//     for(int j=i+1;j<a.length;j++){
//       if(a[i]==a[j]){
//         count++;
//         a[j]=visited;
//       }  
//     }
// System.out.println("The count of"+a[i]+"is"+count);
//     }
// }
//     }
// }
/////////////////////////////////////////////////////////////////////////////

// int n=sc.nextInt();
// int[] a=new int[n];
// for(int i=0;i<n;i++){
//     a[i]=sc.nextInt();                   //sorting in acending
// }
// for(int i=0;i<a.length;i++){
//     for(int j=i+1;j<a.length;j++){
//         if(a[i]>a[j]){
//             int temp=a[i];
//             a[i]=a[j];
//             a[j]=temp;
//         }
//     }
// }
// for(int x:a){
//     System.out.print(x+" ");
// }}}
//////////////////////////////////////////////////////////////////////////////////

// int n=sc.nextInt();
// int[] a=new int[n];
// for(int i=0;i<n;i++){
//     a[i]=sc.nextInt();                   //sorting in decending order
// }
// for(int i=0;i<a.length;i++){
//     for(int j=i+1;j<a.length;j++){
//         if(a[i]>a[j]){
//             int temp=a[i];
//             a[i]=a[j];
//             a[j]=temp;
//         }
//     }
// }
// int i=0;
// int j=a.length-1;
// while(j>i){
//       int temp1=a[i];
//             a[i]=a[j];
//             a[j]=temp1;
//             i++;
//             j--;
// }
// for(int x:a){
//     System.out.print(x+" ");
// }}}
/////////////////////////////////////////////////////////////////////////////////////

// int n=sc.nextInt();
// int[] a=new int[n];                 //count of odd and even count
// for(int i=0;i<n;i++){
//     a[i]=sc.nextInt();
// }
// int even=0;
// int odd=0;
// for(int i=0;i<a.length;i++){
//     if(a[i]%2==0){
//         even++;
//     }
//     else{
//         odd++;
//     }
// }
// System.out.println("Even count is"+even);

// System.out.println("Odd count is"+odd);
//         }}
////////////////////////////////////////////////////////////////////////////////////

// int n=sc.nextInt();
// int[] a=new int[n];
// int[] b=new int[n];
// for(int i=0;i<n;i++){           //copy array
//     a[i]=sc.nextInt();
// }
// for(int i=0;i<a.length;i++){
//    b[i]=a[i];
// }
// for(int x:b){
//     System.out.print(x+" ");
// }}}
//////////////////////////////////////////////////////////////////////////////////



// int[] a={1,2,3,4,5};
// int[] b={6,7,8,9,10};
// int c=a.length+b.length;
// int[] d=new int[c];
// for(int i=0;i<a.length;i++){
//     d[i]=a[i];
// }
// for(int i=0;i<b.length;i++){
//     d[a.length+i]=b[i];
// }
// for(int x:d){
//     System.out.print(x+" ");
// }

// }}
////////////////////////////////////////////////////////////////////////////////////

int n={1,2,3,4,5,6};





































































































































