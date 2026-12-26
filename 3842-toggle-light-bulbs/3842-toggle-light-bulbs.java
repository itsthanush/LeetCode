class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        
        HashMap<Integer,Integer>map=new HashMap<>();
        List<Integer> res = new ArrayList<>();

        for(int i=0;i<bulbs.size();i++){
            map.put(bulbs.get(i),map.getOrDefault(bulbs.get(i),0) + 1);
        }


        for(int nums:map.keySet()){
            if(map.get(nums) % 2 !=0){
                res.add(nums);
            }
        }

        Collections.sort(res);

        return res;

    }
}