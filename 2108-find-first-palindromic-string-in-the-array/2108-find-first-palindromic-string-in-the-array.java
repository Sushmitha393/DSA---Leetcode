class Solution {
    public String rev(String s){
        String res="";
        for(int i=0;i<s.length();i++){
            res=s.charAt(i)+res;
        }
        return res;
    }
    public String firstPalindrome(String[] words) {
        String res="";
        for(int i=0;i<words.length;i++){
            String  rev=rev(words[i]);
            if(rev.equals(words[i])){
                res=words[i];
                break;

            }
        }
        return res;
        
    }
}