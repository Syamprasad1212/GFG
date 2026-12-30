class Solution {
    int replaceBit(int n, int k) {
        // code here
        int tb=32-Integer.numberOfLeadingZeros(n);
        if(k>tb || k<1) return n;
        int shift=tb-k;
        n=n&(~(1<<shift));
        return n;
    }
}
