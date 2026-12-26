class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> ans=new ArrayList<>();
        HashMap<Integer,Integer> mp=new HashMap<>();
        for(int i=0; i<bulbs.size(); i++){
            mp.put(bulbs.get(i),0);
        }
        for(int i=0; i<bulbs.size(); i++){
            int value=bulbs.get(i);
            if(mp.get(value)==0){
                mp.put(bulbs.get(i),1);
            }else{
                mp.put(bulbs.get(i),0);
            }

        }
        Iterator<Map.Entry<Integer,Integer>> it=mp.entrySet().iterator();
        while(it.hasNext()){
            Map.Entry<Integer,Integer> etr=it.next();

            // int val=it.next();
            if(etr.getValue()==1) ans.add(etr.getKey());
        }
        Collections.sort(ans);
        return ans;
    }
}