import java.util.*;
class CheckPrimeNumber{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        boolean isPrime=true;
        if(num<2){
            isPrime = false;
        }
        else{
            int i=2;
            while(i<=num/2){
                if(num%i==0){
                    isPrime=false;
                    break;
                }
                i++;
            }
        }
        if(isPrime){
            System.out.println(num+"is a Prime!!");
        }
        else{
            System.out.println(num+"is not a Prime!!");

        }
    } 
}