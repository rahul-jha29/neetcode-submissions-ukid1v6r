 class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n =nums.length;
        int[] ans = new int[n];
        int pro=1;
        int count = 0;
 
        for(int i=0; i<n; i++){
            if(nums[i]!=0){
                pro = pro*nums[i];
            }
            else count++;
        }
        if(count>1){
            return ans;
        }
        if(count>0){
        for(int i=0; i<n; i++){
            if(nums[i] ==0){
                ans[i]=pro;
               
            }
            
        }
        return ans;
        }
   else 
        for (int i=0; i<n; i++){
            ans[i]=pro/nums[i];
        }
        return ans ;


    }
}
 
 
 
 