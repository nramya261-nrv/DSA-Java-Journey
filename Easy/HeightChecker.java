class Solution {
    public int heightChecker(int[] heights) {
        int temp=0;
        int[] arr=new int[heights.length];
          for(int i=0;i<arr.length;i++)
        {
            arr[i]=heights[i];
        }
        for(int i=0;i<heights.length;i++)
        {
            for(int j=i+1;j<heights.length;j++)
            {
                if(heights[i]>heights[j])
                {
                  temp=heights[i];
                  heights[i]=heights[j];
                  heights[j]=temp;
                }
            }
        }
       
        int count=0;
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]!=heights[i])
            {
                count++;
            }
        }
           return count;
    }
}
