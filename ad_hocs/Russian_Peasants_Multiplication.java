public class Russian_Peasants_Multiplication {
    public static int Peasants(int x, int y){
        int product = 0;
        if(x == 0 || y==0) return 0;
        while(x > 0){            
            if(x%2 != 0){
            product += y;
            }
            x /= 2;
            y *= 2;


        }
        return product;
    }
    public static int rec_Peasants(int x, int y){
        if (x == 0) return 0; 

        if(x == 1){
            return (y);
        }
        else if(x%2 == 0) return rec_Peasants(x/2, y*2);
        else{
            return (y + rec_Peasants(x/2, y*2));
        }
    }

    public static void main(String[] args) {
    System.out.println(Peasants(9,5 ));
    System.out.println(rec_Peasants(9,5));
  }
    
}
