import java.util.*;
public class prac11 {
    public static void main(String[] args){
//         int[] arr={1,3,5,4,9,20,90,100,23,46,57};
// Arrays.sort(arr);
// System.out.print(arr[arr.length-1]);
//     }
// }


//or

//  int[] arr={1,3,5,4,9,20,90,100,23,46,57};
//  int max=arr[0];
//  for(int i=0;i<arr.length;i++){
//     if(arr[i]>max){
//         max=arr[i];
//     }
//  }
//  System.out.print(max);
//     }}
///////////////////////////////////////////////////////////////////

//         int[] arr={1,3,5,4,9,20,90,100,23,46,57};
// Arrays.sort(arr);
// System.out.print(arr[0]);
//     }
// }

//or

//  int[] arr={1,3,5,4,9,20,90,100,23,46,57};
//  int min=Integer.MAX_VALUE;
//  for(int i=0;i<arr.length;i++){
//     if(arr[i]<min){
//         min=arr[i];
//     }
//  }
//  System.out.print(min);
//     }}
//////////////////////////////////////////////////////////////////


// int[] arr = {5, 10, 3, 7, 2};
// int sum=0;
// for(int i=0;i<arr.length;i++){
//     sum=sum+arr[i];
// }
// System.out.print(sum);
//     }}
///////////////////////////////////////////////////////////


// int[] arr = {12, 7, 5, 20, 9};

// int sum=0;
// for(int i=0;i<arr.length;i++){
//     sum=sum+arr[i];
// }
// int av=sum/arr.length;
// System.out.print(av);
//     }}
/////////////////////////////////////////////////////////

// int[] arr = {4, 8, 1, 9, 3};
// for(int i=arr.length-1;i>=0;i--){
//     System.out.print(arr[i]+" ");
// }
//     }}
///////////////////////////////////////////////////////////

// int[] original = {6, 2, 9, 4, 1};
// int[] arr=new int[original.length];
// for(int i=0;i<original.length;i++){
//     arr[i]=original[i];
// }
// for(int x:arr){
// System.out.print(x+" ");
// }
//     }}
//////////////////////////////////////////////////////////////

// int[] arr = {4, 7, 12, 9, 18, 3};
// int oc=0;
// int ec=0;
// for(int i=0;i<arr.length;i++){
//     if(arr[i]%2==0){
//         ec++;
//     }
//     else{
//         oc++;
//     }
// }
// System.out.println("even count is: "+ec);
// System.out.println("odd count is: "+oc);
//     }
// }
//////////////////////////////////////////////////////////////////////////////////////////

// int[] arr = {14, 3, 3, 7, 21, 5};
// int min1=arr[0];
// int min2=arr[1];
// if(min1>min2){
// min1=arr[1];
// min2=arr[0];
// }
// for(int i=2;i<arr.length;i++){
//     if(arr[i]<min1){
//         min2=min1;
//         min1=arr[i];
//     }
//     else if(arr[i]<min2 && arr[i]!=min1){
//         min2=arr[i];
//     }
// }
// System.out.print(min2);

//     }}
////////////////////////////////////////////////////////////////

// int[] arr = {14, 3, 3, 7, 21, 5};
// int max1=arr[0];
// int max2=arr[1];
// if(max1<max2){
// max1=arr[1];
// max2=arr[0];
// }
// for(int i=2;i<arr.length;i++){
//     if(arr[i]>max1){
//         max2=max1;
//         max1=arr[i];
//     }
//     else if(arr[i]>max2 && arr[i]!=max1){
//         max2=arr[i];
//     }
// }
// System.out.print(max2);

//     }}
//////////////////////////////////////////////////////////

//10,11,12,13,14,15skipped

// int[] o1 = {6, 2, 9, 4, 1};
// int[] o2 = {7, 6, 10, 98, 12};
// int[] arr=new int[o1.length+o2.length];
// for(int i=0;i<o1.length;i++){
//     arr[i]=o1[i];
// }
// for(int i=0;i<o2.length;i++){
//     arr[o2.length+i]=o2[i];
// }
// for(int x:arr){
// System.out.print(x+" ");
// }
//     }}
//////////////////////////////////////////////////////////////

// int[] a1 = {4, 8, 6, 3, 9, 2};
// int[] a2 = {7, 2, 5, 6, 1, 9};
// ArrayList<Integer> arr=new ArrayList<>();
// for(int i=0;i<a1.length;i++){
//    for(int j=0;j<a2.length;j++){
//     if(a1[i]==a2[j]){
//         arr.add(a1[i]);
//     }
//    }
// }
// for(int x:arr){
//     System.out.print(x+" ");
// }
//     }}
///////////////////////////////////////////////////////////////////////////

// int[] arr = {1, 2, 3, 4, 5};
// ArrayList<Integer> a=new ArrayList<>();
// for(int i=0;i<arr.length;i++){
//    a.add(arr[i]);
//    }
//    int k=3;
//    Collections.rotate(a,-k);
//    for(int i=0;i<a.size();i++){
//     System.out.print(a.get(i));
//    }
//     }}

/////////////////////////////////////////////////////////////////////////







































