public class Exercise5_Rectangle {

    // Private attributes
    private double length;
    private double width;
    private String color;
    private boolean filled;

    // Default constructor
    public Exercise5_Rectangle() {
        this.length = 1.0;
        this.width = 1.0;
        this.color = "white";
        this.filled = false;
    }

    // Constructor with length and width
    public Exercise5_Rectangle(double length, double width) {
        setLength(length);
        setWidth(width);
        this.color = "white";
        this.filled = false;
    }

    // Full parameterized constructor
    public Exercise5_Rectangle(double length, double width, String color, boolean filled) {
        setLength(length);
        setWidth(width);
        this.color = color;
        this.filled = filled;
    }

    // Getters
    public double getLength() { return length; }
    public double getWidth() { return width; }
    public String getColor() { return color; }
    public boolean isFilled() { return filled; }

    // Setters with validation
    public void setLength(double length) {
        if (length > 0) {
            this.length = length;
        } else {
            System.out.println("Length must be positive.");
        }
    }

    public void setWidth(double width) {
        if (width > 0) {
            this.width = width;
        } else {
            System.out.println("Width must be positive.");
        }
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setFilled(boolean filled) {
        this.filled = filled;
    }

    // Calculate area
    public double calculateArea() {
        return length * width;
    }

    // Calculate perimeter
    public double calculatePerimeter() {
        return 2 * (length + width);
    }

    // Calculate diagonal
    public double calculateDiagonal() {
        return Math.sqrt(length * length + width * width);
    }

    // Check if square
    public boolean isSquare() {
        return length == width;
    }

    // Resize by factor
    public void resize(double factor) {
        if (factor > 0) {
            length *= factor;
            width *= factor;
        } else {
            System.out.println("Resize factor must be positive.");
        }
    }

    // Compare rectangles by area
    public int compare(Exercise5_Rectangle other) {
        double thisArea = this.calculateArea();
        double otherArea = other.calculateArea();
        if (thisArea > otherArea) return 1;
        else if (thisArea < otherArea) return -1;
        else return 0;
    }

    // Display info
    public void displayInfo() {
        System.out.println("Rectangle Info:");
        System.out.println("Length: " + length);
        System.out.println("Width: " + width);
        System.out.println("Color: " + color);
        System.out.println("Filled: " + filled);
        System.out.println("Area: " + calculateArea());
        System.out.println("Perimeter: " + calculatePerimeter());
        System.out.println("Diagonal: " + calculateDiagonal());
        System.out.println("Is Square: " + isSquare());
        System.out.println("-----------------------------");
    }

    // Main method for testing
    public static void main(String[] args) {
        System.out.println("=== Rectangle Geometry Exercise ===\n");

        // Create rect1 using default constructor
        Exercise5_Rectangle rect1 = new Exercise5_Rectangle();

        // Create rect2 with length=10, width=5
        Exercise5_Rectangle rect2 = new Exercise5_Rectangle(10, 5);

        // Create rect3 as a square with length=7, width=7, color="blue", filled=true
        Exercise5_Rectangle rect3 = new Exercise5_Rectangle(7, 7, "blue", true);

        // Display info for all rectangles
        rect1.displayInfo();
        rect2.displayInfo();
        rect3.displayInfo();

        // Check which rectangles are squares
        System.out.println("rect1 is square? " + rect1.isSquare());
        System.out.println("rect2 is square? " + rect2.isSquare());
        System.out.println("rect3 is square? " + rect3.isSquare());

        // Compare rect1 with rect2
        int comparison = rect1.compare(rect2);
        if (comparison > 0) {
            System.out.println("rect1 is larger than rect2");
        } else if (comparison < 0) {
            System.out.println("rect1 is smaller than rect2");
        } else {
            System.out.println("rect1 and rect2 are equal in area");
        }

        // Resize rect1 by factor of 3
        rect1.resize(3);

        // Display rect1 info after resize
        rect1.displayInfo();

        // Calculate and display total area of all rectangles
        double totalArea = rect1.calculateArea() + rect2.calculateArea() + rect3.calculateArea();
        System.out.println("Total area of all rectangles: " + totalArea);

        System.out.println("\n=== Exercise Complete ===");
    }
}
