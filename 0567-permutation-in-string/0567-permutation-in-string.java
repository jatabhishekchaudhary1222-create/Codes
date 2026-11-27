class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int n=s1.length();
        int m = s2.length();
        if(n>m)
        {
            return false;
        }
        int[] arr1= new int[26];
        int[] arr2= new int[26];
        for(int i=0;i<n;i++){
            arr1[s1.charAt(i)-'a']++;
        }
        int k=s1.length();
        // For first window
        for(int i=0;i<k;i++){
            arr2[s2.charAt(i)-'a']++;
        }
        if(Arrays.equals(arr1,arr2)){
            return true;
        }
        // for the rest of the string
        for(int i=k;i<m;i++){
            arr2[s2.charAt(i-k)-'a']--;
            arr2[s2.charAt(i)-'a']++;
            if(Arrays.equals(arr1,arr2))
            {
                return true;
            }
        }
        return false;
    }
}