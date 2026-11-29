package org.example.learn.java.lang.spec.system;

import org.junit.Test;

public class ClassLoaderHierarchyTest {

    @Test
    public void test0() {
        ClassLoader cl = ClassLoaderHierarchyTest.class.getClassLoader();
        // Application-ClassLoader
        System.out.println("应用代码的类加载器: " + cl.getClass().getSimpleName());
    }

    @Test
    public void test1() {
        ClassLoader cl = ClassLoaderHierarchyTest.class.getClassLoader();

        System.out.println("类加载器的层级:");
        while (cl != null) {
            System.out.println("cl = " + cl);
            cl = cl.getParent();
        }
        System.out.println("Bootstrap-ClassLoader是C++实现的,不是Java对象,所以Extension-ClassLoader的parent属性是null.");

        // Bootstrap-ClassLoader是C++实现的,不是Java对象,所以Extension-ClassLoader的parent属性是null.
        // 但是Bootstrap-ClassLoader <- Extension-ClassLoader <- Application-ClassLoader 这个加载层级结构是确定的.
        // Extension-ClassLoader在jdk9+后改为Platform-ClassLoader
    }
}
