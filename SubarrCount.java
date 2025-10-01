public class SubarrCount {
    public static void main(String[] args) {
        int[] arr={1,3,2,5,7};
        int n=arr.length;
        int count=0;
        for(int i=0;i<n;i++){
            if(arr[i]%2==0){
                int left=0,right=0;
                int j=i-1;
                while(j>=0&&arr[j]%2!=0){
                    left++;
                    j--;
                }
                j=i+1;
                while(j<n&&arr[j]%2!=0){
                    right++;
                    j++;
                }
                count=count+(left+1)*(right+1);
            }
        }
        System.out.println(count);
    }
}
