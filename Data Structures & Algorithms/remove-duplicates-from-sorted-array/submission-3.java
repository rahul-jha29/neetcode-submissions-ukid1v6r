 class Solution {
    public int removeDuplicates(int[] nums) {
        int k;
        int n = nums.length;
        int j =1;
        k = nums[0];
        for(int i=1; i<n; i++){
             if(k==nums[i]){
                continue;
             }
             else {
                nums[j]=nums[i];
                j++;
                k=nums[i];
             }
        }
        return j;
    }
}