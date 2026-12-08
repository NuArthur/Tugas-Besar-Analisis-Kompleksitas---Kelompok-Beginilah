public class algoritmaFpbRekursif {

    public static int fpbRekursif(int a, int b) {
        if (b == 0) {
            return a;
        } else {
            return fpbRekursif(b, a % b);
        }
    }

    public static void main(String[] args) {
        System.out.println("FPB Rekursif (252, 105): " + fpbRekursif(252, 105));
    }
}
