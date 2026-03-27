import java.util.*;

public class FifteenFrom3 {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Enter number of players (1-6):");
        int playerCount = scanner.nextInt();
        scanner.nextLine();

        List<Player> players = new ArrayList<>();
        boolean hasComputer = false;

        for (int i = 0; i < playerCount; i++) {
            System.out.println("Enter name for player " + (i + 1) + ":");
            String name = scanner.nextLine();
            if (name.equalsIgnoreCase("Computer")) {
                if (!hasComputer) {
                    players.add(new ComputerPlayer(name));
                    hasComputer = true;
                } else {
                    System.out.println("Only one computer player is allowed. This player will be human.");
                    players.add(new Player(name));
                }
            } else {
                players.add(new Player(name));
            }
        }

        if (!hasComputer) {
            System.out.println("At least one player must be a computer. Adding a default Computer player.");
            players.set(0, new ComputerPlayer("Computer"));
        }

        int rounds;
        do {
            System.out.println("Enter number of rounds (1-5):");
            rounds = scanner.nextInt();
        } while (rounds < 1 || rounds > 5);

        List<List<RoundResult>> allResults = new ArrayList<>();
        for (Player player : players) {
            allResults.add(new ArrayList<>());
        }

        for (int round = 1; round <= rounds; round++) {
            System.out.println("\n--- Round " + round + " ---\n");
            Deck deck = new Deck();
            deck.shuffle();

            for (int i = 0; i < players.size(); i++) {
                Player player = players.get(i);
                System.out.println(player.getName() + "'s turn:");
                List<Card> hand = new ArrayList<>();
                for (int j = 0; j < 5; j++) {
                    hand.add(deck.dealCard());
                }

                // Print hand only once here
                // Show hand only once for manual players
                if (!(player instanceof ComputerPlayer)) {
                    // (Removed duplicate hand printing)
                }

                // Player chooses final hand without repeating hand display
                List<Card> finalHand;
                if (player instanceof ComputerPlayer) {
                    finalHand = player.chooseFinalHand(hand, deck);
                } else {
                    // Print hand for manual player before input
                    // Hand print removed to prevent duplicate
                    finalHand = player.chooseFinalHand(hand, deck);
                }
                int value = finalHand.stream().mapToInt(Card::getBestValue).sum();
                int bonus = calculateBonus(finalHand);
                int score = Math.abs(value - 15) + bonus;

                System.out.println("Final hand: " + finalHand);
                System.out.println("Hand value: " + value);
                System.out.println("Bonus: " + bonus);
                System.out.println("Score this round: " + score);
                System.out.println();

                player.addScore(score);
                allResults.get(i).add(new RoundResult(hand, finalHand, score));
            }
        }

        System.out.println("--- Final Scores ---");
        for (Player player : players) {
            System.out.println(player.getName() + ": " + player.getTotalScore());
        }

        System.out.println("\nWould you like to view a replay? (yes/no)");
        if (scanner.next().equalsIgnoreCase("yes")) {
            for (int i = 0; i < players.size(); i++) {
                System.out.println("\nReplay for " + players.get(i).getName());
                List<RoundResult> results = allResults.get(i);
                for (int r = 0; r < results.size(); r++) {
                    RoundResult result = results.get(r);
                    System.out.println("Round " + (r + 1) + ": Initial: " + result.initial + " Final: " + result.finalHand + " Score: " + result.score);
                }
            }
        }

        HighScoreManager.recordScores(players, rounds);
        HighScoreManager.showHighScores();
    }

    public static int calculateBonus(List<Card> hand) {
        boolean sameColor = hand.stream().allMatch(c -> c.getColor().equals(hand.get(0).getColor()));
        boolean sameSuit = hand.stream().allMatch(c -> c.getSuit().equals(hand.get(0).getSuit()));
        int bonus = 0;
        if (sameColor) bonus -= 1;
        if (sameSuit) bonus -= 2;
        return bonus;
    }
}