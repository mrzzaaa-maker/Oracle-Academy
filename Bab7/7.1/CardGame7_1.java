import java.util.Scanner;

class Card71 {
    String suit, name;
    int points;

    Card71(int n1, int n2) {
        suit = getSuit(n1);
        name = getName(n2);
        points = getPoints(name);
    }

    public String getSuit(int i) {
        switch (i) {
            case 1: return "Diamonds";
            case 2: return "Clubs";
            case 3: return "Spades";
            case 4: return "Hearts";
            default: return "Unknown";
        }
    }

    public String getName(int i) {
        switch (i) {
            case 1: return "Ace";
            case 2: return "Two";
            case 3: return "Three";
            case 4: return "Four";
            case 5: return "Five";
            case 6: return "Six";
            case 7: return "Seven";
            case 8: return "Eight";
            case 9: return "Nine";
            case 10: return "Ten";
            case 11: return "Jack";
            case 12: return "Queen";
            case 13: return "King";
            default: return "Unknown";
        }
    }

    public int getPoints(String n) {
        switch (n) {
            case "Ace": return 11;
            case "Two": return 2;
            case "Three": return 3;
            case "Four": return 4;
            case "Five": return 5;
            case "Six": return 6;
            case "Seven": return 7;
            case "Eight": return 8;
            case "Nine": return 9;
            case "Ten":
            case "Jack":
            case "Queen":
            case "King": return 10;
            default: return 0;
        }
    }

    public String toString() {
        return "The " + name + " of " + suit;
    }
}

public class CardGame7_1 {
    public static Card71 drawRandomCard() {
        int suitNumber = (int) (Math.random() * 4.0 + 1);
        int faceNumber = (int) (Math.random() * 13.0 + 1);
        return new Card71(suitNumber, faceNumber);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Card71 c1 = drawRandomCard();
        Card71 c2 = drawRandomCard();

        int totalPoints = c1.points + c2.points;
        int cardCount = 2;

        System.out.println("Kartu 1: " + c1 + " (" + c1.points + " poin)");
        System.out.println("Kartu 2: " + c2 + " (" + c2.points + " poin)");
        System.out.println("Total Poin Awal: " + totalPoints);

        while (totalPoints <= 21 && cardCount < 5) {
            System.out.print("Apakah Anda ingin mengambil kartu lagi? (y/n): ");
            char choice = Character.toLowerCase(input.next().charAt(0));
            if (choice == 'y') {
                Card71 nextCard = drawRandomCard();
                cardCount++;
                totalPoints += nextCard.points;
                System.out.println("Kartu ke-" + cardCount + ": " + nextCard + " (" + nextCard.points + " poin)");
                System.out.println("Total Poin Hand (" + cardCount + " kartu): " + totalPoints);
            } else {
                break;
            }
        }

        if (totalPoints > 21) {
            System.out.println("Total poin melebihi 21! Permainan berakhir.");
        } else if (cardCount == 5) {
            System.out.println("Sudah mencapai batas maksimal 5 kartu di Hand!");
        }

        input.close();
    }
}
