class Solution {
    public int alternateDigitSum(int n) {
        int org=n;
        int count=0;
        int ans=0;
        int t=0;
        while(n!=0)
        {
            count++;
            n/=10;
        }
        if(count%2!=0)
        {
            while(org!=0)
            {
                
                int d=org%10;

                if(t%2==0)
                ans=ans+d;            
                else
                 ans=ans-d;

                t++;
                org/=10;

            }
        }
        else{
            while(org!=0){
                
                int d=org%10;

                if(t%2==0)
                ans=ans-d;            
                else
                 ans=ans+d;

                t++;
                org/=10;

            }
        }
        return ans;
    }
}
