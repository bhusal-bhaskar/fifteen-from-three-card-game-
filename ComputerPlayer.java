import java.util.*;

public class ComputerPlayer extends Player {
    public ComputerPlayer(String name) {
        super(name);
    }

    @Override
    public List<Card> chooseFinalHand(List<Card> hand, Deck deck) {
        System.out.println("(Computer is thinking... )");

        List<Card> bestCombo = null;
        int bestScore = Integer.MAX_VALUE;

        for (int i = 0; i < hand.size(); i++) {
            for (int j = i + 1; j < hand.size(); j++) {
                for (int k = j + 1; k < hand.size(); k++) {
                    List<Card> combo = Arrays.asList(hand.get(i), hand.get(j), hand.get(k));
                    int value = combo.stream().mapToInt(Card::getBestValue).sum();
                    int bonus = FifteenFrom3.calculateBonus(combo);
                    int score = Math.abs(value - 15) + bonus;
                    if (score < bestScore) {
                        bestScore = score;
                        bestCombo = combo;
                    }
                }
            }
        }

        return bestCombo != null ? bestCombo : new ArrayList<>(hand.subList(0, 3));
    }
}
