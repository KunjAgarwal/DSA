class Solution {
    public int[] closestPrimes(int left, int right) {
        int[] ans={-1,-1};
        int prev=-1;
        int min=Integer.MAX_VALUE;
        for(int i=left;i<=right;i++){
            if(isPrime(i)){
                if(prev!=-1 && i-prev<min){
                    min=i-prev;
                    ans[0]=prev;
                    ans[1]=i;
                }            
                prev=i;
            }
        }
        return ans;
    }
    private boolean isPrime(int n){
        if(n<=1) return false;
        for(int i=2;i*i<=n;i++){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }
}