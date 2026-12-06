class Solution {
    public int longestSubarray(int[] arr, int k) {
        // code here
                int sum=0,len=0;
                HashMap<Integer,Integer>map=new HashMap<>();
                map.put(0,-1);
                for(int i=0;i<arr.length;i++){
                    sum+=arr[i];
                    int key=sum-k;

                    if(map.containsKey(key)){
                        int kk=map.get(key);
                        len=Math.max(len,(i-kk));
                    }
                    if(!map.containsKey(sum)){
                    map.put(sum,i);
                }
            }
            return len;
    }
}
