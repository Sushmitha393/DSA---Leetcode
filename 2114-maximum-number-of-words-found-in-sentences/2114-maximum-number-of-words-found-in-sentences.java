class Solution {
    public int mostWordsFound(String[] sentences) {
        int count=0;
        int max=0;
        for(String s:sentences){
            count=0;
            String[] res=s.split(" ");
            for(String inner:res){
                count++;
            }
            max=Math.max(count,max);
            
        }
        return max;
        
    }
}