/*
 * @lc app=leetcode id=31 lang=java
 *
 * [31] Next Permutation
 */

// @lc code=start
class Solution {
    public void nextPermutation(int[] nums) {
        int cal = -1;

        // 1. 从右向左寻找关键元素，记录其索引
        for (int i = nums.length - 1; i > 0; i--) {
            if (nums[i - 1] < nums[i]) {
                cal = i - 1;
                break;
            }
        }

        // 2. 如果找到了关键元素
        //    从右侧寻找比关键元素大的最小元素
        //    交换两个元素
        if (cal != -1) {
            for (int i = nums.length - 1; i > cal; i--) {
                if (nums[i] > nums[cal]) {
                    int mid = nums[cal];
                    nums[cal] = nums[i];
                    nums[i] = mid;
                    break;
                }
            }
        }

        // 3. 使用双指针反转 cal + 1 到数组末尾
        int left = cal + 1;
        int right = nums.length - 1;

        while (left < right) {
            int mid = nums[left];
            nums[left] = nums[right];
            nums[right] = mid;

            left++;
            right--;
        }
    }
}
// @lc code=end

