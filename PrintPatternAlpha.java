
import java.util.Scanner;

public class PrintPatternAlpha {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        for(int i=0;i<N;i++){
            for(char ch='a';ch<='a'+i;ch++){
                System.out.print(ch+" ");
            }
            System.out.println();
        }
        
    }

}
