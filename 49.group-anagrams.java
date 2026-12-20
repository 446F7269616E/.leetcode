/*
 * @lc app=leetcode id=49 lang=java
 *
 * [49] Group Anagrams
 */
import java.util.*;
// @lc code=start
class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        // 1. 创建用于保存分组的哈希表
        // Key：排序后的字符串
        // Value：属于同一组的原始字符串列表
        HashMap<String, List<String>> map = new HashMap<>();

        // 2. 遍历每一个原始字符串
        for (String str : strs) {

            // 3. 将当前字符串转换为 char 数组
            char[] chars = str.toCharArray();

            // 4. 对 char 数组进行排序
            Arrays.sort(chars);

            // 5. 将排序后的 char 数组转换为 String
            // 作为当前字符串对应的 Key
            String key = new String(chars);

            // 6. 判断 map 中是否存在该 Key
            // 如果不存在，创建一个空 ArrayList 作为对应的 Value
            if (!map.containsKey(key)) {
                map.put(key, new ArrayList<>());
            }

            // 7. 获取该 Key 对应的 List
            // 将原始字符串 str 添加进去
            map.get(key).add(str);
        }

        // 8. 获取 map 中所有的 Value
        // 将其转换为 List<List<String>> 并返回
        return new ArrayList<>(map.values());
    }
}
// @lc code=end

