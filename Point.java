public class Point {
    private int x;
    private int y;

    public Point() {
        this(0, 0);
    }

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void translate(int dx, int dy) {
        this.x += dx;
        this.y += dy;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public static void main(String[] args) {
        Point p = new Point();
        System.out.println("Coordonnées initiales : (" + p.getX() + ", " + p.getY() + ")");

        p.translate(3, 4);
        System.out.println("Après translation : (" + p.getX() + ", " + p.getY() + ")");
    }
}

