class Solution {
    public int maxPoints(int[][] nums) {
        int n=nums.length;
        if(n<=2){
            return n;
        }
        int max=2;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                int count=2;
                for(int k=j+1;k<n;k++){
                    int x1=nums[j][0]-nums[i][0];
                    int x2=nums[j][1]-nums[i][1];
                    int y1=nums[k][0]-nums[i][0]; 
                    int y2=nums[k][1]-nums[i][1];
                    if(x1*y2==y1*x2){
                        count++;
                    }
                }
                max=Math.max(count,max);
            }
        }
    return max;   
    }
}