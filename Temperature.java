public class Temperature {
    private double value;

    public Temperature(double value) {
        if (value < -273.15) {
            throw new IllegalArgumentException("La valeur est inférieure au zéro absolu !");
        }
        this.value = value;
    }

    public double getValue() {
        return value;
    }

    public void setValue(double value) {
        if (value < -273.15) {
            throw new IllegalArgumentException("La valeur est inférieure au zéro absolu !");
        }
        this.value = value;
    }

    public static void main(String[] args) {
        Temperature t1 = new Temperature(25.0);
        System.out.println("Température valide : " + t1.getValue());

        try {
            Temperature t2 = new Temperature(-300.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur : " + e.getMessage());
        }

        try {
            t1.setValue(-500.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}
