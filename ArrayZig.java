public class ArrayZig {
    public static void main(String[] args) {
        int arr[]={2,4,6,3,5};
        int target = 6;
        int index=0;
        for(int i=0;i<arr.length;i++){
            if(index<0 || index>arr.length){
                System.out.println(-1);
                break;
            }
            if(arr[index]==target){
                System.out.println(index);
                break;
            }
            else if(arr[index]<target){
                index+=arr[index];
            }
            else{
                index-=arr[index];
            }
        }
    }
}
