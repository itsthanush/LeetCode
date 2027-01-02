class Solution {
    public int secondHighest(String s) {

        List<Integer>list=new ArrayList<>();
        
        //iterate trough the string 
        for(char ch:s.toCharArray()){
            if(Character.isDigit(ch)){
                list.add(ch - '0');
            }
        }

        int first=-1;
        int sec=-1;

        for(int i=0;i<list.size();i++){
            if(list.get(i) > first){
                sec=first;
                first=list.get(i);
            }
            else if(list.get(i) > sec && list.get(i) != first){
                sec=list.get(i);
            }
        }

        return sec;


    }
}