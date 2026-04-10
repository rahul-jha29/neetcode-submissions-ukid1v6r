 class Solution {
    public int findMin(int[] nums) {

        int n = nums.length;
        int t = 0;

        for(int i = 1; i < n; i++){
            if(nums[i] < nums[i - 1]){
                t = i;
                break;
            }
        }

        int min = Math.min(nums[0], nums[t]);
        return min;
    }
}