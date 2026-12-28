class Solution {
    public int scoreOfString(String s) {
        
        int sum=0;
        int diff=0;

        for(int i=0;i<s.length() - 1;i++){
            char first=s.charAt(i);
            char second=s.charAt(i + 1);
            int ascii=Math.abs((int)first - second);
            sum+=ascii;
        }

        return sum;


    }
}