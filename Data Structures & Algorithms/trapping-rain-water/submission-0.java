class Solution {
    public int trap(int[] height) {
        if(height.length==0) 
            return 0;
        // left first element right last element
        int left=0, right=height.length-1;
        // left maximum and right maximum 
        int leftMax=height[left], rightMax=height[right];
        int water=0;
        while(left<right){
            if(leftMax<rightMax){
                left++;
                leftMax=Math.max(leftMax,height[left]);
                water+=leftMax-height[left];
            }else{
                right--;
                rightMax=Math.max(rightMax,height[right]);
                water+=rightMax-height[right];
            }
        }
        return water;
        
    }
}
