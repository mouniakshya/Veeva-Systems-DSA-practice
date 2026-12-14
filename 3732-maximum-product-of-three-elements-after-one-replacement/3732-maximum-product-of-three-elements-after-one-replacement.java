class Solution {
    public long maxProduct(int[] nums) {
        long max1 = Long.MIN_VALUE, max2 = Long.MIN_VALUE;
        long min1 = Long.MAX_VALUE, min2 = Long.MAX_VALUE;

        for (int num : nums) {
            if (num > max1) {
                max2 = max1;
                max1 = num;
            } else if (num > max2) {
                max2 = num;
            }

            if (num < min1) {
                min2 = min1;
                min1 = num;
            } else if (num < min2) {
                min2 = num;
            }
        }

        long pair1 = Math.abs(max1 * max2);
        long pair2 = Math.abs(min1 * min2);
        long pair3 = Math.abs(max1 * min1);

        long bestPair = Math.max(pair1, Math.max(pair2, pair3));
        return bestPair * 100000L;
    }
}
