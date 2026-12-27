class Solution {
    public int calPoints(String[] s) {
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<s.length;i++){          
            if(s[i].equals("D")){
                int x=2*st.peek();
                st.push(x);
            }
            else if(s[i].equals("C")){
                st.pop();
            }
            else if(s[i].equals("+")){
                int a=st.pop();
                int b=st.pop();
                st.push(b);
                st.push(a);
                st.push(a+b);
            }
            else{
                st.push(Integer.parseInt(s[i]));
            }
        }
        int sum=0;
        while(!st.isEmpty()){
            sum+=st.pop();
        }
        return sum;
    }
}