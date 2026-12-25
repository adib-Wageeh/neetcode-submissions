class Solution {
    public int maxArea(int[] heights) {
    int maxArea = 0;
    for(int s=0,e=heights.length-1;s<e;){
        int start = heights[s];
        int end = heights[e];
        int width = e - s;
        int height = 0;
        if(end < start){
            height = end;
        }else{
            height = start;
        }
        int area = width * height;

        if(area > maxArea){
            maxArea = area;
        }
        if(start > end){
            e--;
        }else if(end > start){
            s++;
        }else{
            int nextHeight = heights[s+1];
            int previousEndHeight = heights[e-1];
            if(nextHeight > previousEndHeight){
                s++;
            }else{
                e--;
            }
        }
    }
        return maxArea;
    }
}
