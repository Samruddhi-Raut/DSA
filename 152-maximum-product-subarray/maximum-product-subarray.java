class Solution {
    public int maxProduct(int[] nums) {
        int n = nums.length;
        long prefix = 1;
        long suffix = 1;
        long maxProd = nums[0];
        for(int i=0; i < n; i++){
            prefix *= nums[i];
            suffix *= nums[n-1-i];
            
            maxProd = Math.max(maxProd, Math.max(prefix, suffix));

            if(prefix == 0){
                prefix = 1;
            }
            if(suffix == 0){
                suffix = 1;
            }
        }
        return (int) maxProd;
    }
}