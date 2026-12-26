class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int x:bulbs){
            map.put(x,map.getOrDefault(x,0)+1);
        }
        List<Integer> lst = new ArrayList<>();

        for(Map.Entry<Integer,Integer> entry: map.entrySet()){
            if(entry.getValue()%2==1){
                lst.add(entry.getKey());
            }
        }
        Collections.sort(lst);
        return lst;
    }
}