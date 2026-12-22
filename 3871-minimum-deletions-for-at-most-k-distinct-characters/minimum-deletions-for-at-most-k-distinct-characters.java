class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character, Integer> mp=new HashMap<>();
        for(int i=0; i<s.length(); i++){
            char ch=s.charAt(i);
            mp.put(ch,mp.getOrDefault(ch,0)+1);
            
        }
        if(mp.size()<=k) return 0;
        
        List<Map.Entry<Character, Integer>> list =
                new ArrayList<>(mp.entrySet());

        list.sort((a, b) -> b.getValue() - a.getValue()); // descending

        int sum = 0;

        for (int i = k; i < list.size(); i++) {   // start at index k (0‑based)
            sum += list.get(i).getValue();        // get the value directly
        }

        return sum;

    }
}