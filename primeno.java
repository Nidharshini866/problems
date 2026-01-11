import java.util.Arrays;

public class primeno{
    public static void main(String[] args) {
        // Scanner sc = new Scanner(System.in);

    //     System.out.print("Enter start: ");
    //     int n = sc.nextInt();
        

    //         boolean isPrime = true;

    //         if (n <= 1) {
    //             isPrime = false;
    //         } else if (n == 2) {
    //             isPrime = true;
    //         } else if (n % 2 == 0) {
    //             isPrime = false;
    //         } else {
    //             for (int i = 3; i * i <= n; i += 2) {
    //                 if (n % i == 0) {
    //                     isPrime = false;
    //                     break;
    //                 }
    //             }
         
    //         }
    //         if (isPrime) {
    //             System.out.print("prime");
    //         }
    //         else{
    //          System.out.print("not prime");
    //         }
    //     }
    // }


// Scanner sc=new Scanner(System.in);
//     int start=1;
//     int end=30;
//     int sum=0;
// for(int n=start;n<=end;n++){
// boolean d=true;
// if(n==2){
//     d=true;
// }else if(n<=1){
//     d=false;
// }else if(n%2==0){
//  d=false;
// 	}
// 	else{
// 	    for(int i=3;i*i<=n;i+=2){
// 	        if(n%i==0){
// 	          d=false;
// 	          break;
// 	        }
// 	    }}
	    
//             if (d) {
//                 System.out.print(n + " ");
//                 sum=sum+n;
// 	}
    
// }
// System.out.println();
//  System.out.println(sum);
// }}



// 		Scanner sc=new Scanner(System.in);
// 		int m=sc.nextInt();
// 		int[] arr=new int[m];
// 		for(int i=0;i<arr.length;i++){
// 		    arr[i]=sc.nextInt();
// 		}
// 		Arrays.sort(arr);
	
// 		int count=0;
// 		for(int i=0;i<arr.length;i++){
// 		    	boolean isprime=true;
// 		    if(arr[i]<=0){
// 		        isprime=false;
// 				count++;
// 		    }
// 		    else if(arr[i]==2){
// 		        isprime=true;
// 		    }
// 		    else if(arr[i]%2==0){
// 		        isprime=false;
// 				count++;
// 		    }
// 		    else{
// 		        for(int d=3;d*d<=arr[i];d++){
// 		            if(arr[i]%d==0){
		              
// 		                 isprime=false;
// 						 count++;
// 		                break;
// 		            }
// 		        }
		        
// 		        }
// 		        if(!isprime){
// 		            System.out.print(count+" ");
// 		    }
// 		}
// 	}
// }


int n=5;
int[] arr={10,5,45,125,485};
Arrays.sort(arr);
boolean r=true;
for(int i=0;i<arr.length;i++){
  for(int j=1;j<arr.length;j++){
if(arr[j]%arr[i]!=0){
    r=false;
    break;
}
  }
}
if(r){
System.out.print(n);
}
else{
    System.out.print("-1");
}
}}

































