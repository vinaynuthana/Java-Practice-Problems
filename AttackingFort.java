import java.util.*;
public class AttackingFort {
    public static void main(String[] args) {
        int fort[] = {3,4,2,6,7,8};
        Arrays.sort(fort);
        int n= fort.length;
        int longest=1;
        int curr=1;
        int lastfort=fort[0];
        for(int i=1;i<n;i++){
            if(fort[i]==fort[i-1]+1){
                curr++;
                if(curr>longest){
                    longest=curr;
                    lastfort=fort[i];
                }
            }
            else if (fort[i]!=fort[i-1]) {
                curr=1;
            }
        }
        int absDiff=Math.abs((lastfort+1)-lastfort);
        System.out.println("longest Chain : "+longest);
        System.out.println("Absolute Difference : "+absDiff);
    }
}
