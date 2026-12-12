class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int n=numbers.length-1;
        int left=0;
        int right=n;
        while(left<right){
            int sum=numbers[left] + numbers[right];
            if(sum == target){
                return new int[]{left+1,right+1};
            }else if(sum>target){
                right--;
            }else{
               left++;
            }
        }
        return new int[]{};
    }
}