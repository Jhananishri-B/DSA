class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for(int i:nums){
            set.add(i);
        }
        int sl=set.size();
        int nl=nums.length;
        return sl!=nl;        
    }
}