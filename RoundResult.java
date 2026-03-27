import java.util.*;

public class RoundResult {
    List<Card> initial;
    List<Card> finalHand;
    int score;

    public RoundResult(List<Card> initial, List<Card> finalHand, int score) {
        this.initial = new ArrayList<>(initial);
        this.finalHand = new ArrayList<>(finalHand);
        this.score = score;
    }
}

