class Solution {
    public String reverseVowels(String s) {
        char[] arr = s.toCharArray();
        int left = 0;
        int right = s.length()-1;
        while(left<right){
            if("aeiouAEIUO".indexOf(arr[left])==-1){
                left++;
                continue;
            }
            if("aeiouAEIUO".indexOf(arr[right])==-1){
                right--;
                continue;
            }
            char temp = arr[left];
            arr[left] = arr[right];
            arr[right]=temp;

            right--;
            left++;
        }
        return new String(arr);
    }
}