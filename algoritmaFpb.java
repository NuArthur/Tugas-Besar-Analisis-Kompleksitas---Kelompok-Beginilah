package Java;

public class algoritmaFpb {

    // versi Rekursif
    public static int fpbRekursif(int a, int b) {
        if (b == 0) {
            return a;
        } else {
            return fpbRekursif(b, a % b);
        }
    }

    // versi Iteratif
    public static int fpbIteratif(int a, int b) {
        while (b != 0) {
            int r = b;
            b = a % b;
            a = r;
        }
        return a;
    }

    public static void main(String[] args) {
        System.out.println("FPB Rekursif (252, 105): " + fpbRekursif(252, 105));
        System.out.println("FPB Iteratif (252, 105): " + fpbIteratif(252, 105));
    }
}
