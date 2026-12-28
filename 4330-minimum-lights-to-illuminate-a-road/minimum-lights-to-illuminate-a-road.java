class Solution {
    public int minLights(int[] lights) {
        int n=lights.length;
        int dif[]=new int[n+1];
        
        int minlight=0;
        for(int i=0; i<lights.length; i++){
            if(lights[i]>0){
                int left=Math.max(0,i-lights[i]);
                int right=Math.min(n-1,i+lights[i]);
                dif[left]++;
                dif[right+1]--;
            }
        }

        int ans=0;
        int coverage=0;
        int gaps=-1;
        for(int i=0; i<n; i++){
            coverage+=dif[i];

            if(coverage==0){
                if(gaps==-1){
                    gaps=i;
                }
            }else{
                if(gaps!=-1){
                    int gap=i-gaps;
                    ans+=(gap+2)/3;
                    gaps=-1;
                }
            }
            
        }
        if(gaps!=-1){
            int gap=n-gaps;
            ans+=(gap+2)/3;
        }
        return ans;
    }
}