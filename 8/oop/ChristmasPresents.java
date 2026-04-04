public class ChristmasPresents {
	public static void main(String[] args) {
	    //implement test cases
		Present[] presents = {
					new Cylinder(0.3, 0.1),
					new Cylinder(0.3, 0.1),
					new Ball(0.2),
					new Ball(0.2),
					new Cylinder(0.4, 0.1),
					new Cylinder(0.3, 0.15),
					new Cuboid(0.2, 0.44, 0.2),
					new Cuboid(0.2, 0.44, 0.2),
					new Cuboid(0.2, 0.44, 0.2)
        };
	    //calculate paper size of all presents
		double totalPaper = 0;
        for (Present p : presents) {
            totalPaper += p.computePaperSize();
        }	
	    //calculate total price for wrapping paper
		double totalPrice = totalPaper * 1.67;
		//testing
		for (Present p : presents) {
            System.out.println(" wrapping: " + p.toString());
        }
		System.out.println("Total paper needed: " + totalPaper + " squared meters");
        System.out.println("Total price: " + totalPrice + " Euros");
	}
}