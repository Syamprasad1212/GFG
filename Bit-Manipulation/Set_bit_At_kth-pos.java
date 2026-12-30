class Solution {
    static int setKthBit(int n, int k) {
        // code here
        n|=(1<<k);
        return n;
        
        /*Here We use postinal bit-Masking and Or operator 
        1<<pos[1,2,3..] it makes only that bit to set and all other 
        to unset and later we do 'Or ' Operation so give got the answer*/
    }
}
