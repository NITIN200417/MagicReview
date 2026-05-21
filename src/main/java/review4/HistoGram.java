package review4;

class HistoGram {

    public int largestRectangleArea(int[] heights) {

        int maxArea = 0;
        int n = heights.length;

        for(int i=0; i<n; i++){

            int height = heights[i];

            int left = i;
            int right = i;

            while(left > 0 && heights[left-1] >= height){
                left--;
            }

            while(right < n-1 && heights[right+1] >= height){
                right++;
            }

            int weight = right - left + 1;

            int area = height * weight;

            maxArea = Math.max(maxArea, area);
        }

        return maxArea;
    }
}