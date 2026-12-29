class Solution {
    public int findUnsortedSubarray(int[] nums) {
        int min=Integer.MAX_VALUE;
        int max=Integer.MIN_VALUE;
        int l=-1;int r=-1;
        for(int i=0;i<nums.length;i++){
            max=Math.max(nums[i],max);
            if(nums[i]<max) r=i;
        }for(int i=nums.length-1;i>=0;i--){
            min=Math.min(nums[i],min);
            if(nums[i]>min) l=i;
        }return r==-1?0:r - l + 1;
    }
}