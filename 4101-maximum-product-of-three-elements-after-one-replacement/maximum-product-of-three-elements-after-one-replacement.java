class Solution {
    public long maxProduct(int[] nums) {
        long max=0;
        long sec=0;
        int n=nums.length;
        for(int i=0;i<n;i++){
            int val=Math.abs(nums[i]);
            if(val>max){
                sec=max;
                max=val;
            }else if(val>sec){
                sec=val;
            }
        }
       return max*sec*100000L;
    }
}