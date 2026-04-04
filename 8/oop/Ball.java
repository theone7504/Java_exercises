public class Ball extends Present {
    private double radius = 1; // in meters

    Ball(double radius) {
        this.radius = radius;
    }

    public String toString(){
        return "Ball with " + radius +" meters radius";
    }

    @Override
    public double surface() {
        return (4*Math.PI*radius*radius);
    }

}