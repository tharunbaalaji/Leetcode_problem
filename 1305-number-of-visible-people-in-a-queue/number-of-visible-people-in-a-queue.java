class Solution {
    public int[] canSeePersonsCount(int[] heights) {
        int n=heights.length;
        Stack<Integer>stack=new Stack<>();
        int[]arr=new int[n];
        for(int i=n-1;i>=0;i--)
        {
            int count=0;
            while(!stack.isEmpty() && heights[i]>=heights[stack.peek()])
            {
                stack.pop();
                count++;
            }
            if(!stack.isEmpty())
            {
                count++;
            }
            arr[i]=count;
            stack.push(i);
        }
        return arr;
        
    }
}