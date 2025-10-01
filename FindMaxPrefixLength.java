import java.util.*;

public class FindMaxPrefixLength {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();
        String t = sc.nextLine();

        System.out.println(findMaxPrefixLength(s, t));
    }

    static int findMaxPrefixLength(String s, String t) {
        int count = 0, j = 0;

        for (int i = 0; i < s.length(); i++) {
            while (j < t.length() && t.charAt(j) != s.charAt(i)) {
                j++;
            }
            if (j == t.length()) {
                break;
            }
            count++;
            j++;
        }
        return count;
    }
}
