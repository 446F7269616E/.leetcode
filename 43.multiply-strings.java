/*
 * @lc app=leetcode id=43 lang=java
 *
 * [43] Multiply Strings
 */

// @lc code=start
class Solution {
    public String multiply(String num1, String num2) {
        int [] cal = new int[num1.length() + num2.length()];

        for (int i = num1.length() - 1; i >= 0; i--) {
            for (int j = num2.length() - 1; j >= 0; j--) {

            // 计算两个数字的乘积
            int mul = (num1.charAt(i) - '0') 
                * (num2.charAt(j) - '0');

            // p2为当前位，p1为进位位置，这里要找中间计算过程对应的索引值
            //核心
            int p1 = i + j;
            int p2 = i + j + 1;

            int sum = mul + cal[p2];

            // 更新当前位
            cal[p2] = sum % 10;

            // 算上一位的时候就先把进位算进去
            cal[p1] += sum / 10;
        }
    }
        // StringBuilder result = new StringBuilder();
        // int flag = 0;
        // for (int i = 0; i < cal.length; i++) {
        //     if (flag == 0 && cal[i] == 0) {
        //         continue;
        //     }
        //     if (cal[i] != 0) {
        //         flag = 1;
        //     }
        //     if (flag != 0) {
        //         result.append(cal[i]);
        //     }
            
        // }
        // if (flag == 0) {
        //     result.append("0");
        // }

        // return result.toString();

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < cal.length; i++) {
        // 可以用result是否非空来判断是否有前面的零
        if (result.length() == 0 && cal[i] == 0) {
            continue;
        }
        result.append(cal[i]);
        }

        // 如果结果为空，说明乘积为零
        return result.length() == 0 ? "0" : result.toString();

        
    }
}
// @lc code=end

