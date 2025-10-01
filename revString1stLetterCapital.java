
import java.util.Scanner;

public class revString1stLetterCapital {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s= sc.nextLine();
        String rev="";
        String res="";
        for(int i=s.length()-1;i>=0;i--){
            rev=rev+s.charAt(i);
        }
        String formated=rev.substring(0,1).toUpperCase()
        +rev.substring(1).toLowerCase();
        
        res+=formated;
        System.out.println(res);
    }
}
