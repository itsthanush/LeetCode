class Solution {
    public String replaceDigits(String s) {

        StringBuilder sb=new StringBuilder();
        
        for(int i=0;i < s.length(); i+=2){

            char c = s.charAt(i);

            sb.append(c);

            if (i + 1 < s.length()){
                char shift=(char) (c + (s.charAt(i + 1) - '0'));
                sb.append(shift);
            }

        }

    
        return sb.toString();
    }
    
}