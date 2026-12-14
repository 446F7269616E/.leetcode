/*
 * @lc app=leetcode id=47 lang=java
 *
 * [47] Permutations II
 */
import java.util.*;
// @lc code=start

class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        boolean[] used = new boolean[nums.length];
        List<Integer> cal = new ArrayList<>();
        Arrays.sort(nums);
        
        backtrack(nums, result, used, cal);

        return result;
    }

    private void backtrack(
        int[] nums,
        List<List<Integer>> result,
        boolean[] used,
        List<Integer> cal
    ) {
        // 1. 终止条件：当前排列已经包含所有数字
        if (cal.size() == nums.length) {
            result.add(new ArrayList<>(cal));
            return;
        }

        // 2. 每一层递归都从头遍历数组
        for (int i = 0; i < nums.length; i++) {

            if (i > 0 && nums[i] == nums[i - 1] && !used[i - 1]) {
                continue;
            }
            // 3. 判断当前数字是否尚未使用
            if (!used[i]) {

                // 4. 做出选择，记录使用状态
                cal.add(nums[i]);
                used[i] = true;

                // 5. 递归选择下一个位置的数字
                backtrack(nums, result, used, cal);

                // 6. 撤销选择，恢复使用状态
                cal.remove(cal.size() - 1);
                used[i] = false;
            }
        }
    }
}
// @lc code=end

