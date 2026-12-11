package p1;

class Square extends Rectangle {

    // Default Constructor
    public Square() {
    }

    // Parameterized Constructor
    public Square(double side) {
        super(side, side);
    }

    // Constructor with Shape properties
    public Square(double side, String color, boolean filled) {
        super(side, side, color, filled);
    }

    // Getter
    public double getSide() {
        return width;
    }

    // Setter
    public void setSide(double side) {
        this.width = side;
        this.length = side;
    }
    public void setWidth(double width) {
        this.width = width;
        this.length = width;
    }
    public void setLength(double length) {
        this.width = length;
        this.length = length;
    }

    // toString
    @Override
    public String toString() {
        return "Square[" + super.toString() + "]";
    }
}