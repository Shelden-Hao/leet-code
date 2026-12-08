/**
 * [301. 删除无效的括号](https://leetcode.cn/problems/remove-invalid-parentheses/description/)
 */
class Solution {
    public List<String> removeInvalidParentheses(String s) {
        List<String> ans = new ArrayList<>();
        Set<String> visited = new HashSet<>();   // 去重，避免同一字符串反复入队
        Queue<String> queue = new ArrayDeque<>();
        queue.offer(s);
        visited.add(s);

        boolean found = false;  // 本层是否已经找到合法解

        while (!queue.isEmpty()) {
            int size = queue.size();            // 固定当前层的节点数
            for (int i = 0; i < size; i++) {
                String cur = queue.poll();

                if (isValid(cur)) {
                    ans.add(cur);
                    found = true;               // 本层有解，但要把本层剩下的节点也检查完
                }
                if (found) continue;            // 有解后不再生成下一层（删除数会更多）

                // 逐个尝试删掉每个括号
                for (int j = 0; j < cur.length(); j++) {
                    char c = cur.charAt(j);
                    if (c != '(' && c != ')') continue;
                    // 连续的相同括号只删第一个，避免 ()())() 里删第 4、5 位产生重复
                    if (j > 0 && cur.charAt(j - 1) == c) continue;

                    String next = cur.substring(0, j) + cur.substring(j + 1);
                    if (visited.add(next)) {     // add 返回 true 表示是新状态
                        queue.offer(next);
                    }
                }
            }
            if (found) break;                   // 本层结束即退出，保证删除数最少
        }
        return ans;
    }

    // 括号串是否合法：balance 不能为负，结尾必须归零
    private boolean isValid(String s) {
        int balance = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(') balance++;
            else if (c == ')') {
                balance--;
                if (balance < 0) return false;  // 右括号多于左括号，提前失败
            }
        }
        return balance == 0;
    }
}