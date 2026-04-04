public class Cylinder extends Present {
    private double height = 1; // in meters
    private double radius = 1; // in meters

    Cylinder(double height, double radius) {
        this.height = height;
        this.radius = radius;
    }
	
    public String toString(){
        return "Cylinder with height " + height + " meters and" + " radius "+ radius + " meters";
    }
    
    @Override
    public double surface() {
        //surface of a cylinder 2 pi r squared + 2 pi r h
        return 2*Math.PI*radius*(radius+height);    
    }
}