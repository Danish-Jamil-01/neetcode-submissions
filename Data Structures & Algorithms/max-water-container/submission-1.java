class Solution {
    public int maxArea(int[] heights) {
        int n = heights.length;

        int max = 0;

        int i = 0;
        int j = n-1;

        while(i < j)
        {
            int l = j-i;
            int b = Math.min(heights[i], heights[j]);
            int area = l*b;
            max = Math.max(max, area);
            if(heights[i]<heights[j])
            i++;
            else if(heights[i]>heights[j])
            j--;
            else
            {
                i++;
                j--;
            }
        }
        return max;
    }
}
