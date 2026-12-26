class Solution {

    int search(String pat, String txt) {
        int p1=pat.length();
        int t1=txt.length();
        int count=0;
        int p[]=new int[26];
        for(int i=0;i<p1;i++){
            p[pat.charAt(i)-'a']++;
        }
        int t[]=new int[26];
        for(int j=0;j<p1;j++){
                t[txt.charAt(j)-'a']++;
            }
            
        for(int i=0;i<=t1-p1;i++){
            Boolean f=true;
            for(int k=0;k<26;k++){
                if(!(p[k]==t[k])){
                    f=false;
                    break;
                }
            }
            t[txt.charAt(i)-'a']--;
            
            if(i+p1<t1){
                t[txt.charAt(i+p1)-'a']++;
            }
            if(f){
                count++;
            }
        }
        return count;
    }
}

/*Approach: Sliding Window + Frequency Array
  1. First, calculate the length of the target pattern (pat).
  2. Create a frequency array of size 26 to store the frequency of each character in the pattern.
  3. Create another frequency array of size 26 to store the frequency of the initial window of the bigger string (txt), whose size is equal to the pattern length.
  4. Compare both frequency arrays to check whether the current window is an anagram.
  5. Slide the window by:
     - Decreasing the frequency of the leftmost (outgoing) character.
     - Increasing the frequency of the next (incoming) character.
  6. Keep checking the frequency arrays until you reach the end of the bigger string.
  7. Whenever both frequency arrays match, increment the count.
  Complexity Analysis:
  - Time Complexity: O(N × 26) = O(N), where N is the length of txt. Each window comparison takes O(26), and there are at most N windows.
  - Space Complexity: O(26) + O(26) = O(1), since we use two fixed-size frequency arrays.*/
