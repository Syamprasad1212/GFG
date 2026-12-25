class Solution {
    static List<Integer> firstNegInt(int arr[], int k) {
        // code here
        int n = arr.length;
       List<Integer> res = new ArrayList<>();
       Deque<Integer> dq = new ArrayDeque<>();
       
       for(int i=0;i<n;i++){
           if(arr[i]<0){
               dq.addLast(i);
           }
           
           if(!dq.isEmpty() && dq.peekFirst()<=i-k){
               dq.removeFirst();
           }
           
           if(i>=k-1){
               if(dq.isEmpty()){
                   res.add(0);
               }else{
                   res.add(arr[dq.peekFirst()]);
               }
           }
       }
       return res;
        
    }
}

/*First Solved using subarray fixed size then solved by deque */
