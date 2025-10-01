public class SumDigitOfSubArray {
    public static void main(String[] args) {
        String n = "123876";
        int count=0;
        for(int i=0;i<n.length()-2;i++){
            int sum=0;
            for(int j=i;j<i+3;j++){
                sum+=n.charAt(j);
            }
            if(sum%3==0){
                count++;
            }
        }
        System.out.println(count);
    }
}
