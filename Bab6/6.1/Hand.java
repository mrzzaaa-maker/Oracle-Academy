public class Hand {
    Card[] cards = new Card[5];
    int count = 0;

    public void addCard(Card c) {
        if (count < 5 && c != null) {
            cards[count++] = c;
        }
    }

    public int getTotalPoints() {
        int total = 0;
        int aceCount = 0;
        for (int i = 0; i < count; i++) {
            total += cards[i].points;
            if (cards[i].name.equals("Ace")) {
                aceCount++;
            }
        }
        // Kurangi nilai Ace dari 11 menjadi 1 jika total > 21
        while (total > 21 && aceCount > 0) {
            total -= 10;
            aceCount--;
        }
        return total;
    }

    public void showHand(String owner) {
        System.out.println("=== Kartu " + owner + " ===");
        for (int i = 0; i < count; i++) {
            System.out.println("- " + cards[i]);
        }
        System.out.println("Total Poin " + owner + ": " + getTotalPoints());
    }
}
