public class MedianOfThree {
    //---------------------------------------------------------------------------//
    public static int median(int a, int b, int c) {
        int[] nums = {a, b, c};
        int max = a;
        int min = c;
        int sum = 0;

        for (int i = 0; i < 3; i++) { // finding the maximum value
            if (nums[i] > max) {
                max = nums[i];
            }
            sum += nums[i];
        }

        for (int i = 0; i < 3; i++) { // finding the minimum
            if (nums[i] < min) {
                min = nums[i];
            }
        }

        return sum - (max + min);
    }

    //---------------------------------------------------------------------------//
    public static int median2(int a, int b, int c) {
        int Max;
        int Second;
        int Min;

        if (a > b && a > c) {
            Max = a;
            Second = c;
            Min = b;
            if (b > c) {
                Second = b;
                Min = c;
            }
        } else if (b > a && b > c) {
            Max = b;
            Second = c;
            Min = a;
            if (a > c) {
                Second = a;
                Min = c;
            }
        } else {
            Max = c;
            Second = a;
            Min = b;
            if (b > a) {
                Second = b;
                Min = a;
            }
        }

        return Second;
    }

    //---------------------------------------------------------------------------//
    public static void main(String[] args) {
        System.out.println(median(23, 100, 5));
        System.out.println(median2(23, 100, 5));

    }
}
