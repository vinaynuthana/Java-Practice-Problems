import java.util.*;

public class ClassRepresentative {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int N = sc.nextInt();
            int arr[] = new int[N];
            for(int i=0;i<N;i++){
                arr[i] = sc.nextInt();
            }
            ArrayList<Integer> k= new ArrayList<>();
            for(int i=0;i<N;i++){
                if(arr[i]%5!=0){
                    k.add(arr[i]);
                }
            }
            Collections.sort(k);
            System.out.println(k);
            
        }
    }
