class Solution {
    public int maxFreqSum(String s) {
        
        HashMap<Character, Integer> map = new HashMap<>();   // vowels
        HashMap<Character, Integer> map1 = new HashMap<>();  // consonants


        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);

            if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u'){
                map.put(ch,map.getOrDefault(ch,0) + 1);
            }
            else{
                map1.put(ch,map1.getOrDefault(ch,0) + 1);
            }
        }

        int maxVowels=0;
        int maxCons=0;

            for (int count : map.values()) {
            maxVowels = Math.max(maxVowels, count);
        }
        for (int count : map1.values()) {
            maxCons = Math.max(maxCons, count);
        }


        int sum=maxVowels + maxCons;
        return sum;


    }
}