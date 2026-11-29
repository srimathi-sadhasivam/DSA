class Solution {
    public String reverseVowels(String s) {
        int count =0;
        char[] arr = s.toCharArray();
        char[] vowel = new char[s.length()];
        
        for(int i=0;i<arr.length;i++){
            if("aeiouAEIOU".indexOf(arr[i])!=-1){
                vowel[count] = arr[i];
                count++;
            }
        }
        int j = count -1;
        for(int i=0;i<arr.length;i++){
            if("aeiouAEIOU".indexOf(arr[i]) != -1){
                arr[i] = vowel[j];
                j--;
            }
        }
  return new String(arr);

    }
}