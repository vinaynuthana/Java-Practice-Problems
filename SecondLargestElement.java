public class SecondLargestElement{
    public static void main(String[] args) {
        int arr[]={1,4,3,2,5};
        int firstlargest=Integer.MIN_VALUE;
        int secondLargest=Integer.MIN_VALUE;
        int n=arr.length;
        
        for(int i=0;i<n;i++){
            if(arr[i]>firstlargest){
                secondLargest=firstlargest;
                firstlargest=arr[i];
            }
            else if(arr[i]>secondLargest && arr[i]!=firstlargest){
                secondLargest=arr[i];
            }
        }
        System.out.println(secondLargest);
    }
}