class Solution
{
    public int calPoints(String[] op) 
    {
        Stack <Integer> st=new Stack<>();
        for(int i=0;i<op.length;i++)
        {
            String str=op[i];
            if(str.equals("+"))
            {
                int a=st.pop();int b=st.peek();
                int sum=a+b;
                st.push(a);
                st.push(a+b);
            }
            else if(str.equals("D"))
            {
                int a=st.peek();
                st.push(a*2);
            }
            else if(str.equals("C"))
            {
                st.pop();
            }
            else
            {
                st.push(Integer.parseInt(str));
            }
        }
        int ans=0;
        for(int i=0;i<st.size();i++)
        {
            ans+=st.get(i);
        }

        return ans;
    }
}