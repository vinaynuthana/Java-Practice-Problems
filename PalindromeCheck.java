
import java.util.Scanner;

public class PalindromeCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int temp=n;
        int rev=0;
        while(temp>0){
            int digit=temp%10;
            rev=rev*10+digit;
            temp/=10;
        }
        if(rev==n){
            System.out.println(n +" is a palindrome");
        }
        else{
            System.out.println(n +" is not a palindrome");
        }

    }
}
