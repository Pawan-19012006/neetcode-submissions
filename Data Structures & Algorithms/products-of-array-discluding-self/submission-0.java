class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] leftsum = new int[nums.length];
        int[] rightsum = new int[nums.length];
        leftsum[0] = 1;
        rightsum[nums.length-1] = 1;
        for(int i = 1; i<nums.length; i++){
            leftsum[i] = nums[i-1] * leftsum[i-1]; 
        }
        for(int i = nums.length-2; i>=0; i--){
            rightsum[i] = nums[i+1] * rightsum[i+1];
        }
        int[] product = new int[nums.length];
        for(int i = 0; i<nums.length; i++){
            product[i] = leftsum[i] * rightsum[i];
        }
        return product;
    }
}  
