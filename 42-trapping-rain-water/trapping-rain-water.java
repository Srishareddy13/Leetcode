class Solution {
    public int trap(int[] height) {
        int l=0;
        int r=height.length-1;
        int lmax=0;
        int rmax=0;
        int wtrap=0;

        while(l<r){
            if(height[l]<height[r]){
                if(height[l]>=lmax){
                    lmax=height[l];
                }
                else{
                    wtrap+=lmax-height[l];
                }
                l++;
            }
            else{
                if(height[r]>=rmax){
                    rmax=height[r];
                }
                else{
                    wtrap+=rmax-height[r];
                }
                r--;
            }
        }
        return wtrap;
    }
}