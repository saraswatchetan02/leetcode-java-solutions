class Solution {
    public int largestRectangleArea(int[] heights) {
      Stack<Integer> st=new Stack<>();
    st.push(-1);
    int mArea=0;
    for(int i=0;i<heights.length;i++){
        while(st.peek()!=-1 && heights[i]<=heights[st.peek()]){
            int h=heights[st.pop()];
            int width=i-st.peek()-1;
            mArea=Math.max(mArea,h*width);
        }
        st.push(i);
    }
    while(st.peek()!=-1){
        int h=heights[st.pop()];
        int width=heights.length-st.peek()-1;
        mArea=Math.max(mArea,h*width);
    }
    return mArea;
    }
}