class Solution {
    public int[] sortedSquares(int[] nums) {
        int left=0;
        int right=nums.length-1;
        int i=nums.length-1;
        int[] arr = new int[nums.length];
        while(i>=0){
            if(Math.abs(nums[left])<=Math.abs(nums[right])){
                arr[i--]=nums[right]*nums[right];
                right--;
            }
            else{
                arr[i--]=nums[left]*nums[left];
                left++;
            }
        }
        return arr;
    }
}