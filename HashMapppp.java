import java.util.*;
public class HashMapppp {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[] arr={1,2,3,3,4,5,6,6,7};
        Map<Integer,Integer> a=new LinkedHashMap<>();
        for(int c:arr){
            map.put(c,map.getOrDefault(c,0)+1);
        }
        List<map.Entry<Integer,Integer>> li=new ArrayList<>(map.entryset());
        li.sort((a,b)->{
            if(a.getValue().equals(b.getValue())){
                return b.getValue()-a.getValue();
            }
            return b.getKey()-a.getKey();
        });
        for(Map.Entry<Integer,Integer> set:map.entrySet())
        {
         
            System.out.println(set.getKey()+" -> "+set.getValue());
        }
    }
}
