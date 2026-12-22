class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> map = new HashMap<>();
        // For counting the frequesncy of each character
        for(char c:s.toCharArray()){
            map.put(c,map.getOrDefault(c,0)+1);
        }
        // For checking distint characters in the string
        if(map.size()<=k){
            return 0;
        }
        // Now for storing the frequencies of the characters
        ArrayList<Integer> lst = new ArrayList<>(map.values());
        //On sorting the frequencies
        Collections.sort(lst);

        // now for deletions 
        int deletions = 0;
        
        for(int i=0;i<lst.size()-k;i++){
            deletions += lst.get(i);
        }
        return deletions;
    }
}