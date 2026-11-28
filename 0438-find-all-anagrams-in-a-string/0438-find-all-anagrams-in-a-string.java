class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> res=new ArrayList<>();
        int n=s.length();
        int m=p.length();
        if(m>n)
        {
            return res;
        }
        int[] arr1=new int[26];
        int[] arr2=new int[26];

        // for counting the frequency in String p
        for(int i=0;i<m;i++){
            arr1[p.charAt(i)-'a']++;
        }
        // for the first window
        for(int i=0;i<m;i++){
            arr2[s.charAt(i)-'a']++;
        }
        if(Arrays.equals(arr1,arr2)){
             res.add(0);
        }
        for(int i=m;i<n;i++){
            arr2[s.charAt(i-m)-'a']--;
            arr2[s.charAt(i)-'a']++;
            if(Arrays.equals(arr1,arr2)){
                res.add(i-m+1);
            }
        }
        return res;    
    }
}