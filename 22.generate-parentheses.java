/*
 * @lc app=leetcode id=22 lang=java
 *
 * [22] Generate Parentheses
 */
import java.util.*;
// @lc code=start
class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        backtrack(0, 0, new StringBuilder(), n, result);
        return result;
    }
    private void backtrack(int left, int right, StringBuilder path,int n,List<String> result) {
    // 1. 判断是否已经生成完整的括号组合
    // 如果完成，将 path 加入 result 并结束当前函数
        if(right == left && right == n){
            result.add(path.toString());
            return;
        }

    // 2. 判断是否可以添加左括号
    // 如果可以，递归调用 backtrack
        if (left < n) {
            path.append("(");
            backtrack(left+1, right, path, n, result);
            //直接在参数里面增加就不用特意回调修改过程，可以直接进行同一结果的递归修改
            path.deleteCharAt(path.length()-1);
            //撤销对path的修改
        }

    // 3. 判断是否可以添加右括号
    // 如果可以，递归调用 backtrack
        if (right < left) {
            path.append(")");
            backtrack(left, right+1, path, n, result);
            path.deleteCharAt(path.length()-1);
        }
}
}
// @lc code=end

