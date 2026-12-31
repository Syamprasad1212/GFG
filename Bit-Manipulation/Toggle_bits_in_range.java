class Solution {
    public int toggleBits(int n, int l, int r) {
        // code here
        for(int i=l-1;i<r;i++){
            n=n^(1<<i);
        }
        return n;
    }
};

/*Here Im used loop and this starts from 1 index so i move one backward and 
first mask the pos (1<<i) using loop and do xor operation so opp bits gives one
TC:-(O(32/64))*/
