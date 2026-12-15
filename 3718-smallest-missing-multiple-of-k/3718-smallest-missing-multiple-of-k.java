class Solution {
    public int missingMultiple(int[] nums, int k) {
        HashSet<Integer>set=new HashSet<>();
        int n=nums.length;
        for(int i=0;i<nums.length;i++)
        {
            set.add(nums[i]);
        }
        for(int i=1;i<=n+1;i++){
            int s=i*k;
            if(!set.contains(s))
            return s;
        }
        return k;
    }
}
