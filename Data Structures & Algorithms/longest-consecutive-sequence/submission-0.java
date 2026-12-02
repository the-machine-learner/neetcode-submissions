class Solution {


    class Node {
        public Node next;
        public boolean head = true;
    }

    public int longestConsecutive(int[] nums) {

                // List<int> list = new ArrayList<>();
       
       HashMap <Integer, Node> map = new  HashMap();
       
       for (int num:nums){
        
        if(map.containsKey(num)) continue;

        Node node = new Node();

        map.put(num, node);

        if(map.containsKey(num-1)){
            node.next = map.get(num-1);
            map.get(num-1).head = false;
        }

        if(map.containsKey(num+1)){
            node.head = false;
            map.get(num+1).next = node;
        }

       }
       
       int ans = 0;

        for(int key: map.keySet()){
            Node pointer = map.get(key);
            //count
            int counter = 0;
            if(pointer.head){
                counter = 1;
                while(pointer.next!=null){
                    counter++;
                    pointer = pointer.next;
                }
            }
            ans = Math.max(ans, counter);
        }

        return ans;

    }


}
