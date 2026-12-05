class Solution {
    public int findSpecialInteger(int[] arr) {
        int limit=arr.length/4;
        int count=0;
        int ans=0;
        for(int i=0;i<arr.length;i++)
        {
            count=0;
            
            for(int j=i+1;j<arr.length;j++)
            {
              if(arr[i]==arr[j])
              {
                     count++;
              }
            }
            if(count>=limit)
            {
                ans=arr[i];
            }
     
        }
        return ans;
    }
}
