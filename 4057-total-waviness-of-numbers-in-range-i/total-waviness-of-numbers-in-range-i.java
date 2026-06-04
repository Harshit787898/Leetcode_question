class Solution {
    public int solve(int val){
        String str=String.valueOf(val);
        if(str.length()<3){
            return 0;
        }
        int valley=0;
        int peak=0;
        for(int i=1;i<str.length()-1;i++){
            char mid=str.charAt(i);
            int fir=str.charAt(i-1);
            int sec=str.charAt(i+1);
            if(mid>fir && mid >sec){
                peak++;
            }
            if(mid<fir && mid<sec){
                valley+=1;
            }
        }
        return peak+valley;
    }
    public int totalWaviness(int num1, int num2) {
        int ans=0;
        for(int i=num1;i<=num2;i++){
            ans+=solve(i);
        }
        return ans;
    }
}