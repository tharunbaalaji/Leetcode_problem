class Solution {
    public String simplifyPath(String path) {
        Stack<String >stack=new Stack<>();
        String[]words=path.split("/");
        for(int i=0;i<words.length;i++)
        {
            
             if(words[i].isEmpty()||words[i].equals("."))
            {
                continue;
            }
            if(words[i].equals(".."))
            {
                if(!stack.isEmpty())
                stack.pop();
                
            }
           
            else
            {
             stack.push(words[i]);
            }
        }
        int n=stack.size();
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<n;i++ )
        {
            sb.insert(0,"/"+stack.pop());
        }
        
        return (sb.length()==0)?"/":sb.toString();
        
    }
}