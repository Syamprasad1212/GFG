class Solution {
    public int largestRectangleArea(int[] h) {
        Stack<Integer>st=new Stack<>();
        int n=h.length;
        int ns[]=new int[n];
        int ps[]=new int[n];

        //For Finding Previous Smallest
        for(int i=0;i<n;i++){
            while(!st.isEmpty() && h[st.peek()]>=h[i]){
                st.pop();
            }
            if(st.isEmpty()){
                ps[i]=-1;
            }else{
                ps[i]=st.peek();
            }
            st.push(i);
        }

        st.clear();

        //For Finding nextSmallest
        for(int i=n-1;i>=0;i--){
            while(!st.isEmpty() && h[st.peek()]>=h[i]){//care ful here we re coming from back side so cond is same
                st.pop();
            }
            if(st.isEmpty()){
                ns[i]=n;
            }else{
                ns[i]=st.peek();
            }
            st.push(i);
        }

        int sum=Integer.MIN_VALUE;
        int res=0;
        for(int i=0;i<n;i++){
            sum=(ns[i]-ps[i]-1)*h[i];// Rectangle formula height*width
            res=Math.max(sum,res);
        }
        return res;
    }
}

/*Largest Rectangle in Histogram – Approach
The main idea is to find the maximum rectangular area that can be formed within the given histogram.

We know that the formula for the area of a rectangle is:

{Area} = {Height} \times \text{Width}

To calculate the maximum area for every bar, we need to find two things:
1. Previous Smaller Element (PSE): The index of the nearest smaller element on the left side of the current bar.
2. Next Smaller Element (NSE): The index of the nearest smaller element on the right side of the current bar.
We don't actually need the values of these smaller elements. We need their indexes because we use them to calculate the width.

Once we find both indexes:

3. Calculate the width using:

{Width} = NSE - PSE - 1

4. Multiply the width by the height of the current bar to calculate its rectangular area.

Area= \text{Height}[i] \times \text{Width}

5. Repeat this process for every bar and compare the areas to find the maximum rectangular area.

One important point to remember: We store the indexes of the previous and next smaller elements, not their values. This is essential for calculating the correct width.

Complexity Analysis

Assuming we use monotonic stacks to find PSE and NSE:
- Time Complexity: O(n)– Each element is pushed into and popped from the stack at most once.

- Space Complexity: O(n) – We use auxiliary arrays and a stack to store indexes.


Key intuition: For every bar, find how far it can extend towards the left and right without encountering a smaller bar. That gives us its maximum possible rectangle width.
*/
