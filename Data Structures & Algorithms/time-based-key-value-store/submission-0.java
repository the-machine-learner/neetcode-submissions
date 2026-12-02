// value on time stamp 

// returns value set  before or at current time stamp

// 10^5 * 10*5 - simple storage of timestamp + simple retrival

//set  - O(1) - arrayList

//get  (logn) - BS 



class TimeMap {

    class TimeBlock{
        int timeStamp;
        String value;
        TimeBlock(int timeStamp, String value){
            this.timeStamp = timeStamp;
            this.value = value;
        }
    }

    private HashMap<String, LinkedList<TimeBlock> > map;

    public TimeMap() {
        this.map = new HashMap<>(); 
    }
    
    public void set(String key, String value, int timestamp) {

        if(this.map.containsKey(key)){
            LinkedList<TimeBlock> list = this.map.get(key);
            //find index to insert - o(logn)
            int l = 0;
            int r = list.size()-1;
            int ans = 0;
            while(l <= r){
                int mid = l + (r-l)/2;
                if(list.get(mid).timeStamp <= timestamp){
                    ans = Math.max(ans, mid);
                    l = mid + 1;
                } 
                else{
                    r = mid - 1;
                }
            }
            //add at index
            if(ans == list.size()-1)list.add(new TimeBlock(timestamp, value));
            else{
                list.add(ans+1, new TimeBlock(timestamp, value));
            }


        }else{
            LinkedList<TimeBlock> list = new LinkedList<>();
            list.add(new TimeBlock(timestamp, value));
            this.map.put(key, list);
        }

    }
    
    public String get(String key, int timestamp) {
        
        //l <=r
        //ok 
            // ans  = min - mid
            //l = mid + 1
        // r = mid - 1
        if(this.map.containsKey(key)){
            LinkedList<TimeBlock> list = this.map.get(key);
            int l = 0;
            int r = list.size()-1;
            int ans = -1;
            while(l <= r){
                int mid = l + (r-l)/2;
                if(list.get(mid).timeStamp <= timestamp){
                    ans = Math.max(ans, mid);
                    l = mid + 1;
                } 
                else{
                    r = mid - 1;
                }
            }
            //if releevant timestamp is present
            if(ans != -1) return list.get(ans).value;
        }

        return "";

    }
}
