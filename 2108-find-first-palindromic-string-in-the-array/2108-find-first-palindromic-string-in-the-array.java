class Solution 
{
    public String firstPalindrome(String[] words) 
    {
        String ans; 
        for(int i=0;i<words.length;i++)
        {
            int start=0,end=words[i].length()-1;

            while(start<end)
            {
                if(words[i].charAt(start)!=words[i].charAt(end))
                {
                    break;
                }
                start++;
                end--;
            }

            if(start>=end)
            {
                return words[i];
            }
        }
        return "";
    }
}