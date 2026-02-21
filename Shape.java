public abstract class Shape {
    
    public abstract double getVolume();
    
    public abstract String getShapeName();
    
    public void displayInfo() {
        System.out.println("\n" + getShapeName());
        System.out.println("Volume: " + String.format("%.2f", getVolume()) + " cubic units");
    }
}
