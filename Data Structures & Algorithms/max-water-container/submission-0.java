class Solution {
    public int maxArea(int[] heights) {
        int i = 0;
        int j = heights.length - 1;
        int res = 0;
        while(i<j){
            int index = j - i;
            int min = Math.min(heights[i],heights[j]);
            int product = index * min;
            res = Math.max(res, product);
            if(heights[i]<=heights[j]){
                i++;
            }else{
                j--;
            }
        }
        return res;
    }
}
