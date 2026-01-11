import java.util.*;
public class Array {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
//     int n=sc.nextInt();                    //sum of array
//     int[] arr=new int[n];
//     int sum=0;
//     for(int i=0;i<arr.length;i++){
//         arr[i]=sc.nextInt();
//         sum=sum+arr[i];
//     }
//     System.out.print(sum);
// }}

/////////////////////////////////////////////////////////////////////////

// Scanner sc=new Scanner(System.in);
// int n=sc.nextInt();
// int[] arr=new int[n];
// for(int i=0;i<n;i++){                         //find the greatest number
//  arr[i]=sc.nextInt();
// }
// int max=arr[0];
// for(int i=0;i<n;i++){
//     if(arr[i]>arr[0]){
//     max=arr[i];    
//     }
// }
// System.out.print(max);
//     }}

///////////////////////////////////////////////////////////////////////////////////////////

// Scanner sc=new Scanner(System.in);
// int n=sc.nextInt();
// int[] arr=new int[n];
// for(int i=0;i<n;i++){           //min element of array
//     arr[i]=sc.nextInt();
// }
// int min=arr[0];
// for(int i=0;i<n;i++){
//     if(arr[i]<arr[0]){
//         min=arr[i];
//     }
// }
// System.out.print(min);
//     }}
 ///////////////////////////////////////////////////////////////////////

// Scanner sc=new Scanner(System.in);
// int n=sc.nextInt();
// int[] arr=new int[n];
// for(int i=0;i<n;i++){
//     arr[i]=sc.nextInt();
// }
// int i=0;
// int j=arr.length-1;
// int temp;
// while(j>i){
//     temp=arr[i];        //reversing an array
//     arr[i]=arr[j];
//     arr[j]=temp;
//     i++;
//     j--;
// }
// for(int x:arr){
//     System.out.print(x +" ");
// }
//     }}

/////////////////////////////////////////////////////////


// Scanner sc=new Scanner(System.in);
// int n=sc.nextInt();
// int[] arr=new int[n];
// for(int i=0;i<n;i++){
//     arr[i]=sc.nextInt();           //avarage
// }
// int sum=0;
// for(int i=0;i<arr.length;i++){
//     sum=sum+arr[i];
// }
// int average=sum/n;
// System.out.print(average);
//     }}
/////////////////////////////////////////////////////////////////////////////////////

// Scanner sc=new Scanner(System.in);
// int n=sc.nextInt();
// int[] arr=new int[n];
// int ce=0,co=0;
// for(int i=0;i<arr.length;i++){
//     arr[i]=sc.nextInt();
// }
// for(int i=0;i<arr.length;i++){
//     if(arr[i]%2==0){
//         ce++;
//     }
//     else{
//         co++;                      //count of odd and even
//     }
    
// }
// System.out.println("count of even element: "+ce);
//     System.out.println("count of even element: "+co);
//     }}
/////////////////////////////////////////////////////////////////////////////////////////////

// Scanner sc=new Scanner(System.in);
// int n=sc.nextInt();
// int[] arr=new int[n];
// for(int i=0;i<n;i++){
//     arr[i]=sc.nextInt();
// }
// int max1=0,max2=0;
// if(arr[0]>arr[1]){
//     max1=arr[0];
//     max2=arr[1];
// }
// else{
//     max1=arr[1];
//     max2=arr[0];
// }
// for(int i=2;i<arr.length;i++){
//     if(arr[i]>max1){
//         max2=max1;
//     max1=arr[i];                  //second largest element
//     }
//     else if(arr[i]>max2&&arr[i]!= max1){
//         max2=arr[i];
//     }
// }
// System.out.print(max2);
//     }}
///////////////////////////////////////////////////////////////////////////////////////////

// Scanner sc=new Scanner(System.in);
// int n=sc.nextInt();
// int[] arr=new int[n];
// for(int i=0;i<n;i++){
//     arr[i]=sc.nextInt();
// }
// int min1=0;
// int min2=0;
// if(arr[0]<arr[1]){
//     min1=arr[0];
//     min2=arr[1];
// }
// else{
//     min1=arr[1];
//     min2=arr[0];
// }
// for(int i=2;i<arr.length;i++){            //second smallest element
// if(arr[i]< min1){
//     min2=min1;
//     min1=arr[i];
// }
// else if(arr[i] < min2 && arr[i] != min1){
//     min2=arr[i];
// }
// }
// System.out.print("the second smallest element:" +min2);
//     }}

//////////////////////////////////////////////////////////////////////////////////

// Scanner sc=new Scanner(System.in);
// int n=sc.nextInt();
// int[] arr=new int[n];
// for(int i=0;i<n;i++){
//   arr[i]=sc.nextInt();
// }
// int temp;
// for(int i=0;i<arr.length;i++){
//     for(int j=i+1;j<arr.length;j++){
//         if(arr[i]>arr[j]){           //sorting in acsending
//         temp=arr[i];
//         arr[i] = arr[j];
//         arr[j]=temp;
//         }
//     }   
// }
// for(int x:arr){
//         System.out.print(x+" ");
//     }
// }
// }

/////////////////////////////////////////////////////////////////////////////

// Scanner sc=new Scanner(System.in);
// int n=sc.nextInt();
// int[] arr=new int[n];
// for(int i=0;i<n;i++){
//   arr[i]=sc.nextInt();
// }
// int temp;
// for(int i=0;i<arr.length;i++){          
//     for(int j=i+1;j<arr.length;j++){
//         if(arr[i]>arr[j]){           //sorting in desending order
//         temp=arr[i];
//         arr[i] = arr[j];
//         arr[j]=temp;
//         }
//     }   
// }
// int i=0;
// int j=arr.length-1;
// int temp1;
// while(i<j){
//     temp1=arr[i];
//     arr[i]=arr[j];
//     arr[j]=temp1;
//     i++;
//     j--;
// }
// for(int x:arr){
//     System.out.print(x +" ");
// }
// }
// }

//////////////////////////////////////////////////////////////////////////////////

// Scanner sc=new Scanner(System.in);
// int n=sc.nextInt();
// int[] arr=new int[n];
// for(int i=0;i<n;i++){
//     arr[i]=sc.nextInt();
// }
// int j=1;
// for(int i=0;i<arr.length;i++){
// if(arr[i]==arr[j]){
//     j++;
// }
// else{
//     i++;
//     arr[j]=arr[i];
// }                        //doubt
// }
// for(int k=0;k<=i;i++){
//     System.out.print(arr[k] +" ");
// }

//     }
// }

/////////////////////////////////////////////////////////////////////////


// int n=sc.nextInt();
// int[] arr=new int[n];
// System.out.print("enter the elements:");
// for(int i=0;i<n;i++){                              //linear search
//     arr[i]=sc.nextInt();
// }
// System.out.print("Enter the target element :");
//     int target=sc.nextInt();
//     int pos=-1;
//     for(int i=0;i<arr.length;i++){
// if(arr[i]==target){
//     pos=i;
//     System.out.print("your target element is in the index of:"+pos);
// }
//     }
// }}


////////////////////////////////////////////////////////////////////////////////////

// Scanner sc=new Scanner(System.in);
// System.out.print("Enter the size of an array:");
// int n=sc.nextInt();
// int[] arr=new int[n];
// System.out.print("Enter the elements:");
// for(int i=0;i<n;i++){
//     arr[i]=sc.nextInt();
// }
// System.out.print("Enter the target element:");       //binary search
// int target =sc.nextInt();
// int first =0;
// int last =arr.length-1;
// int pos=-1;
//     while(first<=last){
//     int middle=(first+last)/2;
//     if(arr[middle]==target){
//         pos=middle;
//         break;
//     }
//     else if(arr[middle]< target){
//        first=middle+1;
//     }
//     else{
//         last=middle-1;
//     }
// }
// if(pos==-1){
//     System.out.print("Element not found");
// }
// else{
//     System.out.print("The index of the target element is:" +pos);
// }
//     }}

//////////////////////////////////////////////////////////////////////////////////////


// Scanner sc=new Scanner(System.in);
// int n=sc.nextInt();
// int[] arr=new int[n];
// System.out.print("Enter the elements:");       //copy of all element from one array to another
// for(int i=0;i<n;i++){
//     arr[i]=sc.nextInt();
// }
// int[] newarray=new int[arr.length];
// for(int i=0;i<arr.length;i++){
//     newarray[i]=arr[i];
// }
// for(int x:newarray){
//     System.out.print(x+" ");
// }
//     }}

/////////////////////////////////////////////////////////////////////////////////////

	
// 		String s=sc.nextLine();
// 		char[] c=s.toCharArray()
//          int visited=-1;                      //frequency of an element
// 		for(int i=0;i<n;i++){
// 		    arr[i]=sc.nextInt();
// 		}
// 		for(int i=0;i<arr.length;i++){
//             if(arr[i]!=-1){
//             int count=1;
//             for(int j=i+1;j<arr.length;j++){
// 		        if(arr[i]==arr[j]){
// 		            count++;
//                     arr[j]=visited;
//             }	    
// }
//     System.out.println("frequency of "+arr[i] +"= "+count);
// }}}}

