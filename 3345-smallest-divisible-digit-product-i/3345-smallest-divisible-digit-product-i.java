class Solution {
    public int smallestNumber(int n, int t) {
        while (true) {
            int p = 1;
            int k = n; // Use k to extract digits so n isn't lost
            
            while (k != 0) {
                int y = k % 10;
                p = p * y;
                k = k / 10;
            }
            
            if (p % t == 0) {
                return n;
            }
            
            n++; // Move to the next number
        }
    }
}
