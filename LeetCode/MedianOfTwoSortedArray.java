import java.util.Arrays;
public class MedianOfTwoSortedArray {
    
        public static void medianofarrats(int arr1[], int arr2[]){
         int sum[] = new int[arr1.length + arr2.length];

        for (int i = 0; i < arr1.length; i++) {
            sum[i] = arr1[i];
        }

        for (int i = 0; i < arr2.length; i++) {
            sum[arr1.length + i] = arr2[i];
        }
        Arrays.sort(sum);

        int n = sum.length;
        double median;

        if (n % 2 == 0) {
            median = (sum[n / 2 - 1] + sum[n / 2]) / 2.0;
        } else {
            median = sum[n / 2];
        }

        System.out.println(median);
    }

    public static void main(String[] args) {

        int arr1[] = {1, 2, 3};
        int arr2[] = {2, 3, 4};
        medianofarrats(arr1,arr2);
    }
}