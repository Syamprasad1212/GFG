class Solution {
    public int number(int n){
            int sum=0;
            while(n>0){
                int sq=n%10;
                sum+=sq*sq;
                n=n/10;
            }
        return sum;
    }
    public boolean isHappy(int n) {
        int s=n;
        int f=n;
        while(true){
            s=number(s);
            f=number(number(f));
            if(f==1) return true;
            
            if(f==s){break;}
        }
        return false;
    }
}

/*SUBMITTED

Happy Number – Approach
1. First, extract each digit from the given number.
2. Find the square of each digit and calculate their sum.
3. Repeat this process by replacing the number with the sum of the squares of its digits.
4. Use Slow and Fast Pointers (Floyd's Cycle Detection Algorithm):
   - The slow pointer moves one step at a time.
   - The fast pointer moves two steps at a time.
5. If the fast pointer reaches 1, the given number is a Happy Number.
6. If the slow and fast pointers meet at a number other than 1, a cycle is detected. This means the number is not a Happy Number.
Complexity Analysis
- Time Complexity: O(log n) per digit-square calculation, with cycle detection requiring multiple iterations. More precisely, the overall complexity is O(log n) for a fixed-width integer domain.
- Space Complexity: O(1), because we only use two pointers and a few variables without storing elements in an extra data structure.*/
