class Solution {
    public String reverseVowels(String s) {
        
        char[] a = s.toCharArray();
        int left = 0;
        int right = s.length()-1;

        while(left<right){
            while(left < right && "aeiouAEIOU".indexOf(a[left])== -1){
                left++;
            }
            while(left<right && "aeiouAEIOU".indexOf(a[right])== -1){
                right--;
            }
        
        char temp = a[right];
        a[right] = a[left];
        a[left] = temp;
        left++;
        right--;
        }
        return new String(a);
    }
}