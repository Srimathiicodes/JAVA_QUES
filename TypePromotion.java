class TypePromotion {

    static void show(Object value) {
        System.out.println(value.getClass().getSimpleName()
                + " : " + value);
    }

    public static void main(String[] args) {

        byte a = 10;
        byte b = 20;

        Object result1 = a + b;
        show(result1);

        char ch = 'A';
        int num = 10;

        Object result2 = ch + num;
        show(result2);

        int x = 10;
        x *= 2.5;

        System.out.println("Compound Assignment: " + x);

        int p = 10;
        int q = 3;

        System.out.println("Integer Division: " + p / q);
        System.out.println("Floating Division: " + (double) p / q);

        int large = 16777217;
        float f = large;

        System.out.println("Original: " + large);
        System.out.println("Float: " + f);
    }
}