 /////////////////////////////////////////////////////////////////////////////    


	// 	Scanner sc=new Scanner(System.in);
	// 	int n=sc.nextInt();
    //     int m=sc.nextInt();
	// 	int[] arr =new int[n];  
    //     int[] arr2=new int[m];  
    //     int[] c=new int[arr.length+arr2.length];           //merge two array
	// 	for(int i=0;i<n;i++){
	// 	    arr[i]=sc.nextInt();
	// 	}
    //     for(int i=0;i<m;i++){
	// 	    arr2[i]=sc.nextInt();
	// 	}
    //     for(int i=0;i<arr.length;i++){
    //         c[i]=arr[i];
    //     }
    //     for(int i=0;i<arr2.length;i++){
    //         c[n+i]=arr2[i];
    //     }
    //     for(int x:c){
    //         System.out.print(x +" ");
    //     }
    // }}

/////////////////////////////////////////////////////////////////////////////////////////////////////////////

// Scanner sc=new Scanner(System.in);
// int n=sc.nextInt();
// int[] arr=new int[n];
// ArrayList<Integer> arr1=new ArrayList<>();
// System.out.print("enter the elements:");
// for(int i=0;i<n;i++){                            
//     arr[i]=sc.nextInt();
// }                                                 //neoco lab---count unique values
// int count=0;
// for(int i=0;i<arr.length;i++){
//     if(! arr1.contains(arr[i])){
//   arr1.add(arr[i]);
//   count++;
//     }
// }
// System.out.print(arr1);
// System.out.println(count);
// }}

///////////////////////////////////////////////////////////////////////////////////////////////////////////////////


//     Scanner sc=new Scanner(System.in);
//                 int[] arr={16,28,74,19,25,11};
//              for(int i=0;i<arr.length;i++){
//               int sum=0;                         // neoco lab ex:16> sum of element of array which starts
//              for(int j=i+1;j<arr.length;j++){                        right from index.....print....
//     sum=sum+arr[j];
//     }
//     if(arr[i]>sum){
// System.out.print(+arr[i]+" ");
//     }
// }

///////////////////////////////////////////////////////////////////////////////////////////////

//         Scanner sc=new Scanner(System.in);
//                 int n=sc.nextInt();
//                 int[] arr=new int[n];
//                 for(int i=0;i<n;i++){
//                     arr[i]=sc.nextInt();                   //find the missing elements
//                 }
//                 int total=n*(n+1)/2;
//                 int sum=0;
//                 for(int i=0;i<arr.length;i++){
//                     sum=sum+arr[i];
//                 }

// int miss=total-sum;
// System.out.print("The missing element is" +miss);



//             }
//         }
/////////////////////////////////////////////////////////////////////////////////////////////////////////

//     int n=sc.nextInt();
//     int[] arr=new int[n];
//     ArrayList<Integer>  a =new ArrayList<>();
//     for(int i=0;i<n;i++){
//     arr[i]=sc.nextInt();                         //remove duplicate element from array
//     }
// for(int i=0;i<arr.length;i++){
//   if(! a.contains(arr[i])){
//     a.add(arr[i]);
//   }
//     }
//    for(int x:a){
//     System.out.print(x+" ");
//    }
// }}

//////////////////////////////////////////////////////////////////////////////////////////////////////




/////////////////////////////////////////////////////////////////////////////////////////////////////////////


