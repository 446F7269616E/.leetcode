/*
 * @lc app=leetcode id=39 lang=java
 *
 * [39] Combination Sum
 */
import java.util.*;
// @lc code=start
class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> path = new ArrayList<>();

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
    // 1. 判断剩余值是否为 0
    //    保存当前组合并结束递归
    if (remain == 0) {
        result.add(new ArrayList<>(path));
        return;
    }
    // 2. 判断剩余值是否小于 0
    //    结束递归
    if (remain < 0) {
        return; 
    }
    // 3. 从 start 开始遍历 candidates
for (int i = start; i < candidates.length; i++) {
    path.add(candidates[i]);

    backtrack(candidates, remain - candidates[i], i, path, result);

    path.remove(path.size() - 1);
}
        // 4. 将当前数字添加到 path

        // 5. 递归，减少 remain，传入当前索引 i

        // 6. 移除 path 中最后添加的数字
}

}
// @lc code=end

