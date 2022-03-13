import java.util.ArrayList;

public class recommendUsers {

    private boolean isFollowed;
    private int num_followedByFollowing;
    private Node_M[] followedByFollowing;

    private String similarInterests;
    private int num_similarInterests;

    public recommendUsers(){
        this.isFollowed = false;
        this.num_followedByFollowing = 0;
        this.num_similarInterests = 0;
        this.similarInterests = "p";
    }

    //if the user is being followed by the mother User we will not take into account in the future
    public void setFollowed() {
        isFollowed = true;
    }
    //getter if the user is being followed
    public boolean getIsFollowed(){
        return isFollowed;
    }


    //add if the recommended user is followed by a followed user of the mother user
    public void newFollowedByFollowing(Node_M node){
        followedByFollowing[num_followedByFollowing] = node;
        num_followedByFollowing++;
    }
    //get number of people that follows the recommended user by a following of the mother user
    public int getNum_followedByFollowing(){
        return num_followedByFollowing;
    }
    //get the list of users that follows the recommended user
    public Node_M[] getFollowedByFollowing() {
        return followedByFollowing;
    }


    //we add a similar interest
    public void addSimilarInterest( String interest){
        num_similarInterests++;
        if(similarInterests == "p"){
            similarInterests = interest;
        }else {
            similarInterests = similarInterests + ", " + interest;
        }
    }

    //we return the number of similar interest and the string of interests
    public int getNum_similarInterests(){
        return num_similarInterests;
    }

    public String getSimilarInterests() {
        return similarInterests;
    }
}
