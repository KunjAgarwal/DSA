class Solution {
    public String getPermutation(int n, int k) {
        List<Integer> num=new ArrayList<>();
        int[] fact=new int[n+1];
        fact[0]=1;

        for(int i=1;i<=n;i++){
            fact[i]=fact[i-1]*i;
            num.add(i);
        }

        k--;   
        StringBuilder sb = new StringBuilder();

        for(int i=n;i>=1;i--){
            int b=fact[i-1];
            int idx=k/b;
            sb.append(num.remove(idx));
            k%=b;
        }

        return sb.toString();
    }
}