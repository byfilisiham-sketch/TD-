public class Rectangle2 {
    private double width;
    private double height;

    public Rectangle2() {
        this.width = 0;
        this.height = 0;
    }

    public Rectangle2(double width, double height) {
        setWidth(width);
        setHeight(height);
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    public void setWidth(double width) {
        if (width < 0) {
            throw new IllegalArgumentException("La largeur ne peut pas être négative !");
        }
        this.width = width;
    }

    public void setHeight(double height) {
        if (height < 0) {
            throw new IllegalArgumentException("La hauteur ne peut pas être négative !");
        }
        this.height = height;
    }

    public double area() {
        return width * height;
    }

    public static void main(String[] args) {
        Rectangle2 r1 = new Rectangle2();
        Rectangle2 r2 = new Rectangle2();

        r1.setWidth(5.2);
        r1.setHeight(2.5);

        r2.setWidth(3.0);
        r2.setHeight(4.0);

        System.out.println("Aire du rectangle 1 = " + r1.area());
        System.out.println("Aire du rectangle 2 = " + r2.area());

        try {
            r1.setWidth(-1);
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}
