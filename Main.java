public class Main {
    public static void main(String[] args) {
        System.out.println("====================================");
        System.out.println("   VOLUME CALCULATION PROGRAM");
        System.out.println("====================================");
        
        Shape sphere = new Sphere(5);
        Shape cylinder = new Cylinder(3, 10);
        Shape cone = new Cone(4, 12);
        Shape box = new RectangularPrism(5, 8, 6);
        
        sphere.displayInfo();
        cylinder.displayInfo();
        cone.displayInfo();
        box.displayInfo();
        
        double totalVolume = sphere.getVolume() + cylinder.getVolume() + 
                           cone.getVolume() + box.getVolume();
        System.out.println("\n====================================");
        System.out.println("Total volume of all shapes: " + String.format("%.2f", totalVolume));
        System.out.println("====================================");
        
        System.out.println("\n--- Demonstrating Encapsulation ---");
        System.out.println("Original Sphere volume: " + String.format("%.2f", sphere.getVolume()));
        
        ((Sphere) sphere).setRadius(7);
        System.out.println("After changing radius to 7:");
        System.out.println("New Sphere volume: " + String.format("%.2f", sphere.getVolume()));
        
        System.out.println("\nOriginal Cylinder volume: " + String.format("%.2f", cylinder.getVolume()));
        ((Cylinder) cylinder).setHeight(15);
        System.out.println("After changing height to 15:");
        System.out.println("New Cylinder volume: " + String.format("%.2f", cylinder.getVolume()));
        
        System.out.println("\n--- Demonstrating Error Handling ---");
        try {
            Shape invalidSphere = new Sphere(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("Error caught: " + e.getMessage());
        }
        
        try {
            Shape invalidCylinder = new Cylinder(3, 0);
        } catch (IllegalArgumentException e) {
            System.out.println("Error caught: " + e.getMessage());
        }
    }
}
