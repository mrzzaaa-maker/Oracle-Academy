import java.util.Scanner;

public class MainKartu {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Deck d = new Deck();
        d.shuffle();

        Hand playerHand = new Hand();
        Hand dealerHand = new Hand();

        playerHand.addCard(d.dealCard());
        playerHand.addCard(d.dealCard());
        dealerHand.addCard(d.dealCard());
        dealerHand.addCard(d.dealCard());

        playerHand.showHand("Pemain");

        while (playerHand.count < 5 && playerHand.getTotalPoints() <= 21) {
            System.out.print("Apakah ingin tambah kartu lagi? (y/n): ");
            char jawab = Character.toLowerCase(input.next().charAt(0));
            if (jawab == 'y') {
                playerHand.addCard(d.dealCard());
                playerHand.showHand("Pemain");
            } else {
                break;
            }
        }

        if (playerHand.getTotalPoints() > 21) {
            System.out.println("Poin Anda melebihi 21 (Bust)! Dealer menang.");
        } else {
            // Giliran Dealer (berhenti jika >= 16)
            while (dealerHand.count < 5 && dealerHand.getTotalPoints() < 16) {
                dealerHand.addCard(d.dealCard());
            }
            System.out.println();
            dealerHand.showHand("Dealer");

            int pPoints = playerHand.getTotalPoints();
            int dPoints = dealerHand.getTotalPoints();

            if (dPoints > 21 || pPoints > dPoints) {
                System.out.println("Selamat! Pemain MENANG!");
            } else if (pPoints < dPoints) {
                System.out.println("Dealer MENANG!");
            } else {
                System.out.println("Hasil SERI (Tie)!");
            }
        }

        input.close();
    }
}
