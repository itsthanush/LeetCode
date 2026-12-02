class Solution {
    public int mostWordsFound(String[] sentences) {
        
        int maxlen=0;
       
        for(String sentence:sentences){

            String[] words = sentence.split(" ");
            if(words.length > maxlen){
                maxlen=words.length;
            }
        }

        return maxlen;

    }
}