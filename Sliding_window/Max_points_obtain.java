class Solution {
    public int maxScore(int[] c, int k) {
        int n=c.length;
        int ts=0;
        for(int i=0;i<n;i++){
            ts+=c[i];
        }
        int ws=0;
        int wsize=n-k;
        for(int i=0;i<n-k;i++){
            ws+=c[i];
        }

        int maxsum=ts-ws;
        for(int i=wsize;i<n;i++){
            ws=ws-c[i-wsize]+c[i];//removing previous ele and adding curr ele

            int curr_sum=ts-ws;
            maxsum=Math.max(maxsum,curr_sum);
        }
        return maxsum;

    }
}


/*Approach: Fixed-Size Sliding Window
1. We are given an array and an integer k, representing the number of cards we need to pick.
2. We can pick cards only from either the beginning or the end of the array, and we must pick exactly k cards.
3. To solve this, we use a fixed-size sliding window of size n - k, where n is the total number of elements in the array.
4. The idea is that after picking k cards from both ends, the remaining elements will always form a contiguous subarray in the middle.
5. First, calculate the total sum of the array.
6. Then, calculate the sum of the initial window and slide it across the array.
7. In every iteration, subtract the current window sum from the total array sum to get the sum of the elements outside the window.
8. Keep updating the maximum outside sum as the window moves.
9. Finally, return the maximum sum obtained, which represents the maximum points we can collect by picking exactly k cards from either end.
Complexity Analysis
- Time Complexity: \(O(n)\) – We traverse the array to calculate the total sum, initial window sum, and slide the window.
- Space Complexity: \(O(1)\) – We use only a few extra variables without creating any additional data structures.*/
