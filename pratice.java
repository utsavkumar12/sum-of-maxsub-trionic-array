class Solution {
   public long maxTrionicSum(int[] nums) {
         long maxSum = 0;
         for (int i = 0; i < nums.length; i += 3) {
              int tripletSum = nums[i];
              if (i + 1 < nums.length) {
                tripletSum += nums[i + 1];
              }
              if (i + 2 < nums.length) {
                tripletSum += nums[i + 2];
              }
              maxSum += Math.max(tripletSum, 0);
         }
         return maxSum;
    }
     
}