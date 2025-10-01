import java.util.Arrays;

public class RemoveElements {
    public static void main(String[] args) {
        int arr[] = {1,1,2,2,};
        int val = 1;
        int count = RemoveElements(arr,val);
        System.out.println((count));
        int num[] = new int[count];
        for(int i=0;i<count;i++){
            num[i] = arr[i];
        }
        System.out.println(Arrays.toString(num));

    }
    public static int RemoveElements(int arr[] , int val){
        int count=0;
        int num[] = new int[2];
        for(int i=0;i<arr.length;i++){
            if(arr[i]==val){
                continue;
            }
            else{
                arr[count]=arr[i];
                count++;
            }
        }
        return count;
    }
}