    // int[] arr = {1, 2, 3, 4, 5, 6};
    //     int first = arr[0];                 
    //     for (int i = 0; i < arr.length - 1; i++) {
    //         arr[i] = arr[i + 1];            
    //     }
    //     arr[arr.length - 1] = first;        
        

    
    //     for (int num : arr) {
    //         System.out.print(num + " ");
    //     }
	// }}

/////////////////////////////////////////////////////////////////////////////////////////////


// int[] a={1,2,3,4,5};
// int first=a[0];
// for(int i=0;i<a.length-1;i++){
// a[i]=a[i+1];                            //right rotation
// }
// a[a.length-1]=first;
// for(int x:a){
// 	System.out.print(x +" ");
// }
// 	}}
////////////////////////////////////////////////////////////////////////////////////////////////////////////

// String str1=sc.nextLine();
// String str2=sc.nextLine();
// str1=str1.toLowerCase();
// str2=str2.toLowerCase();
// char[] c1=str1.toCharArray();
// char[] c2=str2.toCharArray();
// for(int i=0;i<c1.length;i++){
//     for(int j=i+1;j<c1.length;j++){
//         if(c1[i]>c1[j]){
//             char temp=c1[i];
//             c1[i]=c1[j];
//             c1[j]=temp;
//         }
//     }
// }
//     for(int i=0;i<c2.length;i++){
//     for(int j=i+1;j<c2.length;j++){
//         if(c2[i]>c2[j]){
//             char temp=c2[i];
//             c2[i]=c2[j];
//             c2[j]=temp;
        
//     }
// }
//     }
//     if(Arrays.equals(c1,c2)){
//         System.out.print("anagram");
//     }
//     else{
//         System.out.print("not anagram");
//     }
// }
// }
////////////////////////////////////////////////////////////////////////////////////
//    ArrayList<Character> upperletter = new ArrayList<>(
//             Arrays.asList(
//                 'A','B','C','D','E','F','G','H','I','J','K','L','M',
//                 'N','O','P','Q','R','S','T','U','V','W','X','Y','Z'
//             )
//         );

//         // Lowercase letters as ArrayList
//         ArrayList<Character> lowerletter = new ArrayList<>(
//             Arrays.asList(
//                 'a','b','c','d','e','f','g','h','i','j','k','l','m',
//                 'n','o','p','q','r','s','t','u','v','w','x','y','z'
//             )
//         );
// String s= "BaNana";
// for(int i=0;i<s.length();i++){
//     char c=s.charAt(i);
//     if(upperletter.contains(c)){
//         System.out.println(Character.toUpperCase(c)+"is a upperchar");
       
//     else{
//           System.out.println(Character.toUpperCase(c)+"is a lowerchar");
//     }
// }

//     }

///////////////////////////


//         // Read size
//         System.out.print("Enter size of array: ");
//         int n = sc.nextInt();

//         // Read elements
//         List<Integer> list = new ArrayList<>();
//         System.out.println("Enter " + n + " elements:"); //rotate an array
//         for (int i = 0; i < n; i++) {
//             list.add(sc.nextInt());
//         }

//         // Read k
//         System.out.print("Enter k: ");
//         int k = sc.nextInt();

//         // Rotate
//         Collections.rotate(list, k);

//         // Print result
//         System.out.println("Rotated List: " + list);
//     }
// }
//////////////////////////////////////////////////////////////////////////////////////////

// int[] n={11,12,15,16,17,19,20};
// Set<Integer> a = new HashSet<>();
// for(int i=0;i<n.length;i++){
//     a.add(n[i]);
// }                                       //find the missing element
// int start=n[0];
// int end=n[n.length-1];
// for(int i=start;i<=end;i++){
//     if(!a.contains(i)){
//         System.out.println(i);
//     }
// }
// 	}
// }




































