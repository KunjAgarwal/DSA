class Solution {
    public int firstMatchingIndex(String s) {
        char[] arr = s.toCharArray();
        for(int i=0;i<s.length();i++){
            if(arr[i]==arr[s.length()-i-1]){
                return i;
            }
        }
        return -1;
    }
}