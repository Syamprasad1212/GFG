class Solution {
    public ArrayList<Integer> preGreaterEle(int[] arr) {
        // code here
        Stack<Integer>st=new Stack<>();
        ArrayList<Integer>num=new ArrayList<>();
        int n=arr.length;
        
        for(int i=0;i<n;i++){
            while(!st.isEmpty()&&st.peek()<=arr[i]){
                st.pop();
            }
            if(st.isEmpty()){
                num.add(-1);
            }else{
                num.add(st.peek());
            }
            st.push(arr[i]);
        }
        return num;
    }
}
