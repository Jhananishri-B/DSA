class Solution {
    public int maxProduct(int[] nums) {
     int max=nums[0];
     int left=1;
     int right=1;
     for(int i=0;i<nums.length;i++){
        left*=nums[i];
        right*=nums[nums.length-i-1];
        max=Math.max(max,Math.max(left,right));
        if(left==0){
            left=1;
        }
        if(right==0){
            right=1;
        }
     }      
     return max;
    }
}