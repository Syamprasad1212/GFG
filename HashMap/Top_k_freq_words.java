class Solution {
    public ArrayList<Integer> topKFreq(int[] arr, int k) {
        // Code here
        HashMap<Integer,Integer>map=new HashMap<>();
           ArrayList<Integer>res=new ArrayList<>();
    
           for(int word:arr){
               map.put(word,map.getOrDefault(word,0)+1);
           }
           List<Map.Entry<Integer,Integer>>list=new ArrayList<>(map.entrySet());
    
           list.sort((a,b)->{
               if(!a.getValue().equals(b.getValue())){
                   return b.getValue()-a.getValue();
               }
               return Integer.compare(b.getKey(),a.getKey());
           });
    
           for(int i=0;i<k;i++){
               res.add(list.get(i).getKey());
           }
           return res;
    }
}

/*used custom comparator and entryset because hashmap not supports sorting*/
