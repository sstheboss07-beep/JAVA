
public class Add_of_Array {

    public int[] getConcatenation(int[] nums) {
        int[] array = new int[nums.length * 2];

        for(int i = 0; i < nums.length; i++){
            array[i] = nums[i];
            array[i + nums.length] = nums[i];
        }

        return array;
    }
     /*
    class Solution {
        public int[] getConcatenation(int[] nums) {
        int n=nums.length;
        int ans[] = new int[2*n];
        for(int i=0; i<n;i++){
            ans[i] = nums[i];
            ans[i+n] = nums[i];
        }
        return ans;
     */
    public static void main(String[] args) {

        Add_of_Array obj = new Add_of_Array();

        int[] nums = {1, 2, 1};

        int[] result = obj.getConcatenation(nums);

        System.out.println(java.util.Arrays.toString(result));
    }
}
