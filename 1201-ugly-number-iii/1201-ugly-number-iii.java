class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long lcm1 = lcm(a,b);
        long lcm2 = lcm(a,c);
        long lcm3 = lcm(b,c);
        long lcm4 = lcm(lcm1,c);

        long low = 1, high = 2000000000L;

        while(low < high) {
            long mid = low + (high-low)/2;

            long count = mid/a + mid/b + mid/c
                       - mid/lcm1 - mid/lcm2 - mid/lcm3
                       + mid/lcm4;

            if(count < n)
                low = mid+1;
            else
                high = mid;
        }

        return (int)low;
    }

    public long gcd(long a, long b) {
        while(b != 0) {
            long temp = b;
            b = a%b;
            a = temp;
        }
        return a;
    }

    public long lcm(long a, long b) {
        return (a/gcd(a,b))*b;
    }
}