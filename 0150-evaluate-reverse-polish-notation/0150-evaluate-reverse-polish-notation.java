class Solution 
{
    public int evalRPN(String[] t) 
    {
        Stack<Integer> st=new Stack<>();
        for(String c:t)    
        {
            if(c.equals("+"))
            {
                st.push(st.pop()+st.pop());
            }
            else if(c.equals("-"))
            {
                int s=st.pop();int f=st.pop();
                st.push(f-s);
            }
            else if(c.equals("*"))
            {
                st.push(st.pop() *st.pop());
            }
            else if(c.equals("/"))
            {
                int s=st.pop();int f=st.pop();
                st.push(f/s);
            }
            else
            {
                st.push(Integer.parseInt(c));
            }
        }
        return st.peek();
    }
}