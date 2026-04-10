 class Solution {

    public int[] maxSlidingWindow(int[] nums, int k) {

        int n = nums.length;
        int[] output = new int[n - k + 1];

        int max = nums[0];
 
        for(int i = 0; i < k; i++){
            if(nums[i] > max){
                max = nums[i];
            }
        }

        output[0] = max;

    
        for(int i = 1; i <= n - k; i++){

            int low = i;
            int high = i + k - 1;

            if(nums[high] >= max){
                max = nums[high];
            }
            else{
                max = maxElement(nums, low, k);
            }

            output[i] = max;
        }

        return output;
    }

    private int maxElement(int[] nums, int start, int k){

        int max = nums[start];

        for(int i = start; i < start + k; i++){
            if(nums[i] > max){
                max = nums[i];
            }
        }

        return max;
    }
}