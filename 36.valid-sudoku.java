/*
 * @lc app=leetcode id=36 lang=java
 *
 * [36] Valid Sudoku
 */
import java.util.*;;
// @lc code=start
class Solution {
    public boolean isValidSudoku(char[][] board) {
        HashSet<Character> seen = new HashSet<>();
        
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board.length; j++) {
                if (seen.contains(board[i][j]) && board[i][j] != '.') {
                    return false;
                }
                seen.add(board[i][j]);
            }
            seen.clear();
        }
        //判断行
        seen.clear();

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board.length; j++) {
                if (seen.contains(board[j][i]) && board[j][i] != '.') {
                    return false;
                }
                seen.add(board[j][i]);
            }
            seen.clear();
        }
        //判断列
        seen.clear();
        
        for (int row = 0; row < 9; row += 3) {
            for(int col = 0; col < 9;col += 3){
                //确定每个小九宫格的左上角第一个元素
                seen.clear();
                //清除上一次的检查结果
                for (int i = 0; i < 3; i++) {
                    for (int j = 0; j < 3; j++) {
                        
                        //依次扫描小九宫格
                        if (board[row+i][col+j] != '.' && !seen.add(board[row+i][col+j])) {
                            return false;
                        }
                        // \!seen.add(num)和seen.contains(num)判断效果一样，但是前者会加元素
                    }
                }


            }
        }
        
        //判断3x3

        return true;
    }
}
// @lc code=end

