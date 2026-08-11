class Solution {
    public int maxArea(int[] height) {
        int maxarea=0;
        int left=0,right=height.length-1;
        while(left<right){
                int w=right-left;
                int h=Math.min(height[left],height[right]);
                int area=w*h;
                maxarea=Math.max(maxarea,area);
                if(height[left]<height[right]){
                    left++;
                }else{
                    right--;
                }
        }
        return maxarea;
    }
}