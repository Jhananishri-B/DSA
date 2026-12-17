class Solution {
    public int minSwaps(int[] nums) {
        int n=nums.length;
        int ones=0;
        for(int i=0;i<n;i++){
            if(nums[i]==1){
                ones++;
            }            
        }
        if(n==ones || ones==0){
            return 0;
        }
        int[] arr=new int[n*2];
        for(int i=0;i<n;i++){
            arr[i]=nums[i];
            arr[i+n]=nums[i];
        }
        int count=0;
        for(int i=0;i<ones;i++){
            if(arr[i]==1){
                count++;
            }
        }    
        int max=count;
        for(int i=ones;i<n*2;i++){
            if(arr[i]==1){
                count++;
            }
            if(arr[i-ones]==1){
                count--;
            }
            max=Math.max(count,max);
        }    
        return ones-max;
    }
}