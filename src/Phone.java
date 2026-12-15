class Phones {
    String brand;
    int batteryPercent;

    // constructor 1, no parameters (a "default")
    Phones(){
        this("Unknown", 100);
    }
    // parameterised constructors
    Phones(String brand, int batteryPercent) {
        this.brand = brand;
        this.batteryPercent = batteryPercent;
    }

    @Override
    public String toString() {
        return brand + " [" + batteryPercent + "%]";
    }
}

public class Phone{
    public static void main(String[] args){
        Phones phones = new Phones(); // uses default constructors
        Phones phones2 = new Phones("Tecno", 46);

        System.out.println(phones); // default
        System.out.println(phones2);

    }
}

