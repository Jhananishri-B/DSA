class Solution {
    public int evalRPN(String[] tokens) {
        int n=tokens.length;
        int ans=0;
        Stack<Integer> st=new Stack<>();
        if(n==1){
            return Integer.parseInt(tokens[0]);
        }
        for(int i=0;i<n;i++){
            if(!tokens[i].equals("+") &&
               !tokens[i].equals("-") &&
               !tokens[i].equals("*") &&
               !tokens[i].equals("/") ){
                  st.push(Integer.parseInt(tokens[i]));
               }
               else if(tokens[i].equals("+")){
                if(!st.isEmpty()){
                    int a=st.pop();
                    int b=st.pop();
                    ans=b+a;
                    st.push(ans);
                }
               }
               else if(tokens[i].equals("-")){
                if(!st.isEmpty()){
                    int a=st.pop();
                    int b=st.pop();
                    ans=b-a;
                    st.push(ans);
                }
               }
               else if(tokens[i].equals("*")){
                if(!st.isEmpty()){
                    int a=st.pop();
                    int b=st.pop();
                    ans=b*a;
                    st.push(ans);
                }
               }
               else if(tokens[i].equals("/")){
                if(!st.isEmpty()){
                    int a=st.pop();
                    int b=st.pop();
                    ans=b/a;
                    st.push(ans);
                }
               }
        }
        return ans;
    }
}