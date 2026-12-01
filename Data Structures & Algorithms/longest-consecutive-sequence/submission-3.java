class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums.length==0){
            return 0;
        }
        int count = 0;
        Set<Integer> set = new HashSet<>();
        for(int i : nums){
            set.add(i);
        }

        for(int i = 0; i<nums.length; i++){
            int num = nums[i];
            if(!set.contains(num-1)){
                int innercount = 1;
                while(set.contains(num+1)){
                    num = num + 1;
                    innercount++;
                }
                count = Math.max(count, innercount);
            }
        }

        return count;
    }
}
