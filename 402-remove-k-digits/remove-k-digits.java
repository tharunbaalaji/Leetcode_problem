class Solution {
    public String removeKdigits(String num, int k) {
        Stack<Integer>stack=new Stack<>();
        for(int i=0;i<num.length();i++)
        {
            int digit=num.charAt(i)-'0';
            while(!stack.isEmpty()&&k>0&&stack.peek()>digit)
            {
                stack.pop();
                k--;
            }
            stack.push(digit);
        }
        while( !stack.isEmpty()&&k>0)
        {
            stack.pop();
            k--;
        }
        StringBuilder sb=new StringBuilder();
        int n=stack.size();
        for(int i=0;i<n;i++)
        {
            sb.append(stack.pop());
        }
        sb.reverse();
        int i=0;
        while(i<sb.length()&&sb.charAt(i)=='0')
        {
            
                i++;
        }
        sb=new StringBuilder(sb.substring(i));
        return (sb.length()!=0)?sb.toString():"0";
        
    }
}