class Solution {
    public boolean validPalindrome(String s) {
        char[] a = s.toCharArray();
        int left = 0;
        int right = s.length()-1;
        while(left<right){
            if(a[left]!= a[right]){
                return isPalindrome(a,left+1,right)|| isPalindrome(a,left,right-1);
            }
            left++;
            right--;
        }
        return true;
    }
    public boolean isPalindrome(char[] a, int left, int right) {
    while (left < right) {
        if (a[left] != a[right]) {
            return false;
        }
        left++;
        right--;
    }
    return true;
}
}