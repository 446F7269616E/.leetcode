/*
 * @lc app=leetcode id=29 lang=java
 *
 * [29] Divide Two Integers
 */

// @lc code=start
class Solution {
    public int divide(int dividend, int divisor) {
        // 处理唯一会导致结果溢出的情况
        if (dividend == Integer.MIN_VALUE && divisor == -1) {
            return Integer.MAX_VALUE;
        }

        // 判断结果的正负
        boolean negative = (dividend < 0) != (divisor < 0);

        // 统一转换为负数，防止溢出
        dividend = dividend > 0 ? -dividend : dividend;
        divisor = divisor > 0 ? -divisor : divisor;

        int result = 0;

        // 从最高位向最低位依次尝试
        for (int i = 31; i >= 0; i--) {
            // 判断左移后是否溢出
            if (divisor < (Integer.MIN_VALUE >> i)) {
                continue;
            }

            // 判断是否能够减去当前倍数
            if (dividend <= (divisor << i)) {
                dividend -= divisor << i;
                result -= 1 << i;
            }
        }

        return negative ? result : -result;
    }
}
// @lc code=end

