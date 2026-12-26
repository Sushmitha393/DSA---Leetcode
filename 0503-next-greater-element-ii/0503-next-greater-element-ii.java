class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int res[]=new int [nums.length*2];
        int k=0;
        for(int i=0;i<nums.length;i++){
            res[k]=nums[i];
            k++;
        }
        for(int i=0;i<nums.length;i++){
            res[k]=nums[i];
            k++;
        }
        Stack<Integer> st = new Stack<>();
        int nres[] =new int[res.length];
        for(int i=res.length-1;i>=0;i--){
            while(!st.isEmpty() && st.peek()<=res[i]){
                st.pop();

            }
            if(!st.isEmpty()){
                nres[i]=st.peek();

            }
            else{
                nres[i]=-1;
            }
            st.push(res[i]);
        }
        int last[]= new int[nums.length];
        for(int i=0;i<nums.length;i++){
            last[i]=nres[i];
        }
        return last;     
    }
}