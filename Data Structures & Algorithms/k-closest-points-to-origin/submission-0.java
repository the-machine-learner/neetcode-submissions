class Solution {

    private record Point(int x, int y){};

    public int[][] kClosest(int[][] points, int k) {
        
        // k max pq --- 
        // for loop
            //push size > k
            //remove greatest 
        //peek  k closest remains

        PriorityQueue<Point> pq = new PriorityQueue<>( (a,b) ->{
            double aVal = Math.sqrt(Math.pow(a.x(),2) + Math.pow(a.y(),2));
            double bVal = Math.sqrt(Math.pow(b.x(),2) + Math.pow(b.y(),2));

            //decending order --- we have to reverse - biggest first 
            return Double.compare(bVal, aVal);

        });

        for(int[] point : points){
            pq.offer(new Point(point[0], point[1]));
            if(pq.size() > k)
                pq.poll();
        }

        int [][] ans = new int[k][2];

        for(int i = 0; i<k; i++){
            Point currPt = pq.poll();
            ans[i][0] = currPt.x();
            ans[i][1] = currPt.y();
        }

        return ans;

    }
}
