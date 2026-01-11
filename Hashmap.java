import java.util.*;
public class Hashmap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr={1,2,3,4,4,5,6,67,8,9,8,7,6,5,4,3,2,1};
        Map<Integer,Integer> map = new LinkedHashMap<>();
        for(int n:arr)
        {
                map.put(n,map.getOrDefault(n,0)+1);

        }
        List<Map.Entry<Integer,Integer>> li= new ArrayList<>(map.entrySet());
        li.sort((a,b) ->{ if(a.getValue().equals(b.getValue())){
            return b.getValue()-a.getValue();
        }
    return b.getKey()-a.getKey();});

        for(Map.Entry<Integer,Integer> set:map.entrySet())
        {
            
            System.out.println(set.getKey()+" -> "+set.getValue());
        }
   
    }
    
}

































