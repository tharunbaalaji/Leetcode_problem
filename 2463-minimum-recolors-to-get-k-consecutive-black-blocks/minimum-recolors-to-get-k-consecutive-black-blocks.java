class Solution {
    public int minimumRecolors(String blocks, int k) {
        Map<Character,Integer>map=new HashMap<>();
        for(int i=0;i<k;i++)
        {
           map.put(blocks.charAt(i),map.getOrDefault(blocks.charAt(i),0)+1);
        }
        int min=map.getOrDefault('W',0);
        int left=0;
        for(int i=k;i<blocks.length();i++)
        {
            map.put(blocks.charAt(i),map.getOrDefault(blocks.charAt(i),0)+1);
            map.put(blocks.charAt(left),map.getOrDefault(blocks.charAt(left),0)-1);
            left++;
            min=Math.min(min,map.getOrDefault('W',0));
        }
        return min;
        
    }
}