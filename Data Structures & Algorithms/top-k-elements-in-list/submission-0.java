  
class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        HashMap<Integer,Integer> map = new HashMap<>();

         
        for(int num : nums){
            if(map.containsKey(num)){
                map.put(num, map.get(num) + 1);
            }
            else{
                map.put(num, 1);
            }
        }

        int[] result = new int[k];
        int index = 0;
 
        while(k > 0){

            int maxKey = 0;
            int maxFreq = 0;

             
            for(int key : map.keySet()){
                if(map.get(key) > maxFreq){
                    maxFreq = map.get(key);
                    maxKey = key;
                }
            }

             
            result[index] = maxKey;
            index++;

        
            map.remove(maxKey);

            k--;
        }

        return result;
    }
}