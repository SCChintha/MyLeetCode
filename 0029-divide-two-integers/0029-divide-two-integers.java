class Solution {
    public int divide(int dividend, int divisor) {
        // Only case where result exceeds 32-bit max (2147483647)
        if (dividend == Integer.MIN_VALUE && divisor == -1) {
            return Integer.MAX_VALUE;
        }

        // True if signs differ -> final answer is negative
        boolean isNegative = (dividend < 0) ^ (divisor < 0);

        // Use long so abs(-2147483648) and doubling won't overflow
        long a = Math.abs((long) dividend);
        long b = Math.abs((long) divisor);
        int ans = 0;

        while (a >= b) {
            long chunk = b;
            int count = 1;

            // Keep doubling chunk while next double fits in remaining 'a'
            while ((chunk << 1) <= a) {
                chunk <<= 1;
                count <<= 1;
            }

            a -= chunk;
            ans += count;
        }

        return isNegative ? -ans : ans;
    }
}