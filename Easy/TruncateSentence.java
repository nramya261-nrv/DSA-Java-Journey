class Solution {
    public String truncateSentence(String s, int k) {
        String ans="";
        int count=0;
        for(int i=0;i<s.length();i++)
        {
            
            char ch=s.charAt(i);
            if(ch==' ')
            {
                count++;
            }
            if(count<k)
            ans=ans+ch;
            else
            break;
        }
        return ans;
    }
}
