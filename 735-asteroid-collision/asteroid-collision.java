class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer>stack=new Stack<>();
        
        for(int i=0;i<asteroids.length;i++)
        {
            boolean destroyed=false;
            while(!stack.isEmpty() && stack.peek()>0 && asteroids[i]<0)
            {
                if(stack.peek()<-asteroids[i])
                {
                    stack.pop();
                }
                else if(stack.peek()==-asteroids[i])
                {
                    stack.pop();
                    destroyed=true;
                    break;
                }
                else
                {
                    destroyed=true;
                    break;
                }
            }
            if(!destroyed)
            {
             stack.push(asteroids[i]);
            }
        }
        int[]arr=new int[stack.size()];
        for(int i=stack.size()-1;i>=0;i--)
        {
            arr[i]=stack.pop();
        }
        return arr;
    }
}