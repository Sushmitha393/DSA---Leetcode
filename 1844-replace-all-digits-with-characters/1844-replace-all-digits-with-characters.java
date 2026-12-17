class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb= new StringBuilder();
        char[] arr=s.toCharArray();
        for(int i=0;i<arr.length;i++){
            if(i%2==0){
               sb.append(arr[i]);
            }
            else{
                
                 int shift=arr[i]-'0';
                sb.append((char)(arr[i-1]+shift));
            }
        }
        return sb.toString();

        
    }
}