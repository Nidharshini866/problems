
public class practicearray {
public static void main(String[] args){      
int[] arr = {1, 2, 1, 3, 4, 2, 3};
        int k = 3;       
        int s = 6;  
      int count=0;  
        for(int i=0;i<=arr.length-k;i++){
          int sum=0;
          
          for(int j=i;j<i+k;j++){
            sum=sum+arr[j];

          }
             if(sum<=s){
              count++;
            }
        
        }
        
           System.out.print(count);
         
        
}
}





