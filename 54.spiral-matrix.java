/*
 * @lc app=leetcode id=54 lang=java
 *
 * [54] Spiral Matrix
 */
import java.util.*;
// @lc code=start
class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        int m = 0;
        int n = 0;
        List<Integer> result = new ArrayList<>();
        HashSet<Integer> seen = new HashSet<>();
        int v = 1;
        int h = 1;

        while (!seen.contains(matrix[m][n])) {
            seen.add(matrix[m][n]);
            //向右
            if (n < matrix[0].length) {
                result.add(matrix[m][n]);
                n += v*1;
            }
            
            //向下
            if (n == matrix[0].length && m < matrix.length) {
                result.add(matrix[m][n]);
                m += h*1;
            }

            if (m == matrix.length && n == matrix[0].length) {
                v = -1;
            }
            if (v == -1 && n == 0) {
                h = -1;
            }
        }
        return result;
    }
}
// @lc code=end

