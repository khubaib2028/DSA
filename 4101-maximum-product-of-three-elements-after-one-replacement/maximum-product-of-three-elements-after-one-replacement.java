class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        long maxVal = 100_000L;

        long smallest = nums[0];
        long secondSmallest = nums[1];
        long secondLargest = nums[n - 2];
        long largest = nums[n - 1];

        long twoSmallestWithPos = smallest * secondSmallest * maxVal;
        long twoLargestWithPos = secondLargest * largest * maxVal;
        long minAndMaxWithNeg = -smallest * largest * maxVal;

        return Math.max(twoSmallestWithPos, Math.max(twoLargestWithPos, minAndMaxWithNeg));
    }
}