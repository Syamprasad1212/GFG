class Solution {
    public int addDigits(int num) {
        if(num==0) return 0;
        if(num%9==0){
            return 9;
        }
        return num%9;
    }
}


/*SUBMITTED

Add Digits – Approach (Digital Root)
1. The final result of repeatedly adding the digits of a number until it becomes a single digit must be between 0 and 9.
2. If the given number is 0, return 0 directly.
3. For all other positive numbers, we can use the mathematical property of Digital Root.
4. If a number is divisible by 9, its final single-digit result will be 9.
5. Otherwise, taking n % 9 gives us the exact single-digit result.


0 & n = 0
9 & n mod 9 = 0
n mod 9 & {otherwise}
end{cases}


Complexity Analysis
- Time Complexity: (O(1) – We perform only a few arithmetic operations.
- Space Complexity: (O(1) – We use no extra data structures.*/
