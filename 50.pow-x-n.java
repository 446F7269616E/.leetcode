/*
 * @lc app=leetcode id=50 lang=java
 *
 * [50] Pow(x, n)
 */

// @lc code=start
class Solution {
    public double myPow(double x, int n) {
        double result = 1.0;
        long N = n ;
        //需要变成long防止负指数
        while (N > 1) {
            if (N / 2 != 0) {
                result *= x;
                //n为奇数时提取一个x出来
            }
            x *= x;
            N /= 2; 
        }
        return result;
    }
}
// @lc code=end

