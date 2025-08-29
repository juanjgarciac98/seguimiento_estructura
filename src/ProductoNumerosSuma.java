public class ProductoNumerosSuma {

    public static int producto(int a, int b) {

        if (b == 0) {
            return 0;
        }

        if (b > 0) {
            return a + producto(a, b - 1);
        }

        return -producto(a, -b);
    }

    public static void main(String[] args) {

        System.out.println("3 * 4 = " + producto(3, 4));   // 12
        System.out.println("5 * 0 = " + producto(5, 0));   // 0
        System.out.println("7 * -3 = " + producto(7, -3)); // -21
    }

}
