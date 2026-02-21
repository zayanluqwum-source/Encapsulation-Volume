public class RectangularPrism extends Shape {
    private double length;
    private double width;
    private double height;
    
    public RectangularPrism(double length, double width, double height) {
        if (length <= 0) {
            throw new IllegalArgumentException("Length must be positive");
        }
        if (width <= 0) {
            throw new IllegalArgumentException("Width must be positive");
        }
        if (height <= 0) {
            throw new IllegalArgumentException("Height must be positive");
        }
        this.length = length;
        this.width = width;
        this.height = height;
    }
    
    public double getLength() {
        return length;
    }
    
    public void setLength(double length) {
        if (length <= 0) {
            throw new IllegalArgumentException("Length must be positive");
        }
        this.length = length;
    }
    
    public double getWidth() {
        return width;
    }
    
    public void setWidth(double width) {
        if (width <= 0) {
            throw new IllegalArgumentException("Width must be positive");
        }
        this.width = width;
    }
    
    public double getHeight() {
        return height;
    }
    
    public void setHeight(double height) {
        if (height <= 0) {
            throw new IllegalArgumentException("Height must be positive");
        }
        this.height = height;
    }
    
    @Override
    public double getVolume() {
        return length * width * height;
    }
    
    @Override
    public String getShapeName() {
        return "Rectangular Prism (length: " + length + ", width: " + width + ", height: " + height + ")";
    }
}
