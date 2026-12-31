class Solution {
    public String toggleCase(String s) {
        // code here
        StringBuilder sb=new StringBuilder();
        
        for(char ch:s.toCharArray()){
                sb.append((char)(ch^32));
        }
        return sb.toString();
    }
}

/*Here We check every char and do xor because there is only one bit differes there 
TC:-O(N)
SC:-O(N)*/
