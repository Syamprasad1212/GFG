class Solution {
    public static ArrayList<Integer> prevSmaller(int[] arr) {
        Stack<Integer>st=new Stack<>();
                ArrayList<Integer>a=new ArrayList<>();
                int n=arr.length;
                for(int i=0;i<n;i++){
                    while(!st.isEmpty() && st.peek()>=arr[i]){
                        st.pop();
                    }
                    if(st.isEmpty()){
                        a.add(-1);
                    }else{
                        a.add(st.peek());
                    }
                    st.push(arr[i]);
                }
                return a;
        
    }
}
