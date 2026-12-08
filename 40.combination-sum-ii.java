/*
 * @lc app=leetcode id=40 lang=java
 *
 * [40] Combination Sum II
 */
import java.util.*;
// @lc code=start
class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> path = new ArrayList<>();

        // 排序，使相同元素相邻，方便后续去重和剪枝
        Arrays.sort(candidates);

        backtrack(candidates, target, 0, path, result);

        return result;
    }

    private void backtrack(
        int[] candidates,
        int remain,
        int start,
        List<Integer> path,
        List<List<Integer>> result
    ) {
        // 1. 剩余值为 0，说明找到了符合条件的组合
        if (remain == 0) {
            result.add(new ArrayList<>(path));
            return;
        }

        // 2. 从 start 开始遍历剩余候选元素
        for (int i = start; i < candidates.length; i++) {

            // 【修改一】同一层递归中跳过重复元素
            if (i > start && candidates[i] == candidates[i - 1]) {
                continue;
            }

            // 【修改二】剪枝
            // 数组已经排序，后面的元素只会更大或相等
            if (candidates[i] > remain) {
                break;
            }

            // 3. 选择当前元素
            path.add(candidates[i]);

            // 【修改三】传入 i + 1，避免重复使用同一个元素
            backtrack(candidates, remain - candidates[i],
                      i + 1, path, result);

            // 4. 撤销本次选择，尝试其他组合
            path.remove(path.size() - 1);
        }
    }
}

// @lc code=end

