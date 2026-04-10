

class Solution {
    public List<Integer> majorityElement(int[] nums) {
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int num : nums){
            if(map.containsKey(num)){
                map.put(num, map.get(num) + 1);
            } else {
                map.put(num,1);
            }
        }

        int n = nums.length;
        List<Integer> result = new ArrayList<>();

        for(int key : map.keySet()){
            if(map.get(key) > n/3){
                result.add(key);
            }
        }

        return result;
    }
}