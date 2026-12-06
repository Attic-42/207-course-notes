/** A rectangle with a width and a height that can be measured, scaled, and compared. */
public class Rectangle {
    private double width;
    private double height;

    /**
     * Creates a rectangle with the given dimensions.
     *
     * @param width the rectangle's width
     * @param height the rectangle's height
     */
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    /**
     * Returns the area of this rectangle.
     *
     * @return width times height
     */
    public double area() {
        return width * height;
    }

    /**
     * Scales the rectangle.
     *
     * @param factor the amount to multiply both the width and the height by
     */
    public void scale(double factor) {
        width = width * factor;
        height = height * factor;
    }

    /**
     * Returns whether this rectangle has a larger area than {@code other}.
     *
     * @param other the rectangle to compare with
     * @return true iff this rectangle's area is strictly greater than other's
     */
    public boolean isLargerThan(Rectangle other) {
        return area() > other.area();
    }
}
