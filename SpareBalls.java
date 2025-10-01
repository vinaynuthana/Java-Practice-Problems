public class SpareBalls {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        int n = arr.length;
        int m = 5;

        // Step 1: find current maximum in array
        int currentMax = 0;
        for (int x : arr) {
            if (x > currentMax) currentMax = x;
        }

        // Step 2: check each box
        for (int i = 0; i < n; i++) {
            int newCount = arr[i] + m;
            if (newCount > currentMax) {
                System.out.println("Box " + (i+1) + " can become the largest.");
            } else {
                System.out.println("Box " + (i+1) + " cannot become the largest.");
            }
        }
    }
}
