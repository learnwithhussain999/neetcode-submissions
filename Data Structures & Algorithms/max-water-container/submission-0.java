class Solution {
    public int maxArea(int[] heights) {

            // first element
            int left=0;
            // last element
            int right=heights.length-1;

            int maxWater=0;

            while(left < right){
                    // how much width the water can contain
                    int width=right-left;

                    // highest hieght than left and right
                    int height=Math.min(heights[left],heights[right]);

                    // area is width and heigth
                    int area=width*height;

                    maxWater=Math.max(maxWater,area);
                    if(heights[left]<heights[right]){
                        left++;
                    }else{
                        right--;
                    }


            }

            return maxWater;
        
    }
}
