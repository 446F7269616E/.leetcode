/*
 * @lc app=leetcode id=48 lang=java
 *
 * [48] Rotate Image
 */

// @lc code=start
class Solution {
    public void rotate(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < i + 1; j++) {
                int mid = 0;
                mid = matrix[i][j]; 
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = mid;
            }
        }
        //转置
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix.length/2; j++) {
                int mid = 0;
                mid = matrix[i][j];
                matrix[i][j] = matrix[i][matrix.length-1-j];
                matrix[i][matrix.length-1-j] = mid;
            }
        }

    }
}
// @lc code=end

