 class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {

        int k = 0;
        int l = 0;
        int i = 0;

        int[] copy = new int[m + n];

        while(k < m && l < n){

            if(nums1[k] < nums2[l]){
                copy[i] = nums1[k];
                k++;
            }
            else{
                copy[i] = nums2[l];
                l++;
            }

            i++;
        }

        while(k < m){
            copy[i] = nums1[k];
            k++;
            i++;
        }

        while(l < n){
            copy[i] = nums2[l];
            l++;
            i++;
        }

        for(int j = 0; j < m + n; j++){
            nums1[j] = copy[j];
        }
    }
}
