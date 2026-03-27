import java.util.*;

public class Player {
    private final String name;
    private int totalScore = 0;

    public Player(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void addScore(int score) {
        totalScore += score;
    }

    public int getTotalScore() {
        return totalScore;
    }

    public List<Card> chooseFinalHand(List<Card> hand, Deck deck) {
        Scanner scanner = new Scanner(System.in);
        for (int i = 0; i < hand.size(); i++) {
            System.out.println(i + ": " + hand.get(i));
        }

        List<Integer> toRemove;
        do {
            System.out.println("Enter indices of at least 2 cards to remove (comma-separated):");
            String[] input = scanner.nextLine().split(",");
            toRemove = new ArrayList<>();
            for (String s : input) {
                try {
                    int idx = Integer.parseInt(s.trim());
                    if (!toRemove.contains(idx) && idx >= 0 && idx < hand.size()) {
                        toRemove.add(idx);
                    }
                } catch (Exception ignored) {}
            }
        } while (toRemove.size() < 2);

        List<Card> finalHand = new ArrayList<>();
        for (int i = 0; i < hand.size(); i++) {
            if (!toRemove.contains(i)) {
                finalHand.add(hand.get(i));
            }
        }
        while (finalHand.size() < 3) {
            finalHand.add(deck.dealCard());
        }
        return finalHand;
    }
}
