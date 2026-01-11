import java.util.*;
public class p {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
//         String s = "abcdefguiq";
// int k=2;
// char[] c=s.toCharArray();
// for(int i=0;i<c.length;i+= (2*k)){
// int left=i;
// int right=i+k-1;
// if(right>=c.length){
//     right=c.length-1;
// }
// while(left<right){
//     char temp=c[left];
//     c[left]=c[right];
//     c[right]=temp;
//     left++;
//     right--;
// }
// }
// String result = new String(c);
//         System.out.println(result);
//     }
// }
//////////////////////////////////////////////////////////////////////////////    

// String s="a-bC-dEf-ghIj";
// char[] c=s.toCharArray();
// int i =0;
// int j=c.length-1;
// while(i<j){
// if(!Character.isLetter(c[j])){
// j--;
// }
// else if(!Character.isLetter(c[i]) ){
//     i++;
// }
// else{
//        char temp=c[i];
//     c[i]=c[j];
//     c[j]=temp;
//     i++;
//     j--;
// }
//     }
//     System.out.print(c);
// }

//     }
/////////////////////////////////////////////////////////////////////////////////
 
    
// String s = "Bob hit a ball, the hit BALL flew far after it was hit.";
// String banned="hit";
// Map<String, Integer> map = new LinkedHashMap<>();
// String[] words = s.split("[^A-Za-z]+");
// String max=" ";
// int maxvalue=0;
// int maxlen=0;
// for (String w : words)
// {
//     w = w.toLowerCase();
//     map.put(w, map.getOrDefault(w, 0) + 1);
// }
// for (Map.Entry<String, Integer> set : map.entrySet()) {
//   if(!set.getKey().equals(banned)){
//     if(set.getValue()>maxvalue && set.getKey().length() > maxlen){
//       max=set.getKey();
//         maxvalue = set.getValue();
//             maxlen = set.getKey().length();
//     }
//   }

// }
// System.out.println(max); 
// }
// }

/////////////////////////////////////////////////////////////////////////////////////


// int[] arr={1,2,3,4};
// for(int i=0;i<arr.length;i++){
//   int prod=1;
//   for(int j=0;j<arr.length;j++){
//     if(i!=j){
//     prod=prod*arr[j];
//     }
//   }
//   System.out.print(prod+" ");
// }
//     }}


////////////////////////////////////////////////////////////////////////////////

// int[] arr={1,2,3,4};
// for(int i=0;i<arr.length;i++){
//   int sum=0;
//   for(int j=0;j<=i;j++){
//     sum=sum+arr[j];
//   }
//   System.out.print(sum+" ");
// }
//     }}
////////////////////////////////////////////////////////

// int[] arr={1,2,3};
// boolean r=false;
// int index=0;
// for(int i=0;i<arr.length;i++){
//   int sum=0;
//   for(int j=0;j<i;j++){
//     sum=sum+arr[j];
//   }
//    int sum1=0;
//   for(int k=i+1;k<arr.length;k++){
//     sum1=sum1+arr[k];
//   }
//   if(sum1==sum){
//     index=i;
// r=true;
// break;
//   }
// }
// if(r){
//   System.out.print(index);
// }
// else{
//    System.out.print("-1");
// }
//     }}

//////////////////////////////////////////////////////////
// int n=sc.nextInt();
// int[][] arr=new int[n][n];
// for(int i=0;i<n;i++){
//   for(int j=0;j<n;j++){
// arr[i][j]=sc.nextInt();
//   }
// }
// int sum=0;
//         for(int i=0;i<arr.length;i++){
          
//           for(int j=0;j<arr.length;j++){
//             if((i+j)==n-1 || i==j){
//               sum=sum+arr[i][j];
//             }
//           }
//         }
//         System.out.print(sum);

//       }}
////////////////////////////////////////////////////

// int n=sc.nextInt();
// int count=1;
// for(int i=1;i<=n;i++){
 
//   for(int j=1;j<=n;j++){
//     if(i+j==n){
//       count++;
//     }
//   }
// }
// System.out.print(count);
//     }}
////////////////////////////////////////////////////////////////////////

// int[] arr={3,2,3};
// int r=arr.length/3;
// Map<Integer,Integer> a=new LinkedHashMap<>();
// for(int n:arr){
//   a.put(n, a.getOrDefault(n,0)+1);
// }
// for(Map.Entry<Integer,Integer> set:a.entrySet()){
// if(set.getValue()>r){
//   System.out.print(set.getKey());
// }
// }
//     }}
/////////////////////////////////////////////////////////////////



//         String[] words = {"abcw","baz","foo","bar","xtfn","abcdef"}; 
//         int n = words.length;    // you forgot this line

//         int max = 0;
 
//         for (int i = 0; i < n; i++) {
//             for (int j = i + 1; j < n; j++) {

//              boolean common = false;
//                 // check if both words have common letter
//                 for (int a = 0; a < words[i].length(); a++) {
//                     for (int b = 0; b < words[j].length(); b++) {

//                         if (words[i].charAt(a) == words[j].charAt(b)) {
//                             common = true;
//                             break;
//                         }
//                     }
                    
//                 }

//                 // update max if no common letter
//                 if (!common) {
//                     int product = words[i].length() * words[j].length();
//                     if (product > max) max = product;
//                 }
//             }
//         }

//         System.out.println(max);
//     }
// }

////////////////////////////////////////////////////////////////////////////



// ArrayList<Integer> a=new ArrayList<>();
// int[] arr={4,9,5};
// int[] arr2={9,4,9,8,4};
// for(int i=0;i<arr.length;i++){
//     for(int j=0;j<arr2.length;j++){                    //Intersection
//         if(arr[i]==arr2[j] && !a.contains(arr[i])){
//             a.add(arr[i]);
//         }
//     }
// }

//     System.out.print(a+" ");
//     }}

//////////////////////////////////////////////////////////////////////////

// String s="cbaebabacd";
// String p="abc";
// int k=p.length();
// char[] s1=s.toCharArray();
// char[] p1=p.toCharArray();
// Arrays.sort(p1);

// for(int i=0;i<=s1.length-k;i++){
//     int idx=0;
//     int end=Math.min(i+k,s1.length);
//     char[] c=new char[k];
// for(int j=i;j<end;j++){
// c[idx++]=s1[j];
// }
// Arrays.sort(c);
// if(Arrays.equals(c,p1)){
// System.out.println( i);
// }
// }
//     }}


/////////////////////////////////////////////////////////////////////////////////


// int[] arr = {10,8,5};
// int[] arr1 = new int[arr.length];

// Arrays.sort(arr);

// int start = arr[0];              
// int end = arr[arr.length - 1];   
// int s=0;
// int e=arr.length-1;
// ArrayList<Integer> a=new ArrayList<>();
// for(int i=s;i<=e;i++){
//   a.add(arr[i]);
// }
// int ind = 0;
// for(int i = 0; i < e; i++) {
  
//     if(arr[i+1] == arr[i] + 1) {
//         arr1[ind] = arr[i];
//         ind++;
//     }
// }

//  System.out.print(end+1);
//     }}


// for(int j=1;j<=end;j++){
//  if(!a.contains(j)){
//   System.out.print(j);          //hard
                                   //unsolved
//   break;
//  }
// }
// }
//     } 
///////////////////////////////////////////////////////////////////////////////////

// int[] arr={-4,-1,0,3,10};
// Arrays.sort(arr);
// int[] arr1=new int[arr.length];
// for(int i=0;i<arr.length;i++){
//   arr1[i]=arr[i]*arr[i];
// }
// for(int x:arr1){
//   System.out.print(x+" ");
// }
//     }}
/////////////////////////////////////////////////////////////////////////////////
// int row=sc.nextInt();
// int col=sc.nextInt();
// int[][] arr=new int[row][col];
// int[][] arr1=new int[col][row];

//   for(int i = 0; i < row; i++){
//             for(int j = 0; j < col; j++){
//                 arr[i][j] = sc.nextInt();
//             }
//         }
// for(int i=0;i<row;i++){
// for(int j=0;j<col;j++){
// arr1[j][i]=arr[i][j];
// }
// }
// for(int i = 0; i < col; i++){
// for(int j = 0; j < row; j++){
// System.out.print(arr1[i][j] + " ");
// }
//  System.out.println();
//         }
//     }}
/////////////////////////////////////////////////////////////////////////////////
// ArrayList<Character> list = new ArrayList<>();
// char[] s={'x','x','y','y'};

// char target='z';
// Arrays.sort(s);
// for(int i=0;i<s.length;i++){
// if(!list.contains(s[i]));
// list.add(s[i]);
// }

// char[] arr = new char[list.size()];

// for (int i = 0; i < list.size(); i++) {
//     arr[i] = list.get(i);
// }

// for(int i=0;i<s.length;i++){
//   if(arr[i]>target){
//     System.out.print(arr[i]);
//     break;
//   }
//   else{
//     System.out.print(arr[0]);
//     break;
//   }
// }
//     }}
//////////////////////////////////////////////////////////////////////////////////
// int[] arr={1,1,1,2,2,3};
// int k=2;
// Map<Integer,Integer> map=new LinkedHashMap<>();
// for(int n:arr){
// map.put(n,map.getOrDefault(n,0)+1);
// }
// List<Map.Entry<Integer,Integer>> li=new ArrayList<>(map.entrySet());
// li.sort((a,b) -> b.getValue()-a.getValue());

// for(int i=0;i<k;i++){
//   System.out.print(li.get(i).getKey()+" ");
// }

//     }}
/////////////////////////////////////////////////////////////////////////
// int[] arr={0,1,0,1,0,1,99};
// Map<Integer,Integer> map=new LinkedHashMap<>();
// for(int x:arr){
//   map.put(x,map.getOrDefault(x,0)+1);
// }
// for(Map.Entry<Integer,Integer> set:map.entrySet()){
//   if(set.getValue()==1){
//   System.out.print(set.getKey());
//   }
// }
//     }}
/////////////////////////////////////////////////////////////////////////////////

// int[] arr={1,2,3,3};
// Map<Integer,Integer> a=new LinkedHashMap<>();
// for(int n:arr){
//     a.put(n,a.getOrDefault(n,0)+1);
// }
// for(Map.Entry<Integer,Integer> set:a.entrySet()){
// if(set.getValue()>1){
//     System.out.print(set.getKey());
// }
// }
//     }}

////////////////////////////////////////////////////////

// int n=7654;
// String result="";
// String[] one={"","one","two","three","four","five","six","seven","eight","nine"};
// String[] teens={"ten","eleven","twleve","thirteen","fourteen","fifteen","sixteen","seventeen","eighteen","nineteen"};
// String[] tens={""," ","twenty","thirty","forty","fifty","sixty","seventy","eighty","ninenty"};
// if(n>=1000){
// result+=one[n/1000] +" thousand ";
// n=n%1000;
// }
// if(n>=100){
// result+=one[n/100] +" hundred and ";
// n=n%100;
// }
// if(n>=10 && n<20){
// result+=teens[n-10];
// n=0;
// }
// if(n>=20){
// result+=one[n/10] +" ";
// n=n%10;
// }
// if(n<10){
// result+=one[n];

// }
// System.out.print(result);
//     }}
/////////////////////////////////////////////////////////////////////

// int n=sc.nextInt();
// for(int i=1;i<=10;i++){
//     System.out.print(" "+n+ " \u00D7 ");
//     System.out.print((i<=9) ?"  "+i+" =":" "+i+" =");
//     System.out.println(((n*i)<=9) ? "   "+(n*i):"  "+(n*i));
// }
//     }}
/////////////////////////////////////////////////////////////////////////////////


// int n=5;
// int t=(3*n)+1;
// for(int i=0;i<n-1;i++){
//     for(int j=0;j<=i;j++){
//         System.out.print("* ");
//     }
    
//     for(int j=0;j<t;j++){
//        System.out.print("@");
//     }
//     t=t-4;
   
//     for(int j=0;j<=i;j++){
//     System.out.print("* ");
// }
// System.out.println();
// }


// int r = 0;

// for (int i = n - 1; i >= 0;i--) {
//     for (int j = 0;j<=i;j++) {
//         System.out.print("* ");
//     }
//     for (int j=0;j<r;j++) {
//         System.out.print("@");
//     }
//     r += 4;
//     for (int j = 0; j <= i; j++) {
//         System.out.print("* ");
//     }
//     System.out.println();
// }
//     }}
/////////////////////////////////////////////////////////////////////////


// int n=10500;
// boolean q=false;
// int a=0;
// int b=0;
// int c=0;
// for(int i=0;i<n;i++){
//      a=i;
//      b=2*i;
//      c=i/2;
//     if((a+b+c)==n){
// q=true;
// break;
//     }
// }
// if(q){
//     System.out.println(a);
//      System.out.println(b);
//       System.out.println(c);
// }
//     }}

////////////////////////////////////////////////////////////////////////////////////////////

// int n=1123;
// String[] a={" ","one","two","three","four","five","six","seven","eight","nine"};
// String[] b={"ten","eleven","twleve","thirteen","forteen","fifteen","sixteen","seventeen","eighteen","nineteen"};
// String[] c={" "," ","twenty","thirty","fourty","fifty","sixty","seventy","eighty","ninety"};

// String result=" ";
// if(n>=1000){
//     result+=a[n/1000] +" thousand ";
//     n=n%1000;
// }
// if(n>=100){
//     result+=a[n/100] +" hundred and ";
//     n=n%100;
// }
// if(n>=10 && n<20){
//     result+=b[n-10]+" ";
//     n=0;
// }
// if(n>=20){
//     result+=c[n/10]+" ";
//     n=n%10;
// }
// if(n>0){
//     result+=a[n];
// }
// System.out.print(result);
//     }}

// Given a number, find its corresponding Roman numeral. 



// Example 1:

// Input:

// 9

// Output:

// IX



// Example 2:

// Input:

// 40

// Output:

// XL



// Example 3:

// Input:

// 1904

// Output:

// MCMIV



// Following is the list of Roman symbols which include subtractive cases also

// SYMBOL    VALUE

// I       				1
// IV      				4
// V       				5
// IX      				9
// X       				10
// XL     				40
// L       				50
// XC     				90
// C       				100
// CD     				400
// D       				500
// CM    				900 
// M      				1000  

// int[] arr={22,43,56,51,68,50,28};
// int i=0;
// int j=1;
// while(j<arr.length){
//     if(arr[i]%2==0 && arr[j]%2==0){
//         int temp=arr[i];
//         arr[i]=arr[j];
//         arr[j]=temp;
//         i++;
//         j++;
//     }
//     else if(arr[i]%2!=0 && arr[j]%2==0){
//         i++;
//     }
//     else{
//         j++;
//     }
// }
// for(int x:arr){
//     System.out.print(x+" ");
// }
//     }}
////////////////////////////////////////////////////////////


// double[] arr={1.5,2.6,3.2,4.7,5.0};
// double sum=0;
// for(int i=0;i<arr.length;i++){
// sum+=arr[i];
// }
// double mean=sum/arr.length;
// double sv=0;
// double b=0;
// for(int i=0;i<arr.length;i++){
//     double a=arr[i]-mean; 
//      b+=Math.pow(a,2);
    
// }
// sv += Math.sqrt(b/arr.length);
// System.out.printf("%.2f",sv);

//     }}



// int n=5;

// for(int i=0;i<n;i++){
//      for(int j=0;j<n-i;j++){
//        System.out.print(" ");
        
//     }
//     for(int j=0;j<=i;j++){
//        System.out.print((char)('A'+j));
        
//     }
//      for(int j=i-1;j>=0;j--){
//        System.out.print((char)('A'+j));
        
//     }
    
    
//     System.out.println();
// }
//     }}

// String s=sc.nextLine();
// char[] a=s.toCharArray();
// int n=a.length;
// boolean r=false;
// for(int i=0;i<n;i++){
//   for(int j=0;j<n;j++){
//     if(i==j){
//     System.out.print(a[i]+" ");
//     }
    
//     else if(j==n-1-i){
//       System.out.print(a[n-1-i]+" ");
//     }
//     else{
//       System.out.print(" ");
//     }
//   }
//   System.out.println();
// }

// }
//     }


//   int n=sc.nextInt();
    
//         int[] arr=new int[n];
//         for(int i=0;i<n;i++){
//             arr[i]=sc.nextInt();
//         }
//       for(int i=0;i<arr.length-1;i++){
//           if((arr[i]+1)!=arr[i+1]){
//               System.out.print(arr[i]+1);
//               break;
//           }
//       }
//     }}

// int n=4;
// int k=2;
// int[] arr={10,20,30,40};
// for(int i=0;i<=arr.length-k;i++){
//     ArrayList<Integer> a=new ArrayList<>();
//     int end=Math.min(i+k,arr.length);
//     for(int j=i;j<end;j++){
// if(arr[j]%k==0){
//     a.add(arr[j]);
// }
// else{
//     a.add(-1);
// }
//     }
//     System.out.print(a.get(0)+" ");
// }
//     }}

// int[] arr={1,2,2,3,3,3};
// Map<Integer,Integer> map=new LinkedHashMap<>();
// for(int a:arr){
//     map.put(a,map.getOrDefault(a,0)+1);
// }
// List<Map.Entry<Integer,Integer>> list=new ArrayList<>(map.entrySet());
// list.sort((a,b) ->{
//     if(!a.getValue().equals(b.getValue())){
//         return b.getValue()-a.getValue();
//     }
//     else{
//         return a.getKey()-b.getKey();
//     }

// });

// Map.Entry<Integer,Integer> Set=list.get(0);
   
//     System.out.println(Set.getKey());
    

//     }}


// int n=4;
// int[] arr={2,1,4,1};
// int[] arr1={2,4,1,4};
// ArrayList<Integer> a=new ArrayList<>();
// for(int i=0;i<n;i++){
// a.add(arr[i]*arr1[i]);
// }
// boolean r=false;
// for(int i=0;i<a.size();i++){
//     for(int j=i;j<a.size();j++){
// if(a[i]==a[j]){
//     r=true;
//     break;
// }
//     }
// }
// int max=arr1[0];
// for(int i=0;i<n;i++){
//     if(arr[i]>max){
//         max=arr[i];
//     }
// }
// int count=0;
// for(int i=0;i<n;i++){
// if(arr[i]==max){
//     count++;
// }
// }
// if(count>=2){
//     r=true;
//     break;
// }
// int min=arr[0];
// int index=0;
// for(int i=0;i<n;i++){
//     if(arr[i]<min){
//         min=arr[i];
//         index=i;
//     }
// }
// System.out.print(index);



//     }}


// int row=3;
// int col=3;

// for(int i=0;i<row;i++){
  
//     for(int j=0;j<col;j++){
//     System.out.print((i+j)+" ");
//     }
//     System.out.println();
// }

//     }}

// int n=6;
// int[] arr={7,1,5,3,6,4};
// int buy=arr[0];
// int index=0;
// for(int i=0;i<n;i++){
//     if(arr[i]<buy){
//         buy=arr[i];
//         index=i;
//     }
// }
// int sell=arr[index+1];
// for(int i=(index+1);i<n;i++){
//    int a=arr[i]-buy;
//    if(a>sell){
//     sell=a;
//    }
// }
// System.out.print(sell);
//     }}


// String s="hi hello";
// String[] d=s.split(" ");
// StringBuilder a=new StringBuilder();
// for(String word:d){
//     StringBuilder sb=new StringBuilder(word);
//     sb.reverse();
//     a.append(sb).append(" ");
// }
// System.out.print(a.toString());
//     }}




// String s="abc";
// char[] arr=s.toCharArray();
//         Map<Character,Integer> map = new LinkedHashMap<>();
//         for(Character n:arr)
//         {
//                 map.put(n,map.getOrDefault(n,0)+1);

//         }
       
//         int max=Integer.MIN_VALUE;
//         for(Map.Entry<Character,Integer> set:map.entrySet())
//         {
//             if(set.getValue()>max){
//             max=set.getValue();
//             }
            
//         }
// int sum=0;
//         for(Map.Entry<Character,Integer> set:map.entrySet())
//         {
//            if(set.getValue()!=max){
//        sum+=set.getValue();
//            }
            
//         }
//         if(sum==max){
//             System.out.print("e");
//         }
//         else{
//             System.out.print("ne");
//         }
   
//     }
    
// }



// String s ="i from am vellore";
//  String[] d=s.split(" "); 
//  for(int i=0;i<d.length;i++){ 
//   for(int j=i+1;j<d.length;j++){
//     if(d[i].length()>d[j].length()){
//         String temp=d[i];
//         d[i]=d[j];
//         d[j]=temp;
//     }
//   }
//     }  
//     StringBuilder sb=new StringBuilder();
//     for(String a:d){
// System.out.print(a.toString()+" ");
//     }
// } 
// }



// String s=sc.nextLine();
// ArrayList<String> a=new ArrayList<>();
// String[] arr={"@","."};
// for(int i=0;i<arr.length;i++){
//     a.add(arr[i]);
// }
// if((s.contains("@") && s.contains(".")) &&(  (s.endsWith(".com") ) ||  (s.endsWith(".in") ) )){
//     System.out.print("v");
// }
// else{
//     System.out.print("nv");
// }
//     }}

////////////////////////////////////////////////////////////////////////////

String s="abcabcbb";

    }}
































































































































