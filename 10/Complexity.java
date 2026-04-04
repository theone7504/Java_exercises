public class Complexity {

    public static void main(String[] args) {
        System.out.println("Tabelle der Komplexitäten");
        System.out.println("ein Rechenschritt: 1 Nanosekunde (10^(-9)sec)");
        
        // Table Header
        System.out.println(String.format("%s%10s%10s%10s%13s%13s%20s", 
                "k", "ldn", "n", "n*ldn", "n^2", "n^3", "2^n"));

        for (int k = 1; k <= 10; k++) {
            long n = (long) Math.pow(10, k);
            
            // Calculate complexity in nanoseconds
            double ldn = Math.log(n) / Math.log(2);
            double n_ldn = n * ldn;
            double n2 = Math.pow(n, 2);
            double n3 = Math.pow(n, 3);
            
            // Special handling for 2^n
            String twoN;
            if (k == 1) {
                twoN = formatTime(Math.pow(2, 10)); // 2^10 = 1024 ns
            } else if (k == 2) {
                twoN = "4 * 10^13 years";
            } else {
                twoN = "infinity";
            }
            
            System.out.println(String.format("%d%10s%10s%10s%13s%13s%20s", 
                k, formatTime(ldn), formatTime((double)n), formatTime(n_ldn), 
                formatTime(n2), formatTime(n3), twoN));
        }
    }

    public static String formatTime(double ns) {
        if (ns < 1000) return String.format("%.0f ns", ns);
        
        double us = ns / 1000;
        if (us < 1000) return String.format("%.0f us", us);
        
        double ms = us / 1000;
        if (ms < 1000) return String.format("%.0f ms", ms);
        
        double s = ms / 1000;
        if (s < 60) return String.format("%.0f s", s);
        
        double min = s / 60;
        if (min < 60) return String.format("%.0f min", min);
        
        double h = min / 60;
        if (h < 24) return String.format("%.0f h", h);
        
        double d = h / 24;
        if (d < 365) return String.format("%.0f days", d);
        
        double y = d / 365;
        if (y > 100000) return ">10^" + (int)Math.log10(y) + " y";
        return String.format("%.0f y", y);
    }
}