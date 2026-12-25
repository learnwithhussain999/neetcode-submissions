class Solution {
    public int maxArea(int[] heights) {

            // first element
            int left=0;

            // second element
            int right=heights.length-1;
            
            int maxWater=0;

            while(left<right){
                // we need width , height , area
                // width right - left
                // height - max value between right and left
                // area width* height



                
                // width 
                int width=right-left;
                
                // hiegth
                int height=Math.min(heights[left],heights[right]);
               
                // area width* height
                int area=width*height;
                

                maxWater=Math.max(maxWater,area);
                
                if(heights[left]< heights[right]){
                    left++;
                }else{
                    right--;
                }
                

                
            }

            return maxWater;
        
    }
}
