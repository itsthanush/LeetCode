class Solution {
    public int firstMatchingIndex(String s) {
        
        char[] str=s.toCharArray();

        int left=0;
        int right=str.length - 1;

        int n=str.length;
        int i=0;

        while(left<=right){
            if(str[i]==str[n - i - 1]){
                return i;
            }
            left++;
            right--;
            i++;
        }

        return -1;
    }
}