/*
 * @lc app=leetcode id=45 lang=java
 *
 * [45] Jump Game II
 */

// @lc code=start
class Solution {
    public int jump(int[] nums) {
        int steps = 0;      // 跳跃次数
        int end = 0;        // 当前跳跃的覆盖边界
        int farthest = 0;   // 下一次跳跃的最远覆盖边界

        for (int i = 0; i < nums.length - 1; i++) {

            // 1. 计算从当前位置出发能够到达的最远下标
            // 不断更新下一次跳跃的覆盖范围
            farthest = Math.max(farthest, i + nums[i]);

            // 2. 到达当前覆盖范围的边界
            // 说明已经检查完本轮所有候选位置
            if (i == end) {

                // 3. 增加跳跃次数
                steps++;

                // 4. 更新当前覆盖边界
                end = farthest;
            }
        }

        return steps;
    }
}
// @lc code=end

