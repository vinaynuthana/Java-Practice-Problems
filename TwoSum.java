
import java.util.Arrays;


public class TwoSum {
    public static void main(String[] args) {
        int[] arr= {1,2,3,4,5};
        int target = 3;
        int num[]=(TwoSum(arr,target));
        System.out.println(Arrays.toString(num));
        
    }
    public static int[] TwoSum(int[] arr, int target){
        int[] num = new int[2];
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]+arr[j]==target){
                    num[0]=i;
                    num[1]=j;
                    break;
                }
            }
        }
        return num;
    }
}
