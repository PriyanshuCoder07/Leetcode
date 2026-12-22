class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character, Integer> mp=new HashMap<>();
        for(int i=0; i<s.length(); i++){
            char ch=s.charAt(i);
            mp.put(ch,mp.getOrDefault(ch,0)+1);
            
        }
        if(mp.size()<=k) return 0;
        int del=Math.abs(mp.size()-k);
        // int min=Integer.MAX_VALUE;
        int ans=0;
      
        while(del!=0){
            int min=Integer.MAX_VALUE;
            char minch=' ';
            for(char ch:mp.keySet()){
                if(mp.get(ch)<min){
                    min=mp.get(ch);
                    minch=ch;
                }
            }

            ans+=min;
            mp.remove(minch);
            del--;
          
        }
        return ans;
        
    }
}