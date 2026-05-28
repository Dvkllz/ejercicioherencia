package diagrama3_figuras;

public class Shape {
    private boolean filled = true;

    public Shape() {}

    public Shape(boolean filled) {
        this.filled = filled;
    }

    public boolean isFilled() {
        return filled;
    }

    public void setFilled(boolean filled) {
        this.filled = filled;
    }

    @Override
    public String toString() {
        return "Shape[filled=" + filled + "]";
    }
}