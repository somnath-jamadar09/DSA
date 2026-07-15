public class water1{
    public int maxArea(int[] height){
        int l=0;
        int r = height.length-1;
        int max = 0;

        int lh = height[l];
        int rh = height[r];
        int min_h = Math.min(l,r);
        int len = l - r;
        int max_area = min_h*len;
        max = Math.max(max,max_area);
        if(lh<rh)l++;
        else r--;
        return max;
    }
}