class Solution {
    public long appealSum(String s) {
        int n = s.length();
        int[] lastPos = new int[26];

        long totalAppeal = 0;
        long currentContribution = 0;
        for (int i = 0; i < n; i++) {
            int idx = s.charAt(i) - 'a';
  
            int choicesLeft = (i + 1) - lastPos[idx];
            int choicesRight = n - i;
            totalAppeal += (long) choicesLeft * choicesRight;
            lastPos[idx] = i + 1;
        }
        return totalAppeal;
    }
}