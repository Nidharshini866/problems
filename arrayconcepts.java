
public class arrayconcepts {
    public static void main(String[] args) {
        int[] arr={1,1,4,4,5,1};
        int k=6;
        int start=-1;
        int end=-1;
int min=Integer.MAX_VALUE;
for(int i=0;i<arr.length;i++){
      int sum=0;
    for(int j=i;j<arr.length;j++){
      sum=sum+arr[j];
       if(sum>=k){
        min=Math.min(min,j-i+1);
        start=i;
        end=j;
    }
    }
} 
 System.out.println(min);
for(int i=start;i<=end;i++){
    System.out.print(arr[i]); 
}
}}
//////////////////////////////////////////////////////////////////////////


// String s="nivi";
// char[] c=s.toCharArray();
// for(int i=0;i<c.length;i++){
//     for(int j=i;j<c.length;j++){
//         for(int k=i;k<=j;k++){
//             System.out.print(c[k]+" ");
//         }
//         System.out.println();
//     }
// }
//     }}

///////////////////////////////////////////////////////////////////////////////////
// int[] arr={0,0,1,0,1,8,7};
// Arrays.sort(arr);
// int i=0;
// int j=arr.length-1;
// while(i<j){
//     int temp=arr[j];
//     arr[i]=arr[j];
//     arr[j]=temp;
//     i++;
//     j--;
// }
//  System.out.print(Arrays.toString(arr));
   
// }
//     }
////////////////////////////////////////////////////////////////////////////////////////


// 		Scanner sc=new Scanner(System.in);
// 		String s=sc.nextLine();
// 		char[] c=s.toCharArray()
//          int visited=-1;                     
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






























