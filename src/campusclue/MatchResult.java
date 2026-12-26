package campusclue;
public class MatchResult {
    private final Item lost, found;
    private final int score;
    private final String reason;
    public MatchResult(Item lost, Item found, int score, String reason) {
        this.lost=lost; this.found=found; this.score=score; this.reason=reason;
    }
    public Item getLost(){return lost;} public Item getFound(){return found;}
    public int getScore(){return score;} public String getReason(){return reason;}
}
