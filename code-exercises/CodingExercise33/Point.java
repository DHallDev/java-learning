// Coding Exercise 33 Solution:
// See README.md for full challenge description
public class Point {
    private int x;
    private int y;

    public Point() {
        this(0,0);
    }

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public double distance() {
        return distance(0,0);
    }

    public double distance(Point point) {
        int diffX = x - point.getX();
        int diffY = y - point.getY();
        return Math.sqrt(Math.pow(diffX, 2) + Math.pow(diffY, 2));
    }

    public double distance(int x, int y) {
        Point newPoint = new Point(x, y);
        return distance(newPoint);
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }
}
