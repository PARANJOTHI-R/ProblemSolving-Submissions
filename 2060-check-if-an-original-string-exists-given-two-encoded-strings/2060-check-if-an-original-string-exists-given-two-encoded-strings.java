import java.util.*;

class Solution {
    Set<String> visited;

    public boolean possiblyEquals(String s1, String s2) {
        visited = new HashSet<>();
        return dfs(s1, s2, 0, 0, 0);
    }

    private boolean dfs(String s1, String s2,
                        int i, int j, int diff) {

        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        String key = i + "," + j + "," + diff;

        if (visited.contains(key)) {
            return false;
        }

        visited.add(key);

        // Case 1: Number in s1
        if (i < s1.length() && Character.isDigit(s1.charAt(i))) {
            int num = 0;

            for (int k = i; k < Math.min(i + 3, s1.length()); k++) {
                if (!Character.isDigit(s1.charAt(k))) break;

                num = num * 10 + (s1.charAt(k) - '0');

                if (dfs(s1, s2, k + 1, j, diff + num)) {
                    return true;
                }
            }
        }

        // Case 2: Number in s2
        if (j < s2.length() && Character.isDigit(s2.charAt(j))) {
            int num = 0;

            for (int k = j; k < Math.min(j + 3, s2.length()); k++) {
                if (!Character.isDigit(s2.charAt(k))) break;

                num = num * 10 + (s2.charAt(k) - '0');

                if (dfs(s1, s2, i, k + 1, diff - num)) {
                    return true;
                }
            }
        }

        // Case 3: s1 has extra unmatched characters
        if (diff > 0) {
            if (j < s2.length() && Character.isLetter(s2.charAt(j))) {
                if (dfs(s1, s2, i, j + 1, diff - 1)) {
                    return true;
                }
            }
        }

        // Case 4: s2 has extra unmatched characters
        else if (diff < 0) {
            if (i < s1.length() && Character.isLetter(s1.charAt(i))) {
                if (dfs(s1, s2, i + 1, j, diff + 1)) {
                    return true;
                }
            }
        }

        // Case 5: Both positions are aligned
        else {
            if (i < s1.length() && j < s2.length()
                    && Character.isLetter(s1.charAt(i))
                    && Character.isLetter(s2.charAt(j))
                    && s1.charAt(i) == s2.charAt(j)) {

                if (dfs(s1, s2, i + 1, j + 1, 0)) {
                    return true;
                }
            }
        }

        return false;
    }
}