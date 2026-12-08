class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n=nums.length;
        int[] ans=new int[2];
        int l=0;
        int r=n-1;
        while(l<r){
            if(nums[l]+nums[r]==target){
                ans[0]=l+1;
                ans[1]=r+1;   
                break;             
            }
            else if(nums[l]+nums[r]<target){
                l++;
            }
            else if(nums[l]+nums[r]>target){
                r--;
            }
        }
        return ans;
    }
}