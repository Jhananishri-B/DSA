class Solution {
    public List<String> summaryRanges(int[] nums) {
        List<String> list=new ArrayList<>();
        int n=nums.length;
        if(n==0){
            return list;
        }
        int start=nums[0];
        for(int i=1;i<n;i++){
            long diff=(long)nums[i]-nums[i-1];
            if(diff>1){
                if(start==nums[i-1]){
                    list.add(start+"");                    
                }
                else{
                    list.add(start+"->"+nums[i-1]);
                }
                start=nums[i];
            }
        }
        if(start==nums[n-1]){
            list.add(start+"");
        }
        else{
            list.add(start+"->"+nums[n-1]);
        }
        return list;     
    }
}