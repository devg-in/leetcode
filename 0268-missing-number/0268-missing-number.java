
class Solution {
    public int missingNumber(int[] nums) {

        int n = nums.length;
        int i = 0;

        // Cyclic Sort
        while (i < nums.length) {

            if (nums[i] == i || nums[i] == n) {
                i++;
            } 
            else {
                int idx = nums[i];
                swap(nums, i, idx);
            }
        }

        // Find missing number
        for (i = 0; i < nums.length; i++) {
            if (nums[i] != i) {
                return i;
            }
        }

        return n;
    }

    public static void swap(int[] nums, int i, int idx) {
        int temp = nums[i];
        nums[i] = nums[idx];
        nums[idx] = temp;
    }
}
