class Solution {
    public ArrayList<Integer> calculateSpan(int[] prices) {
        // code here
        Stack<Integer>st=new Stack<>();
               int n=prices.length;
                ArrayList<Integer>res=new ArrayList<>();
               for(int i=0;i<n;i++){
                   while(!st.isEmpty()&&prices[st.peek()]<=prices[i]){
                       st.pop();
                   }
                   if(st.isEmpty()){
                       res.add(i+1);
                   }else{
                       res.add(i-st.peek());
                   }
                   st.push(i);
               }

               return res;
    }
}
