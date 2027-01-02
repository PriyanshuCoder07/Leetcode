class Solution {
    public int secondHighest(String s) {
        int largest=Integer.MIN_VALUE;
        int slargest=Integer.MIN_VALUE;
        for(int i=0; i<s.length(); i++){
            char ch=s.charAt(i);
            if(Character.isDigit(ch)){
                int num=ch-'0';
                if(num>largest){
                    slargest=largest;
                    largest=num;
                }else if(num<largest && num>slargest){
                    slargest=num;
                }
            }
        }
        if(largest==slargest || slargest==Integer.MIN_VALUE) return -1;
        return slargest;
        
    }
}