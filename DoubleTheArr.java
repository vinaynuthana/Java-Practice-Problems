import java.util.Arrays;

public class DoubleTheArr {
        public static void main(String[] args) {
        int arr[]={1,2,3};
        int n=arr.length;
        int res[] = new int[n*2];
        for(int i=0;i<n;i++){
            res[i]=arr[i];
            res[i+n]=arr[i];
        }
        String str = Arrays.toString(res);
        str = str.replace('[','{').replace(']','}');
        System.out.println(str);
    }
}