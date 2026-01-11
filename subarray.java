// public class subarray {
//    public static void main(String[] args){
//    int[] arr = { 1,2,3,4 };
//    int c=arr[0];
//    int m=arr[0];
//    for(int i=1;i<arr.length;i++){     //max sum of sub array
//     c=Math.max(arr[i],c+arr[i]);
//     m=Math.max(c,m);
//    }
//    System.out.print(m);


//    } 
// }
//////////////////////////////////////////////////////////////////////////////////////

// public class subarray {
//    public static void main(String[] args){    //sliding window
//    int[] arr = {1,3,5,2,8,1};
//    int sw=0;
//    int max=0;
//    int k=3;
//    for(int i=0;i<k;i++){
//     sw+=arr[i];
//    }
//    max=sw;
//    for(int i=k;i<arr.length;i++){
//      sw+=arr[i]-arr[i-k];
//      if(sw>max){
//     max=sw;
//    }
//    }
   
//    System.out.print(max);
//    }}                                
///////////////////////////////////////////////////////////////////////////////////////

//print all subarray

// public class subarray {
//     public static void main(String[] args){ 
//       int[] n={1,2,3,4};
//       for(int i=0;i<n.length;i++){
//         for(int j=i;j<n.length;j++){
//        for(int k=i;k<=j;k++){
//         System.out.print(n[k]+" ");
//        }
//        System.out.println();
//         }
//       }
//     }}

////////////////////////////////////////////////////////////////////////////////////

//count total subarray

// public class subarray {
//     public static void main(String[] args){ 
// int[] arr={1,2,3,4};
// int n=arr.length;
// int total=n*(n+1)/2;
// System.out.print(total);

//     }}
////////////////////////////////////////////////////////////////////////////////////////

// public class subarray {
//     public static void main(String[] args){    //min sum of sub array
// int[] arr={1,2,3,4};
// int n=arr.length;
//     int min=Integer.MAX_VALUE;
// for(int i=0;i<n;i++){
//   for(int j=i;j<n;j++){                    
//      int sum=0;
//     for(int k=i;k<=j;k++){
//       sum=sum+arr[k];
//     }
//     if(sum<min){
//         min=sum;
//       }
    
//   }
// }
//   System.out.println(min);


//     }}
///////////////////////////////////////////////////////////////////////////////////
// public class subarray {
//     public static void main(String[] args){    //total sum of all sub array
// int[] arr={1,2,3,4};
// int n=arr.length;
// int sum=0;
// for(int i=0;i<n;i++){
//   for(int j=i;j<n;j++){                    
     
//     for(int k=i;k<=j;k++){
//       sum=sum+arr[k];
//     }
   
    
//   }
// }
//   System.out.println(sum);


//     }}
/////////////////////////////////////////////////////////////////////////////////////

// public class subarray {
//     public static void main(String[] args){    //max sum of sub array
// int[] arr={1,2,3,4};
// int n=arr.length;
//     int max=0;
// for(int i=0;i<n;i++){
//   for(int j=i;j<n;j++){                    
//      int sum=0;
//     for(int k=i;k<=j;k++){
//       sum=sum+arr[k];
//     }
//     if(sum>max){
//         max=sum;
//       }
    
//   }
// }
//   System.out.println(max);


//     }}

///////////////////////////////////////////////////////////////////////////

// public class subarray {
//    public static void main(String[] args){    //sliding window
//    int[] arr = {1,3,5,2,8,1};
// int slide=0;
// int max=0;
// int k=3;
// for(int i=0;i<k;i++){
//     slide=slide+arr[i];
// }
// max=slide;
// for(int i=k;i<arr.length;i++){
//     slide+=arr[i]-arr[i-k];
//     if(slide > max){
//         max=slide;
//     }
// }
// System.out.print(max);
//    }}

///////////////////////////////////////////////////////////////////////////////////////

// public class subarray {
//    public static void main(String[] args){    
//    int[] arr = {1,3,5,2,8,1};
//    int sw=0;
//    int k=3;                        //Subarray with average (size K)
//  int sw2=0;
//  int average;
 
