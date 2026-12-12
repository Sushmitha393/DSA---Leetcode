class Solution {
    public boolean checkIfExist(int[] arr) {
        HashSet<Integer> set= new HashSet<>();
        boolean istrue=false;
        for(int i=0;i<arr.length;i++){
            int req=2*arr[i];
            if(set.contains(req) || (set.contains(arr[i]/2)) && (arr[i]%2==0)){
                istrue=true;
            }
            else{
                set.add(arr[i]);
            }
            

        }
        return istrue;
        
    }
}