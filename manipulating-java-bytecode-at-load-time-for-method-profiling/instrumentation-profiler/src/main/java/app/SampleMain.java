package app;

public class SampleMain
{
    public static void main(String[] args) {
        method1();
        method2();
    }

    private static void method2() {
        for (int i = 0; i < 20; i++) {
            Math.cbrt(i);
        }
    }

    public static void method1()
    {
        for (int i = 0; i < 100; i++) {
            Math.cbrt(i);
        }
    }
}
