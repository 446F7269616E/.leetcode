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
        if(N < 0){
            N = -N;
        }
        while (N > 0) {
            if (N % 2 == 1) {
                result *= x;
                //n为奇数时提取一个x出来
            }
            x *= x;
            N /= 2; 
        }
        if (n < 0) {
            return 1.0 / result;
        }
        //防止精度不对
        return result;
    }
}
// @lc code=end

