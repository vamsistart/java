class Typecast{
    public static void main(String[] args) {
        System.out.println("Widening conversion");
        int myint = 100;
        float myfloat = myint;
        double mydouble = myfloat;
        System.out.println("original int value: "+myint);
        System.out.println("converted to float value: "+myfloat);
        System.out.println("converted to double value: "+mydouble);

        System.out.println("\n narrowing conversion");

        double double1 = 123.22;
        int myinit1 = (int) double1;
        byte mybyte = (byte) myinit1;
        System.out.println("original double value: "+double1);
        System.out.println("converted to int value: "+myinit1);
        System.out.println("converted to byte value: "+mybyte);
    }
}