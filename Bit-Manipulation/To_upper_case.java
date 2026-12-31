class Solution {
    public String toUpper(String s) {
        // code here
        StringBuilder sb=new StringBuilder();
        
        for(char ch:s.toCharArray()){
            sb.append((char)(ch&~32));
        }
        return sb.toString();
    }
}
