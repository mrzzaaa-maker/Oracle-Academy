public class TestFish {
    public static Fish nicestFish(Fish f1, Fish f2) {
        if (f1.getFriendliness() >= f2.getFriendliness()) {
            return f1;
        } else {
            return f2;
        }
    }

    public static Fish nicestFish(Fish... fishes) {
        Fish temp = fishes[0];
        for (int i = 1; i < fishes.length; i++) {
            if (fishes[i].getFriendliness() > temp.getFriendliness()) {
                temp = fishes[i];
            }
        }
        return temp;
    }

    public static void main(String[] args) {
        Fish amber = new Fish("Amber", "AngelFish", 5);
        Fish james = new Fish("James", "Guppy", 3);

        Fish nicestTwo = nicestFish(amber, james);
        System.out.println("Hasil nicestFish (2 ikan): " + nicestTwo.getName()
                + " (" + nicestTwo.getTypeOfFish() + ", keramahan = " + nicestTwo.getFriendliness() + ")");

        Fish nicestVarargs = nicestFish(amber, james);
        System.out.println("Hasil nicestFish (varargs): " + nicestVarargs.getName()
                + " (" + nicestVarargs.getTypeOfFish() + ", keramahan = " + nicestVarargs.getFriendliness() + ")");
    }
}
