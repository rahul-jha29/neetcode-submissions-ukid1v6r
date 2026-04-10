 

class Solution {
    public int longestConsecutive(int[] nums) {

        if(nums.length == 0) return 0;

        Arrays.sort(nums);

        int max = 1;
        int length = 1;

        for(int i = 1; i < nums.length; i++){

            if(nums[i] == nums[i-1]){
                continue; // ignore duplicates
            }

            if(nums[i] == nums[i-1] + 1){
                length++;
            }
            else{
                max = Math.max(max, length);
                length = 1;
            }
        }

        return Math.max(max, length);
    }
}