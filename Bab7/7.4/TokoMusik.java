class Instrument {
    private String name;
    private double price;
    private boolean onSale;

    public Instrument(String name, double price, boolean onSale) {
        this.name = name;
        this.price = price;
        this.onSale = onSale;
    }

    public String getName() {
        return name;
    }

    public boolean isOnSale() {
        return onSale;
    }

    public double getPrice() {
        if (onSale) {
            return price * 0.85;
        }
        return price;
    }

    public double getEmployeePrice() {
        return getPrice() * 0.75; 
    }
}

class StringInstrument extends Instrument {
    private int numStrings;

    public StringInstrument(String name, double price, boolean onSale, int numStrings) {
        super(name, price, onSale);
        this.numStrings = numStrings;
    }

    public int getNumStrings() {
        return numStrings;
    }
}

class Guitar extends StringInstrument {
    private boolean isElectric;

    public Guitar(String name, double price, boolean onSale, int numStrings, boolean isElectric) {
        super(name, price, onSale, numStrings);
        this.isElectric = isElectric;
    }

    public boolean isElectric() {
        return isElectric;
    }
}

public class TokoMusik {
    public static void main(String[] args) {
        Guitar g = new Guitar("Fender Stratocaster", 1000.0, true, 6, true);
        System.out.println("Alat Musik      : " + g.getName());
        System.out.println("Jumlah Senar    : " + g.getNumStrings());
        System.out.println("Harga Jual      : $" + g.getPrice());
        System.out.println("Harga Karyawan  : $" + g.getEmployeePrice());
    }
}
