public class Rectangle {
    public double width;
    public double height;

    public static void main(String[] args) {
        Rectangle r1 = new Rectangle();
        r1.width = 5.2;
        r1.height = 2.5;

        Rectangle r2 = new Rectangle();
        r2.width = 5.2;
        r2.height = 2.5;

        double aire1 = r1.width * r1.height;
        double aire2 = r2.width * r2.height;

        System.out.println("Aire du rectangle 1 = " + aire1);
        System.out.println("Aire du rectangle 2 = " + aire2);
    }
}
