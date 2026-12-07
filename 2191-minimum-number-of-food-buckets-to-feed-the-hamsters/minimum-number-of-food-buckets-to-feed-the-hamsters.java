
class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int buckets = 0;

        for (int i = 0; i < n; i++) {
            if (hamsters.charAt(i) == 'H') {

                // Already fed by a bucket at i - 1
                if (i > 0 && hamsters.charAt(i - 1) == 'B') {
                    continue;
                }

                // Prefer placing bucket on right
                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                    buckets++;
                    i += 2;
                }
                // Otherwise place bucket on left
                else if (i > 0 && hamsters.charAt(i - 1) == '.') {
                    buckets++;
                }
                else {
                    return -1;
                }
            }
        }

        return buckets;
    }
}
