class Solution {
    public int missingMultiple(int[] nums, int k) {
        Arrays.sort(nums);
        int s = 1;
        int i = 0;
        
        while (i < nums.length) {
            int z = k * s;
            if (nums[i] < z) {
                i++; // Skip non-multiples, smaller numbers, and duplicates
            } else if (nums[i] == z) {
                i++;
                s++; // Found the current multiple, look for the next one
            } else {
                return z; // nums[i] > z, meaning z is missing
            }
        }
        
        return k * s; // If all array elements were checked, return the next multiple
    }
}
