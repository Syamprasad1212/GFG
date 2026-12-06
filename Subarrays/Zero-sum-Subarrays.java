class Solution {
    public int findSubarray(int[] arr) {
        // code here
        int sum=0,count=0;
        HashMap<Integer,Integer>map=new HashMap<>();
        map.put(0,1);
        for(int num:arr){
            sum+=num;
            
            if(map.containsKey(sum)){
                count+=map.get(sum);
            }
            map.put(sum,map.getOrDefault(sum,0)+1);
        }
        return count;
    }
}
/*Solved using prefixsum and hashing technique and basically it checks like 
if prefix appear again that means the between subarray is 0*/
