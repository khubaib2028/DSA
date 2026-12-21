class Solution {
    private String s1, s2;
    private int n1, n2;
    private Set<Long> visited;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        this.n1 = s1.length();
        this.n2 = s2.length();
        this.visited = new HashSet<>();
        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == n1 && j == n2) {
            return diff == 0;
        }

        long key = (((long) i) << 24) | (((long) j) << 16) | (long) (diff + 2000);
        if (visited.contains(key)) {
            return false;
        }

        if (i < n1 && Character.isDigit(s1.charAt(i))) {
            for (int[] next : parseLengths(s1, i)) {
                if (dfs(next[0], j, diff + next[1])) {
                    return true;
                }
            }
            visited.add(key);
            return false;
        }

        if (j < n2 && Character.isDigit(s2.charAt(j))) {
            for (int[] next : parseLengths(s2, j)) {
                if (dfs(i, next[0], diff - next[1])) {
                    return true;
                }
            }
            visited.add(key);
            return false;
        }

        if (diff == 0) {
            if (i < n1 && j < n2 && s1.charAt(i) == s2.charAt(j)) {
                if (dfs(i + 1, j + 1, 0)) {
                    return true;
                }
            }
        } else if (diff > 0) {
            
            if (j < n2 && dfs(i, j + 1, diff - 1)) {
                return true;
            }
        } else {
            if (i < n1 && dfs(i + 1, j, diff + 1)) {
                return true;
            }
        }

        visited.add(key);
        return false;
    }
    private List<int[]> parseLengths(String s, int start) {
        List<int[]> res = new ArrayList<>(3);
        int val = 0;
        for (int k = start; k < s.length() && k < start + 3; k++) {
            char c = s.charAt(k);
            if (!Character.isDigit(c)) {
                break;
            }
            val = val * 10 + (c - '0');
            res.add(new int[]{k + 1, val});
        }
        return res;
    }
}