import java.util.*;
public class subarrayprac {
    public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);  
    //  int[] arr={1,2,3,4};
    //  for(int i=0;i<arr.length;i++){
    //     for(int j=i;j<arr.length;j++){
    //         for(int k=i;k<=j;k++){
    //             System.out.print(arr[k]+" ");   //print all subarrays
    //         }
    //         System.out.println();
    //     }
    //  }
    // }}
/////////////////////////////////////////////////////////////////
//count sub array
// int[] arr={1,2,3,4};
// int count=0;
// for(int i=0;i<arr.length;i++){
//     for(int j=i;j<arr.length;j++){
//         count++;
//     }
// }
// System.out.print(count);
//     }}
///////////////////////////////////////////////////////////////////
//min sum of sub array

// int[] arr={1,2,3,4};
// int min=Integer.MAX_VALUE;
// for(int i=0;i<arr.length;i++){
    
//     for(int j=i;j<arr.length;j++){
//         int sum=0;
//         for(int k=i;k<=j;k++){
//             sum=sum+arr[k];
//         }
//         if(sum<min){
// min=sum;
//     }
//     }
    
// }
// System.out.print(min);
//     }}

////////////////////////////////////////////////////////////////////////////////
//total sum of sub array
// int[] arr={1,2,3,4};
//  int sum=0;
// for(int i=0;i<arr.length;i++){
//     for(int j=i;j<arr.length;j++){
//         for(int k=i;k<=j;k++){
//             sum=sum+arr[k];
//         }
//     }
// }
// System.out.print(sum);
//     }}
///////////////////////////////////////////////////////////////////
//max sum of sub array
// int[] arr={1,2,3,4};
// int max=Integer.MIN_VALUE;
// for(int i=0;i<arr.length;i++){
//     for(int j=i;j<arr.length;j++){
//         int sum=0;
// for(int k=i;k<=j;k++){
// sum=sum+arr[k];
// }
// if(sum>max){
//     max=sum;
// }

//     }
// }
// System.out.print(max);
//     }}
////////////////////////////////////////////////////////////////////////

//  int[] arr = {1,3,5,2,8,1};
//  int k=3;
//  int sw=0;
//  for(int i=0;i<k;i++){      //Subarray with average (size K)
//     sw=sw+arr[i];
//  }
//  int sw2=sw;
//  int count=1;
//  for(int i=k;i<arr.length;i++){
//     sw=sw+arr[i]-arr[i-k];
//     sw2+=sw;
//      count++;
//  }
//  int av=sw2/count;
//  System.out.print(av);

//     }}

///////////////////////////////////////////////////

// int[] arr = {1,3,5,2,8,1,2};
// int k=3;
// int sw=0;
// for(int i=0;i<k;i++){
// sw=sw+arr[i];
// }
// int sw2=sw;
// for(int i=k;i<arr.length;i++){  //max of sub array (size k)
//     sw=sw+arr[i]-arr[i-k];
    
//     if(sw>sw2){
//     sw2=sw;
// }
// }

// System.out.print(sw2);
//     }}
//////////////////////////////////////////////////////////////////////////

//  int[] arr = {1, 2, 1, 3, 4, 2, 3};
//  int k=3;

//  for(int i=0;i<=arr.length-k;i++){  //count the distinct element (size k)
// Set<Integer> a=new HashSet<>();
// int end=Math.min(i+k,arr.length);
// for(int j=i;j<end;j++){
// a.add(arr[j]);
// }
// System.out.print(a.size()+" ");
//  }
//     }}

/////////////////////////////////////////////////////////////////////////

// int[] arr={1,2,1,3,4,2,3};
// int k=3;
// for(int i=0;i<=arr.length-k;i++){
//     int end=Math.min(i+k,arr.length);    //  //Find maximum/minimum element of all subarrays of size k.
//     int max=arr[i];
//     for(int j=i;j<end;j++){
// if(arr[j]>max){
//     max=arr[j];
// }

//     }
//     System.out.print(max);
// }}
// }
///////////////////////////////////////////////////////////////////

// String s="bbcabcab";
// int left=0;
// String longest="";
// HashSet<Character> set = new HashSet<>();
// for(int right=0;right<s.length();right++){
// char c=s.charAt(right);
// while(set.contains(c)){
//   set.remove(s.charAt(left));
//   left++;
// }
// set.add(c);
// if(right-left+1>longest.length()){
//   longest=s.substring(left,right+1);
// }
// }
// System.out.print(longest);
//     }}
/////////////////////////////////////////////////////////////////////

// String s="bbcabcab";
// Set<Character> set = new LinkedHashSet<>();
// for(char ch:s.toCharArray())
// {
//   set.add(ch);
// }
// System.out.println(set.toString);
//     }}

///////////////////////////////////////////////////////////////////

String s="abcd";
String s1="bcd";
int k=s1.length();
boolean flag=false;
for(int i=0;i<s.length();i++){
  int end=Math.min(i+k,s.length());
  for(int j=0;j<end;j++)
  {
    String str=s.substring(j,end);
   if(str.equals(s1))
   {
         flag=true;
         break;
   }
  // System.out.println(str);
   
  }
}
  if(flag)
  {
    System.out.print("Yes");
  }
  else
    System.out.print("No");
  

}
}





























