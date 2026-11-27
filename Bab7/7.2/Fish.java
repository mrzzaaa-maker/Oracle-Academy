public class Fish {
    String name;
    String typeOfFish;
    int friendliness;

    public Fish() {
        this.name = "Unnamed";
        this.typeOfFish = "Unknown";
        this.friendliness = 3;
    }

    public Fish(String t, int f) {
        this.name = "Unnamed";
        this.typeOfFish = t;
        this.friendliness = f;
    }

    public Fish(String name, String t, int f) {
        this.name = name;
        this.typeOfFish = t;
        this.friendliness = f;
    }

    public int getFriendliness() {
        return friendliness;
    }

    public String getName() {
        return name;
    }

    public String getTypeOfFish() {
        return typeOfFish;
    }
}
