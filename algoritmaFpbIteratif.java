public class algoritmaFpbIteratif {

    public static int fpbIteratif(int a, int b) {
        while (b != 0) {
            int r = a % b; 
            a = b;         
            b = r;
        }
        return a;
    }

    public static void main(String[] args) {
        System.out.println("FPB Iteratif (252, 105): " + fpbIteratif(252, 105));
    }
}