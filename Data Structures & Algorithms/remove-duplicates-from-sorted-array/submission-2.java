 
class Solution {
    public int removeDuplicates(int[] nums) {

       LinkedHashMap<Integer,Integer> map = new LinkedHashMap<>();
        int k = 0;

        for(int num : nums){
            if(!map.containsKey(num)){
                map.put(num,1);
                k++;
            }
        }

        int i = 0;
        for(int key : map.keySet()){
            nums[i] = key;
            i++;
        }

        return k;
    }
}