import java.util.HashMap;

public class EmptySubarrays {
    public static void main(String[] args){
        int[] arr={1,-1,2,-2,3,-3};
        int n=arr.length;
        int prefixSum=0;
        int count = 0;
        HashMap<Integer,Integer> map = new HashMap<>();
        
        for(int i=0;i<n;i++){
            prefixSum+=arr[i];
            if(map.containsKey(prefixSum)){
                count+=map.get(prefixSum);
            }
            map.put(prefixSum,map.getOrDefault(prefixSum,0 )+1);
        }
        System.out.println(count);
    }
}
