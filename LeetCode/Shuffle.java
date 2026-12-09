import java.util.Arrays;

public class Shuffle {
    public static int[] shuffle(int[] nums, int n) {
        int[] arr = new int[2*n];
        int[] x = new int[n]; 
        int[] y = new int[n];
        for(int i=0; i<n; i++){
            x[i] = nums[i]; 
        }
        for(int j=0; j<n; j++){
            y[j] = nums[j+n];
        }
        for(int i=0; i<n; i++){
           arr[2*i] = x[i];
           arr[2*i+1] = y[i];
        }
        return arr;
        /*
        public int[] shuffle(int[] nums, int n) {
        int[] ans = new int[2 * n];

        for(int i = 0; i < n; i++) {
            ans[2 * i] = nums[i];
            ans[2 * i + 1] = nums[i + n];
        }
        return ans;
        */
    }
 public static void main(String[] args) {
        int[] nums = {2, 5, 1, 3, 4, 7};
        int n = 3;

        int[] result = Shuffle.shuffle(nums, n);

        System.out.println(Arrays.toString(result));

    }
}