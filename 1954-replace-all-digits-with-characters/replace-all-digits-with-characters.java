class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb=new StringBuilder(s);
        // ArrayList<Character> arr=new ArrayList<>();
        for(int i=1; i<s.length(); i+=2){
            char nc=(char)(sb.charAt(i-1)+(sb.charAt(i)-'0'));
            sb.setCharAt(i,nc);
        }
        return sb.toString();
    }
}