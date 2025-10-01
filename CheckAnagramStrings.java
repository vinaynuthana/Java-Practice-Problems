
import java.util.HashMap;


public class CheckAnagramStrings {

    
    public static void main(String[] args) {
        System.out.print(isAnagram("nagaram","anagram"));
        
        
    }
    public static boolean isAnagram(String s1, String s2){
        if(s1.length()!=s2.length()){
            return false;
        }
        
        HashMap<Character,Integer> map = new HashMap<>();
        for(char c:s1.toCharArray()){
            map.put(c,map.getOrDefault(c,0)+1);
        }
        for(char c:s1.toCharArray()){
            map.put(c,map.getOrDefault(c,0)-1);
            if(map.get(c)<0){
                return false;
            }
        }
        return true;
    }
}
