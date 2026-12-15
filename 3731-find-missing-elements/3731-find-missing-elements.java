class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        ArrayList<Integer> list = new ArrayList<>();
        
        int z = nums[0] + 1;
        for (int i = 1; i < n; i++) {
            // Add all missing numbers before reaching nums[i]
            while (z < nums[i]) {
                list.add(z);
                z++;
            }
            // Move z past the current element (also safely skips duplicates)
            if (nums[i] >= z) {
                z = nums[i] + 1;
            }
        }
        
        return list;
    }
}

