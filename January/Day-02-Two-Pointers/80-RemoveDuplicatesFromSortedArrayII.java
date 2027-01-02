class Solution {
    public int removeDuplicates(int[] nums) {
        if(nums.length==0){
            return 0;
        }
        int left=0;
        int right=1;
        int count=0;
        while(right<nums.length){
            if(nums[left]==nums[right] && count==0){
                nums[left+1]=nums[right];
                left++;
                right++;
                count=1;
            }
            else if(nums[left]==nums[right] && count==1){
                right++;
            }
            else{
                nums[left+1]=nums[right];
                count=0;
                left++;
                right++;
            }
        }
        return left+1;
    }
}