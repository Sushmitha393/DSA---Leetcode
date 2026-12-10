class Solution {
    public long findTheArrayConcVal(int[] nums) {
        int left =0;
        int right=nums.length-1;
        long sum=0;
        while(left<=right){
            if(left==right){
                sum=sum+nums[left];
            }
            else{
                 String res=nums[left]+""+nums[right];
                 sum=sum+Long.parseLong(res);
            }
             left++;
             right--;
        }
        return sum;    
    }
}