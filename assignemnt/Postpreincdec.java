public class Postpreincdec {
    public static void main(String[] args) {
        int a = 5;
        int b = 5;

        System.out.println("Initial values: a = " + a + ", b = " + b);

    
        int preInc = ++a;
        System.out.println("After pre-increment (++a): a = " + a + ", result = " + preInc);

        int postInc = b++;
        System.out.println("After post-increment (b++): b = " + b + ", result = " + postInc);

        a = 5;
        b = 5;

        int preDec = --a;
        System.out.println("After pre-decrement (--a): a = " + a + ", result = " + preDec);

        int postDec = b--;
        System.out.println("After post-decrement (b--): b = " + b + ", result = " + postDec);
    }
}
