import java.util.Random;

public class Clock {
   private int h;      
   private int min; 
   public int getMin() {
      return min;
   }
   public int getH() {
      return h;
   }
   
   // hier bitte verschieden Konstruktoren einfuegen
   public Clock(int h, int min) {
      // calculate total minutes to handle overflow
      int totalMinutes = (h * 60) + min;
      this.h = (totalMinutes / 60) % 24;
      this.min = totalMinutes % 60;
   }

   public Clock(int min) {
      this.h = (min / 60) % 24;
      this.min = min % 60;
   }

   public Clock(String s) {
      String[] parts = s.split(":");
      int parsedH = Integer.parseInt(parts[0]);
      int parsedMin = Integer.parseInt(parts[1]);
      
      int totalMinutes = (parsedH * 60) + parsedMin;
      this.h = (totalMinutes / 60) % 24;
      this.min = totalMinutes % 60;
   }

   public Clock add(int min) {
      // hier bitte Quelltext einfuegen
      return new Clock(this.h, this.min + min);
   }

   public Clock add(Clock c) {
      // hier bitte Quelltext einfuegen
      return new Clock(this.h + c.getH(), this.min + c.getMin());
   }
   
   public String toString() {
      // hier bitte Quelltext einfuegen
      String hStr = "" + h;
      String minStr = "" + min;

      // add leading zeros
      if (h < 10) hStr = "0" + h;
      if (min < 10) minStr = "0" + min;

      return hStr + ":" + minStr;
   }

   public static void main(String[] args) {
      // hier bitte Testrahmen einfuegen
      Clock c1 = new Clock(12, 45);
      Clock c2 = new Clock(125); 
      Clock c3 = new Clock("23:55");

      System.out.println("Time 1: " + c1);
      System.out.println("Time 2 (125 min): " + c2);
      
      // test add
      Clock c4 = c1.add(20); 
      System.out.println("12:45 + 20 min = " + c4);

      // test overflow
      Clock c5 = c3.add(10);
      System.out.println("23:55 + 10 min = " + c5);

      // random test
      Random r = new Random();
      Clock random = new Clock(r.nextInt(24), r.nextInt(60));
      System.out.println("Random time: " + random);
   }
}