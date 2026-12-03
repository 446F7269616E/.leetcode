/*
 * @lc app=leetcode id=34 lang=java
 *
 * [34] Find First and Last Position of Element in Sorted Array
 */

// @lc code=start
class Solution {
    public int[] searchRange(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;
        int [] result = {-1,-1};

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] == target) {
                result[0] = mid;
                right = mid - 1;
                //不能确保找到的值就是最左边的目标值，所以右边界要左移
            }
            if (nums[mid] > target) {
                right = mid - 1;
            }
            if (nums[mid] < target) {
                left = mid + 1;
            }
        }

        left = result[0];
        right = nums.length - 1;
        //由于上一轮的左右边界变为了目标的左右边界，本轮需要重置，left可直接缩小

        if (result[0] != -1) {
             while (left <= right) {
                int mid = left + (right - left)/2;

                if (nums[mid] == target) {
                    result[1] = mid;
                    left = mid + 1;
                    //移动边界防止死循环，同时像第一次循环一样保证找到最右边界
                }
                if (nums[mid] > target) {
                    right = mid - 1;
                }
                if (nums[mid] < target) {
                    left = mid + 1;
                }
            }
        }
        return result;
    }
}
// @lc code=end

