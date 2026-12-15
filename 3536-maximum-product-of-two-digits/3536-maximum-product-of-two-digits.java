class Solution {
    public int maxProduct(int n) {
        int max1 = 0;
        int max2 = 0;
        
        while (n != 0) {
            int a = n % 10;
            if (a > max1) {
                max2 = max1; // Save the old max1 first
                max1 = a;    // Then update max1
            } else if (a > max2) {
                max2 = a;    // Catch digits between max2 and max1 (including ties with max1)
            }
            n = n / 10;
        }
        
        return max1 * max2;
    }
}
