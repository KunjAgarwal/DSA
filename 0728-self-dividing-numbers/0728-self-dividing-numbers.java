class Solution {
    public List<Integer> selfDividingNumbers(int left, int right) {
        List<Integer> l= new ArrayList<>();
        for(int i=left;i<=right;i++){
            int temp=i;
            int num=i;
            boolean flag = true;
            while(num!=0){
                int dig=num%10;
                if(dig==0 || temp%dig!=0){
                    flag=false;
                    break;
                }
                num/=10;
            }
            if(flag) l.add(i);
        }
        return l;
    }
}