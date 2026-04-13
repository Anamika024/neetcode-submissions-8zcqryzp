class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> st = new Stack<>();
        String op = "+-*/";
        for(String s : tokens) {
            if(op.contains(s)) {
                int b = st.pop();
                int a = st.pop();
                System.out.println(a + " " + b); 
                if(s.equals("+")) {
                   st.push(a+b);
                }else if(s.equals("-")) {
                    st.push(a-b);
                }else if(s.equals("*")) {
                    st.push(a*b);
                }else {
                    st.push(a/b);
                }
            } else {
                st.push(Integer.parseInt(s));
            }
            // System.out.println(st.peek());
        }
        return st.pop();
    }
}
