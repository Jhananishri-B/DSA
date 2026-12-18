class Solution:
    def sortArray(self, nums: list[int]) -> list[int]:
        mid=len(nums)//2
        ans=[]
        if(len(nums)<=1):
            return nums # base case            
        left=self.sortArray(nums[:mid])
        right=self.sortArray(nums[mid:]) # recursive calls, if not needed divide inside the loop , until atmost one element in present after each division
        i=0
        j=0
        while(i<len(left) and j<len(right)):
            if left[i]<right[j]:
                ans.append(left[i])
                i+=1
            else:
                ans.append(right[j])
                j+=1
        while(i<len(left)):
            ans.append(left[i])
            i+=1
        while(j<len(right)):
            ans.append(right[j])
            j+=1  
        return ans
 



  

        