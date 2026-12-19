class Solution {
    public int largestRectangleArea(int[] heights) {
        int n=heights.length;
        Stack<Integer>stack=new Stack<>();
        
        int[]arr1=new int[n];
        int[]arr2=new int[n];
        for(int i=0;i<n;i++)
        {
            while(!stack.isEmpty() && heights[stack.peek()]>=heights[i])
            {
                stack.pop();
            }
            if(stack.isEmpty())
            {
                arr1[i]=-1;
            }
            else
            {
                arr1[i]=stack.peek();
            }
            stack.push(i);
        
        }
        stack.clear();
        for(int i=n-1;i>=0;i--)
        {
            while(!stack.isEmpty() && heights[stack.peek()]>=heights[i])
            {
                stack.pop();
            }
            if(stack.isEmpty())
            {
                arr2[i]=n;
            }
            else
            {
                arr2[i]=stack.peek();
            }
            stack.push(i);
        }
        int area=0;
        int maxarea=0;
        for(int i=0;i<n;i++)
        {
            area=heights[i]*(arr2[i]-arr1[i]-1);
            maxarea=Math.max(maxarea,area);
        }
        return maxarea;
        
    }
}