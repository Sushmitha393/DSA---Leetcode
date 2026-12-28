class Solution {

    public boolean isvowel(char ch){
        return "aeiouAEIOU".indexOf(ch)!=-1;
    }
    public String reverseVowels(String s) {
        int left = 0;
        int right = s.length() - 1;
        char[] arr = s.toCharArray();
        while (left <= right) {
            char ch1 = arr[left];
            char ch2 = arr[right];

            if (!isvowel(ch1)) {
                left++;
            } 
            else if (!isvowel(ch2)) {
                right--;
            }
             else {

                char temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;

                left++;
                right--;
            }
        }
        return new String(arr);

    }
}