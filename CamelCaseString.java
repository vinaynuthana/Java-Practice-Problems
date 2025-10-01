
import java.util.Scanner;

public class CamelCaseString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String words[] = s.split(" ");
        StringBuilder sb = new StringBuilder();
        for(String word:words){
            sb.append(Character.toUpperCase(word.charAt(0))).append(word.substring(1));
        }
        System.out.println(sb);
    }
}
