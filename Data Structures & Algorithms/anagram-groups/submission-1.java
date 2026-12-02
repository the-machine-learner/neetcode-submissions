


class Solution {

    final static int ALP_SIZE = 26;

    class CharRep {
        public int letter;
        public int count;

        CharRep(int letter, int count){
            this.letter = letter;
            this.count = count;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (!(obj instanceof CharRep)) return false;

            CharRep other = (CharRep) obj;
            return this.letter == other.letter && this.count == other.count;
        }

        @Override
        public int hashCode() {
            return Objects.hash(letter, count);
        }
    }

    class Node { 
        public ArrayList<Integer> leaf = new ArrayList(); 
        public HashMap<CharRep, Node> childNodes = new HashMap(); 
    }

    public void insertTree(Node node, int[] arr, int idx, int lastArrIdx){

        for (int itr = 0; itr <= lastArrIdx; itr++){
            CharRep charRep = new CharRep(itr, arr[itr]);
            if(node.childNodes.containsKey(charRep)){
                node = node.childNodes.get(charRep);
            }else{
                Node newNode = new Node();
                node.childNodes.put(charRep, newNode);
                node = newNode;
            }
        }
        node.leaf.add(idx);
    }

    public List<List<String>> dfs_array(Node head, String[] strs){
        
        List<List<String>>  ans = new ArrayList();
        Stack<Node> stack = new Stack();
        stack.push(head); 
        
        while(stack.size()!=0){
            Node node = stack.pop();
            if(node.leaf.size()!= 0){
                List<String> leafStr = new ArrayList();
                for(int idx: node.leaf){
                    leafStr.add(strs[idx]);
                }
                ans.add(leafStr);
            }
            for(CharRep childKey: node.childNodes.keySet()){
                stack.push(node.childNodes.get(childKey));
            }
        }
        return ans;
    }

    public List<List<String>> groupAnagrams(String[] strs) {
        
        //head node
        Node head = new Node();

        // for each string
        for (int idx = 0; idx<strs.length; idx++){ 
            String str = strs[idx];
            //create an array 
            int[] charCounter = new int[ALP_SIZE];
            int lastArrIdx = 0;
            for (char s: str.toCharArray()){
                int charNum = s - 97;
                charCounter[charNum]++;
                lastArrIdx = Math.max(lastArrIdx, charNum);
            }     
            //insert in tree , each leaf holds anagram indexes
            this.insertTree(head, charCounter, idx, lastArrIdx);

        }
        //traverse the tree to find all the leafs
        // dfs to find the sets of anagrams
            return this.dfs_array(head, strs);
    }
}
