class Solution {
    private int aglaNode(int n){
        int sum= 0;
        while(n>0){
            int ld = n%10;
            sum=sum+ld*ld;
            n=n/10;
        }
        return sum;
    }
    public boolean isHappy(int n) {
        int  slow = n;
        int fast = aglaNode(n);

        while(fast!=1 && slow!=fast){
            slow = aglaNode(slow);
            fast = aglaNode(aglaNode(fast));
        }
        return fast==1;
    }
}