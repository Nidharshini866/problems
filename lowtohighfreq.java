import java.util.*;
public class lowtohighfreq{
public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
   int[] arr={1,3,2,1,1,2};
   int visited=-1;
   int[] element=new int[arr.length];
   int[] freq=new int[arr.length];
int idx=0;
   for(int i=0;i<arr.length;i++){
    int count=1;
    if(arr[i]!=visited){
    for(int j=i+1;j<arr.length;j++){
        if(arr[i]==arr[j]){
            count++;
            arr[j]=visited;
        }
    }
 element[idx]=arr[i];
 freq[idx]=count;
 idx++;
}
   }
for(int i=0;i<idx;i++){
    for(int j=0;j<idx;j++){
    if(freq[i]<freq[j]){
int temp=freq[i];
freq[i]=freq[j];
freq[j]=temp;

int temp1=element[i];
element[i]=element[j];
element[j]=temp1;
    }
}
   }
   for(int i=0;i<idx;i++){
    for (int k = 0; k < freq[i]; k++) {
        System.out.print(element[i]+" ");
    }}
}
}





