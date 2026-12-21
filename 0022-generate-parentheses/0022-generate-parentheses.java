class Solution 
{
    public List<String> generateParenthesis(int n) 
    {
        List<String> list=new ArrayList<>();
        StringBuilder sb=new StringBuilder();
        gen(sb, 0, 0, n, list);
        return list;
    }
    public void gen(StringBuilder current,int open,int close,int n,List<String> list)
    {
        if(current.length()==2*n)
        {
            list.add(current.toString());
            return;
        }
        if(open<n)
        {
            current.append('(');
            gen(current, open + 1, close, n, list);
            current.deleteCharAt(current.length() - 1);       
            
        }
        if(close<open)
        {
            current.append(')');
            gen(current, open, close + 1, n, list);
            current.deleteCharAt(current.length() - 1);
        }
    }
}