//    for(int i=0;i<k;i++){
//     sw=sw+arr[i];
//    }
// sw2=sw;
//    int count=1;
// for(int i=k;i<arr.length;i++){
//     sw+=arr[i]-arr[i-k];
//     sw2+=sw;
//     count++;
// }
// average=sw2/count;
// System.out.print(average);
//    }}

///////////////////////////////////////////////////////////////////////////////////////


// public class subarray {
//    public static void main(String[] args){  
   
//     int[] arr={12, -1, -7, 8, -15, 30, 16, 28};
//     int k=3;
// for(int i=0;i<=arr.length-k;i++){
//      Set<Integer> set = new HashSet<>();
//     int end=Math.min(i+k,arr.length);
//     for(int j=i;j<end;j++){
//         if(arr[j]<0){
// a.add(arr[j]);
//         }
//         System.out.print(set.get(1));
//     }
// }


//    }}
///////////////////////////////////////////////////////////////////////////////////////

// public class practicearray {
//     public static void main(String[] args){
//         int[] arr={1,3,5,2,8,1};                //max average of size k
//         int n=arr.length;
// int k=3;
// int sw=0;
// int sw2=0;
// int average=0;
// int maxav=0;
// for(int i=0;i<k;i++){
//     sw=sw+arr[i];
// }
// average=sw/k;
// if(average>maxav){
//     maxav=average;
// }
// for(int i=k;i<n;i++){
//     sw+=arr[i]-arr[i-k];
//     average=sw/k;
// if(average>maxav){
//     maxav=average;
// }
// }

// System.out.print(maxav);
//    }
// }
//////////////////////////////////////////////////////////////////////////////


// public class subarray {
//     public static void main(String[] args){
// int[] arr = {1, 2, 1, 3, 4, 2, 3};
// int k = 3;

// for (int i = 0; i <= arr.length - k; i++) { //Count distinct elements in every subarray
//     int count = 0;

//     for (int j = i; j < i + k; j++) {
//         boolean unique = true;

//         // check if arr[j] appeared before in same window
//         for (int d = i; d < j; d++) {
//             if (arr[j] == arr[d]) {
//                 unique = false;
//                 break;
//             }
//         }

//         if (unique) count++;
//     }

//     System.out.print(count + " ");
// }

//     }}



//or




		//         int[] arr = {1, 2, 1, 3, 4, 2, 3};
		//         int k = 3;
		// 	        for (int i = 0; i <=arr.length-k; i += 1) {
		// 	            Set<Integer> set = new HashSet<>();
		// 	            int end = Math.min(i + k, arr.length);

		// 	            for (int j=i;j<end;j++) {
		// 	                set.add(arr[j]);
		// 	            }
	    //        System.out.println(set.size());
	    //   }
//////////////////////////////////////////////////////////////////////////////////


public class subarray{
public static void main(String[] args){         //Find maximum/minimum element of all subarrays of size k.
// int[] arr={1,2,1,3,4,2,3};
// int k=3;
// for(int i=0;i<=arr.length-k;i++){
// int max=arr[0];
//   for(int j=i;j<i+k;j++){
//     if(arr[j]>max){
//j    max=arr[j];
//     }
// }
//   System.out.print(max);
// }
// }}

////////////////////////////////////////////////////////////////////////////////


String arr="ADOBECODEBANC";
String p="ABC";
char[] c1=p.toCharArray();
char[] c=arr.toCharArray();
int minlen=Integer.MAX_VALUE;
String word="";
for(int i=0;i<arr.length();i++){ //minimum sliding window(hard)
    for(int j=i;j<arr.length();j++){
           String sub = arr.substring(i, j + 1);
            boolean w = true;
        for (int k=0;k<c1.length;k++) {
            char ch=c1[k];
            if (!sub.contains(Character.toString(ch))) {   
                w = false;
                break;
            }
        }

        if (w && sub.length() < minlen) {
            minlen = sub.length();
            word = sub;
        }
    }
}

System.out.println(word);

    }}


























































































