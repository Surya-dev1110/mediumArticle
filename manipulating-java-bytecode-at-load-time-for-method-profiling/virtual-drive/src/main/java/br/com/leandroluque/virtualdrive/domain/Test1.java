package br.com.leandroluque.virtualdrive.domain;

public class Test1
{
    public static void testmethod1()
    {
        System.out.println("im test 1");
        testmethod2();
    }
    public static void testmethod2()
    {
        for (int i = 0; i < 100; i++) {
            Math.cbrt(i);
        }
        testmethod3();
    }
    public static void testmethod3()
    {
        for (int i = 0; i < 500; i++) {
            Math.cbrt(i);
        }

    }
}
