class Solution {
    public boolean isHappy(int n) {
        int d=0;
        int org=n;
        int ans=0;
        HashSet<Integer> set=new HashSet<>();
        while(n!=1 && !set.contains(n))
        {
            set.add(n);
            ans=0;
            while(n!=0){
            d=n%10;
             ans=ans+d*d;
            n/=10;
        }
        n=ans;
        }
        return n==1;
    }
}
