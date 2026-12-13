class Solution 
{
    public boolean checkIfPangram(String sent) 
    {
        Set<Character> set=new HashSet<>();
        for(int i=0;i<sent.length();i++)
        {
            set.add(sent.charAt(i));
        }   
        return set.size()==26;
    }
}