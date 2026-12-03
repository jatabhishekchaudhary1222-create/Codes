 import java.util.HashSet;
class Solution {
    public boolean isHappy(int n) {
        HashSet<Integer> s = new HashSet<>();

        while(n!=1){
            if(s.contains(n)){
                return false;
            }
            s.add(n);
            int su = 0;
            while(n>0){
                int d =n%10;
                su+=d*d;
                n=n/10;
            }
            n=su;
        }
        return true;
    }
}