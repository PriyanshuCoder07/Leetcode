class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character, Integer> mp=new HashMap<>();
        for(int i=0; i<s.length(); i++){
            char ch=s.charAt(i);
            mp.put(ch,mp.getOrDefault(ch,0)+1);
            
        }
        if(mp.size()<=k) return 0;
        // int del=Math.abs(mp.size()-k);
        // // int min=Integer.MAX_VALUE;
        // int ans=0;
        // while(del!=0){
        //     int min=Integer.MAX_VALUE;
        //     for(int i=0; i<s.length(); i++){
        //         char ch=s.charAt(i);
        //         min=Math.min(min,mp.get(ch));

        //     }
        //     ans+=min;
        //     del--;
        // }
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