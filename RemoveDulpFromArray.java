
import java.util.Arrays;
import java.util.HashSet;

public class RemoveDulpFromArray {
    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 2, 4, 5, 1, 3};
        
        HashSet<Integer> set = new HashSet<>();
        for(int num:arr){
            set.add(num);
        }
        int[] res = new int[set.size()];
        int i=0;
        for(int num:set){
            res[i++]=num;
        }
        System.out.println(Arrays.toString(res));
    }
}
