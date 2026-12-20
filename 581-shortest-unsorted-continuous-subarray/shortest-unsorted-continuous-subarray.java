class Solution {
    public int findUnsortedSubarray(int[] nums) {
        List<Integer> list = new ArrayList<>();
        for (int num:nums){
            list.add(num);
        }
        int start=-1;
        int end=-1;
        Arrays.sort(nums);
        for (int i=0;i<nums.length;i++){
            if (list.get(i)!=nums[i]){
                if (start==-1){
                    start=i;
                }
                end=i;
            }
        }
        if(start==-1){
            return 0;
        }
        return end-start+1;
    }
}