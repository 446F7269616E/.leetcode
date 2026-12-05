/*
 * @lc app=leetcode id=38 lang=java
 *
 * [38] Count and Say
 */

// @lc code=start
class Solution {
    public String countAndSay(int n) {
        String result = "1";

        // 从第1项开始，迭代n-1次，生成第n项
        for (int i = 1; i < n; i++) {
            StringBuilder sb = new StringBuilder();

            // 当前连续字符的数量，初始为1
            int count = 1;

            // 从第二个字符开始，与前一个字符比较
            for (int j = 1; j < result.length(); j++) {

                if (result.charAt(j) == result.charAt(j - 1)) {
                    // 字符相同，继续累加计数
                    count++;
                } else {
                    // 字符不同，说明上一组连续字符已经结束
                    // 依次拼接上一组字符的数量和字符本身
                    sb.append(count).append(result.charAt(j - 1));

                    // 开始统计新的一组字符，重置计数
                    count = 1;
                }
            }

            // 最后一组字符不会触发字符不同的判断
            // 因此需要在循环结束后单独拼接
            sb.append(count).append(result.charAt(result.length() - 1));

            // 更新result，作为下一轮迭代的输入
            result = sb.toString();
        }

        return result;
    }
}
// @lc code=end

