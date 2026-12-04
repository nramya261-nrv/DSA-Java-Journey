
class Solution {
    public int countEven(int num) {
        int count=0;
        int ans=0;
        int temp=0;
        for(int i=1;i<=num;i++)
        {
            temp=i;
            ans=0;
            while(temp!=0)
            {
               int d=temp%10;
                ans=ans+d;
                temp/=10;
            }
            if(ans%2==0)
            {
                count++;
            }
        }
        return count;
    }
}
