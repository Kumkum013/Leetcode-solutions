class Solution {
    public int findMinArrowShots(int[][] points) {
        Arrays.sort(points, (a,b)->Integer.compare(a[1],b[1]));
        int arrow = 1;
        long lastArrow = points[0][1];
        for(int i =1;i< points.length;i++)
        {
            int s1 = points[i][0];
            int e1 = points[i][1];
            if(s1 > lastArrow){
                arrow++;
                lastArrow = e1;
            }
        }
        return arrow;
    }
}