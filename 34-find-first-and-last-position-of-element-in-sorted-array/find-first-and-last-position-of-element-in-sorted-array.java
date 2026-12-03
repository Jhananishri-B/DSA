class Solution {
    public int[] searchRange(int[] nums, int target) {
    int n=nums.length;
    int[] ans=new int[2];
    int l=0,r=n-1;
    int first=-1;
    while(l<=r){
        int mid=(l+r)/2;
        if(nums[mid]==target) {
           first=mid;
           r=mid-1;
        }
        else if(nums[mid] < target){
           l=mid+1; 
        }
        else{
            r=mid-1;
        }
    }
    int lo=0,ri=n-1;
    int last=-1;
    while(lo<=ri){
        int mid=(lo+ri)/2;
        if(nums[mid]==target){
            last=mid;
            lo=mid+1;
        }
        else if(nums[mid] < target){
            lo=mid+1;
        }
        else{
            ri=mid-1;
        }
    }
    ans[0]=first;
    ans[1]=last;
    return ans;
    }
}