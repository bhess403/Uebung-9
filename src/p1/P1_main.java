package p1;

import java.util.Random;

public class P1_main {

    public static Random rand = new Random();

    public static void main(String[] args) {
        System.out.println("Random 1 :");
        int[] test = randomArray(5);
        toString(test);
        System.out.println();

        System.out.println("Random 2 :");
        int[] test2 = randomArray2(6);
        toString(test2);
        System.out.println();

        System.out.println("Random 3 :");
        int[] test3 = randomArray3();
        toString(test3);
        System.out.println();

        System.out.println("Random 4 :");
        int[] test4 = randomArray4(4);
        toString(test4);
        System.out.println();

    }

    public static int[] randomArray(int x) {
        int[] randArray = new int[x];

        for (int i = 0; i < randArray.length; i++) {
            randArray[i] = rand.nextInt();
        }

        return randArray;
    }

    public static int[] randomArray2(int x) {
        int[] randArray = new int[x];

        for (int i = 0; i < randArray.length; i++) {
            randArray[i] = rand.nextInt(x);
        }

        return randArray;
    }

    public static int[] randomArray3() {
        int[] randArray = new int[6];

        for (int i = 0; i < randArray.length; i++) {
            randArray[i] = rand.nextInt(55, 76);
        }

        return randArray;
    }

    public static int[] randomArray4(int n) {
        int[] randArray = new int[n + 1];
        int sum = 0;

        for (int i = 0; i < n; i++) {
            randArray[i] = rand.nextInt(1, 51);
            sum += randArray[i];
        }
        int div = sum / n;

        randArray[n] = div;

        return randArray;
    }

    public static void toString(int[] a) {
        for (int i = 0; i < a.length; i++) {
            System.out.print("[" + a[i] + "]");
        }
    }
}
