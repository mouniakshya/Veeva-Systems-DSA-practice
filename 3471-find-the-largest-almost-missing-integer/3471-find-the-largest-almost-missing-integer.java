class Solution {
    public int largestInteger(int[] nums, int k) {
        int n = nums.length;

        // Case 1: k == n -> Only one subarray exists, return the max element
        if (k == n) {
            int max = nums[0];
            for (int num : nums) {
                max = Math.max(max, num);
            }
            return max;
        }

        // Case 2: k == 1 -> Return the largest number that appears once anywhere
        if (k == 1) {
            HashMap<Integer, Integer> freq = new HashMap<>();
            for (int num : nums) {
                freq.put(num, freq.getOrDefault(num, 0) + 1);
            }
            int ans = -1;
            for (int num : freq.keySet()) {
                if (freq.get(num) == 1) {
                    ans = Math.max(ans, num);
                }
            }
            return ans;
        }

        // Case 3: 1 < k < n -> Your original logic!
        int first = nums[0];
        int last = nums[n - 1];
        if (first == last) return -1; // Appears at both ends, so it's in at least 2 subarrays

        HashSet<Integer> middle = new HashSet<>();
        for (int it = 1; it < n - 1; it++) {
            middle.add(nums[it]);
        }

        int ans = -1;
        if (!middle.contains(first)) ans = Math.max(ans, first);
        if (!middle.contains(last)) ans = Math.max(ans, last);

        return ans;
    }
}
