class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer>stack=new Stack<>();
        int res=0;
        for(int i=0;i<tokens.length;i++)
        {
            if(!tokens[i].equals("+")&&!tokens[i].equals("-")&&!tokens[i].equals("*")&&!tokens[i].equals("/"))
            {
                stack.push(Integer.parseInt(tokens[i]));
            }
            else
            {
                if(tokens[i].equals("+"))
                {
                  res  =stack.pop()+stack.pop();
                  stack.push(res);
                }
                else if(tokens[i].equals("-"))
                {
                    int b=(stack.pop());
                    int a=(stack.pop());
                     res=a-b;
                     stack.push(res);
                }
                else if(tokens[i].equals("*"))
                {
                    res=1;
                    res=stack.pop()*stack.pop();
                    stack.push(res);
                }
                else if(tokens[i].equals("/"))
                {
                    res=1;
                    int divisor=(stack.pop());
                    int dividend=(stack.pop());
                    res=dividend/divisor;
                    stack.push(res);
                }
            }
        }
        return stack.peek();
        
    }
}