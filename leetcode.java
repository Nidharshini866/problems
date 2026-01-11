import java.util.*;
public class leetcode {
   public static void main(String[] args){  //consecutive three odd numbers
    Scanner sc=new Scanner(System.in);
//  int[] arr = {2,6,4,1};
//  boolean d=false;
//  for(int i=1;i<arr.length;i++){
//     if(arr[i-1]%2!=0 && arr[i]%2!=0 && arr[i+1]%2!=0){
//         d=true;
//         break;
//     }
//  }
//  if(d){
//     System.out.print("True");
//  }
//  else{
//     System.out.print("false");
//  }
//    } 
// }
//////////////////////////////////////////////////////////////////////////////////

// int[] arr = {4,4,4,9,2,4};
// int visited=-1;
// int max=Integer.MIN_VALUE;
// int maxval=0;
// for(int i=0;i<arr.length;i++){       
//     int count=1;
//     if(arr[i]!=visited){
//     for(int j=i+1;j<arr.length;j++){
// if(arr[i]==arr[j]){
//     count++;
//     arr[j]=visited;
// }
// if(arr[i]%2==0 && count>max){
// max=count;
// maxval=arr[i];
// }
// }
//     }   
// }
// System.out.println(maxval);

//    }}
////////////////////////////////////////////////////////////////////

// int[] arr={2,7,11,15};
// int target=9;
// int count=0;
// boolean d=false;
// int index=0;
// int index2=0;
// for(int i=0;i<arr.length;i++){
//     for(int j=i+1;j<arr.length;j++){   //two sum
//     if(arr[i]+arr[j]==target){
// index=arr[i];
// index2=arr[j];
// d=true;
// break;
//     }
// }
// }
// if(d){
//     System.out.print(index+" "+index2);
// }

//    }}
///////////////////////////////////////////////////////////////////////////

// String[] arr={"flower","floor","flow"};
// String a=arr[0];
// for(int i=1;i<arr.length;i++){
//     while(!arr[i].startsWith(a)){      //common prefix
// a=a.substring(0,a.length()-1);
//     }
//     if(a.isEmpty()){
//         break;
//     }
// }
// System.out.print(a);
//    }}

////////////////////////////////////////////////////////////////////////////

// int[] arr = {1, 2, 3, 4};
// int visited = -1;
// ArrayList<Integer> a = new ArrayList<>();
// ArrayList<Integer> frq = new ArrayList<>();

// // copy values
// for (int i = 0; i < arr.length; i++) {
//     a.add(arr[i]);
// }

// // find frequencies (your logic)
// for (int i = 0; i < arr.length; i++) {
//     int count = 1;

//     if (arr[i] != visited) {
//         for (int j = i + 1; j < arr.length; j++) {
//             if (arr[i] == arr[j]) {
//                 count++;
//                 arr[j] = visited;   // mark visited
//             }
//         }
//         frq.add(count);
//     }
// }

// int maxlen = 0;

// // IMPORTANT: use 'a' list, not arr[] (arr is corrupted by visited)
// for (int i = 0; i < a.size(); i++) {

//     int x = a.get(i);    // value

//     // check if x+1 exists
//     if (a.contains(x + 1)) {        //hilariors elementttt

//         // find index of (x + 1)
//         int idx = a.indexOf(x + 1);

//         // add frequencies of x and x+1
//         int t = frq.get(i) + frq.get(idx);

//         if (t > maxlen) {
//             maxlen = t;
//         }
//     }
// }

// System.out.print(maxlen);
///////////////////////////////////////////////////////////////////////////////

// int[] a={1,2,3,1}; //peek element
// int max=a[0];
// int idx=0;
// for(int i=0;i<a.length;i++){
// if(a[i]>max){
//     max=a[i];
//     idx=i;
// }
// }
// System.out.print(idx);
//    }}
///////////////////////////////////////////////////////////////////////////
// ArrayList<Integer> a=new ArrayList<>();
// int[] arr={1,2,3,4,5,6,7};
// for(int i=0;i<arr.length;i++){   //right rotate
//     a.add(arr[i]);
// }
// int k=3;
// Collections.rotate(a,k);
// for(int x:a){
//     System.out.print(x);
// }

//    }}












































































