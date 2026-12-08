class Twitter {

    // the main solution is more simpler than mine

    private final int FEED_LENGTH = 10;


    private record Post(int time, int postId){};

        private record UserPost(int time, int postId, int userId){};

    //1 - POSTLINKEDLIST - QUEUE - SIZE(10) (TIME + POSTID) - (TIME IS JUST A CURRENT followedTweetCounter+1 AT EVERY POST)

    //POSTREPO - MAP<USERID, POSTLINKEDLIST>
    private HashMap<Integer, LinkedList<Post> > postRepo;

    //FOLLOWING - MAP<USERID, SET>
    private HashMap<Integer, HashSet<Integer> > following;


    //NEWSFEED - CONSTRUCTED AT DEMAND BY READING THE MOST RECENT BY FOLLOWERS 

    //timer
    int timer;

    public Twitter() {
        this.timer = 0;
        this.postRepo = new HashMap<>();
        this.following = new HashMap<>();
    }
    
    public void postTweet(int userId, int tweetId) {
        //O(1)
        LinkedList<Post> tweetList = this.postRepo.getOrDefault(userId, new LinkedList<Post>());


        tweetList.addFirst(new Post( timer, tweetId));

        if(tweetList.size() > this.FEED_LENGTH){
            tweetList.removeLast();
        }

        this.postRepo.put(userId, tweetList);
        
        this.timer++;

        // make sure userId is following itself
        this.follow(userId, userId);

    }
    
    public List<Integer> getNewsFeed(int userId) {
        //n follower pq (pop and push) from each post queue end
        // userID, iter
        HashMap<Integer, Integer>itrByUserId = new  HashMap<>();
        HashSet<Integer> followerSet = this.following.getOrDefault(userId, new HashSet<>());
               
                System.out.println("| "+  " userId: " + userId + " |");

        PriorityQueue<UserPost> recentAcrossUsers = new  PriorityQueue<UserPost>((a,b)->{
            return Integer.compare(b.time(),a.time());
        });

        for(int followed : followerSet){
System.out.println("| "+  " here: " + followed + " |");

        LinkedList<Post> tweetList = this.postRepo.getOrDefault(followed, new LinkedList<Post>());
            if(tweetList.size()>0)
            {
            recentAcrossUsers.offer(new UserPost( tweetList.get(0).time(), tweetList.get(0).postId(),  followed));
                System.out.println("| "+ followed + "is inserting post: " + tweetList.get(0).postId() + " |");
            }
            itrByUserId.put(followed, 1);
                
        }

        int ctr = 0;
        // int [] ans = new int[this.FEED_LENGTH];
        List<Integer> ans = new ArrayList<>();

        while(ctr < this.FEED_LENGTH && !recentAcrossUsers.isEmpty()){
            UserPost post = recentAcrossUsers.poll();

                    LinkedList<Post> tweetList = this.postRepo.getOrDefault(post.userId(), new LinkedList<Post>());

                    Integer followedTweetCounter = itrByUserId.getOrDefault(post.userId(),Integer.MAX_VALUE-1);

            if(followedTweetCounter < tweetList.size()){
                recentAcrossUsers.offer(new UserPost( tweetList.get(followedTweetCounter).time(), tweetList.get(followedTweetCounter).postId(),  post.userId()));
                itrByUserId.put(post.userId(), followedTweetCounter+1);
            }

            ans.add(post.postId());
            ctr++;
        }

        return ans;
    }
    
    public void follow(int followerId, int followedId) {
        //O(1)
        // System.out.println("| "+ followerId + "following: " + followedId + " |");
                HashSet<Integer> followerSet = this.following.getOrDefault(followerId, new HashSet<Integer>());
                    
                    followerSet.add(followedId);

                    if(!this.following.containsKey(followerId)){
                        this.following.put(followerId, followerSet);
                    }
                    
    }
    
    public void unfollow(int followerId, int followedId) {
        //O(1)
                System.out.println("| "+ followerId + "unfollowing: " + followedId + " |");
                HashSet<Integer> followerSet = this.following.getOrDefault(followerId, new HashSet<Integer>());
                    followerSet.remove(followedId);
    }
}
