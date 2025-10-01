import java.util.Scanner;

public class LargestPalindrome {
    public static boolean isPalindrome(int n){
        int temp=n,rev=0;
        while(n>0){
            rev=rev*10+n%10;
            n/=10;
        }
        return rev==temp;
    }
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int N=sc.nextInt();
        int arr[] = new int[N];
        for (int i = 0; i < N; i++) {
            arr[i]=sc.nextInt();
        }
        int largest=-1;
        for(int i=0;i<N;i++){
            if(isPalindrome(arr[i]) && arr[i]>largest){
                largest=arr[i];
            } 
        }
        System.out.println("largest:"+largest);     
    }
}
