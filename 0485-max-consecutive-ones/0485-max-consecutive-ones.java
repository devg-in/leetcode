class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int count = 0;
        int max = 0;
        // if(nums[0] == 1){
        //     count = 1;
        // }
        // for(int i = 0; i<nums.length; i++){
        //     if(nums[i] != 0){
        //         count += 1; 
        //         max = Math.max(count,max);
        //     }
        //     else{count = 0;}
        // }
        // return max;

        for(int i=0;i<nums.length;i++){
            if(nums[i]==1){
                count++;
            }else{
                max = Math.max(max,count);
                count = 0;
            }
        }
        return Math.max(max,count);
    }
}