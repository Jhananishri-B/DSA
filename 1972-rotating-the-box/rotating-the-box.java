class Solution {
    public char[][] rotateTheBox(char[][] arr) {
        int m=arr.length;
        int n=arr[0].length;        
        for(int i=0;i<m;i++){
            int empty=n-1;
            for(int j=n-1;j>=0;j--){
                if(arr[i][j]=='*'){
                    empty=j-1;
                }
                else if(arr[i][j]=='#'){
                    arr[i][j]='.';
                    arr[i][empty]='#';
                    empty--;
                }
            }
        }   
        char[][] ans=new char[n][m];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                ans[j][m-i-1]=arr[i][j];
            }
        }  
        return ans;           
    }
}