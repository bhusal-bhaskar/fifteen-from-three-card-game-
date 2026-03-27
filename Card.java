public class Card {
    private final String suit;
    private final String rank;

    public Card(String rank, String suit) {
        this.rank = rank;
        this.suit = suit;
    }

    public int getBestValue() {
        if (rank.equals("A")) return 1;
        if ("JQK".contains(rank)) return 10;
        return Integer.parseInt(rank);
    }

    public String getSuit() {
        return suit;
    }

    public String getColor() {
        if (suit.equals("Hearts") || suit.equals("Diamonds")) {
            return "Red";
        } else {
            return "Black";
        }
    }

    @Override
    public String toString() {
        return rank + " of " + suit;
    }
}
