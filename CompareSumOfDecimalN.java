public class CompareSumOfDecimalN {
    public static void main(String[] args) {

        String arr[]={"0.6","0.7","0.6","0.7"};
        int nums[] = new int[arr.length];
        for(int i=0;i<arr.length;i++){
            String s= arr[i];
            String digit="";
            for(int j=0;j<s.length();j++){
                char c=s.charAt(j);
                if(Character.isDigit(c)){
                    digit+=c;
                }
            }
            nums[i]=Integer.parseInt(digit);  
        }

        int mid=nums.length/2;
        int left=0,right=0;
        for(int i=0;i<mid;i++){
            left+=nums[i];
        }
        for(int j=mid;j<nums.length;j++){
            right+=nums[j];
        }

        if(left == right){
            System.out.println("1");
        }
        else{
            System.out.println("-1");
        }
        
    }
}
