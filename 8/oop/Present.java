public abstract class Present {
    static int counter = 0;

    protected Present() {
        counter++;
    }

    public static int getCounter() {
        return counter;
    }

    abstract double surface();

    double computePaperSize() {
        // Oberfläche des Grundkörpers + 60% Verschnitt,
        double needed = surface()*1.60;
        // aufgerundet auf den nächsten halben Quadratmeter
        return Math.ceil(needed*2) / 2.0;
    }
}