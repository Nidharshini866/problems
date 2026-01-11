import java.util.*;
public class pattern{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
//         int n=6;
//         int[][] arr=new int[n][n];
//         int top=0;                       //spiral pattern
//         int left=0;
//         int right=n-1;
//         int bottom=n-1;
//         int num=1;
//         while(top<=bottom && left<=right){
//             for(int i=left;i<=right;i++){
//                 arr[top][i]=num++;
               
//             }
//              top++;
//             for(int i=top;i<=bottom;i++){
//                 arr[i][right]=num++;
                
//             }
//             right--;
//             for(int i=right;i>=left;i--){
//                 arr[bottom][i]=num++;
               
//             }
//              bottom--;
//             for(int i=bottom;i>=top;i--){
//                 arr[i][left]=num++;
                
//             }
//             left++;
//         }
//         for(int i=0;i<n;i++){
//             for(int j=0;j<n;j++){
//                 System.out.print(arr[i][j] +"\t");
//             }
//             System.out.println();
//         }
//     }
// }
//////////////////////////////////////////////////////////////////////////////////////////

// int n=sc.nextInt();
// int size=(2*n)-1;
// for(int i=0;i<size;i++){
//     for(int j=0;j<size;j++){
//         int top=i;   
//         int left=j;
//         int right=(2*n-2)-j;
//         int bottom=(2*n-2)-i;
//         int val=n-Math.min((Math.min(top,bottom)),(Math.min(left,right)));
//         System.out.print(val+" ");
//     }
//        System.out.println();
// }
//     }}

///////////////////////////////////////////////////////////////////////////////////////////

// int n=sc.nextInt();
// int c;
// for(int row=0;row<n;row++){
//     for(int col=0;col<n-row;col++){      //pascal
//         System.out.print("  ");
//     }
//     c=1;
//     for(int col=0;col<=row;col++){
//       System.out.print(c+"   ");
//       c=c*(row-col)/(col+1);
//     }
//     System.out.println();
// }
//     }}
////////////////////////////////////////////////////////////////////////////////////



//         String s = "ABCDefghijk";
//         int n = 3;

//         for (int i = 0; i < s.length(); i++) {
//             int stars = i % n; 
//             for (int j = 0; j < stars; j++) {
//                 System.out.print("*");
//             }
//             System.out.println(s.charAt(i));
//         }
//     }
// }
////////////////////////////////////////////////////////////////

// int n=sc.nextInt();
// int size=(n*2)-1;
// for(int i=0;i<size;i++){
//     for(int j=0;j<size;j++){
//         int top=i;
//         int left=j;
//         int right=(2*n-2)-j;
//         int bottom=(2*n-2)-i;
//         int val=n-Math.min((Math.min(top,bottom)),(Math.min(right,left)));
//         System.out.print(val);
//     }
//     System.out.println();
// }
//     }}
////////////////////////////////////////////////////////////////////////

// int n=sc.nextInt();
// int[][] a=new int[n][n];
// int top=0;                //anticlockwise spiral
// int left=0;
// int right=n-1;
// int bottom=n-1;
// int num=1;
// while(top <= bottom && left <= right){
//     for(int i=top;i<=bottom;i++){
//         a[i][left]=num++;
//     }
//     left++;

//      for(int i=left;i<=right;i++){
//         a[bottom][i]=num++;
//     }
//     bottom--;

//      for(int i=bottom;i>=top;i--){
//         a[i][right]=num++;
//     }
//     right--;

//      for(int i=right;i>=left;i--){
//         a[top][i]=num++;
//     }
//     top++;
// }
// for(int i=0;i<n;i++){
//     for(int j=0;j<n;j++){
//         System.out.print(a[i][j]+"\t");
//     }
//     System.out.println();
// }
//     }}













































































































































































































































































































































































































































