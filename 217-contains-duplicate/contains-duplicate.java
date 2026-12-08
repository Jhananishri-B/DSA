// class Solution {
//     public boolean containsDuplicate(int[] nums) {
//         HashSet<Integer> set = new HashSet<>();
//         for(int i:nums){
//             set.add(i);
//         }
//         int sl=set.size();
//         int nl=nums.length;
//         return sl!=nl;        
//     }
// }

class Solution {
    public boolean containsDuplicate(int[] nums) {        
       Arrays.sort(nums);   
        for(int i=1;i<nums.length;i++){
            if(nums[i]==nums[i-1]){
                return true;
            }
        }
        return false;
    }
}
