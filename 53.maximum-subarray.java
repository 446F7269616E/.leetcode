/*
 * @lc app=leetcode id=53 lang=java
 *
 * [53] Maximum Subarray
 */

// @lc code=start
class Solution {
    public int maxSubArray(int[] nums) {
        int current = nums[0];
        int result = nums[0];

        for (int i = 1; i < nums.length; i++) {
            if (current < 0) {
                current = nums[i];
            }

            else{
                current += nums[i];
            }

            if (current > result) {
                result = current;
            }
        }
           return result;
    }
}
// @lc code=end

