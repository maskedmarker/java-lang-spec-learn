package org.example.learn.java.spec.lambda.support;

import org.junit.Test;

import java.util.Optional;

public class OptionalBasicTest {

    @Test(expected = NullPointerException.class)
    public void test11() {
        // Optional.of 入参必须为非null
        Optional<String> optional = Optional.of(null);
    }

    @Test(expected = NullPointerException.class)
    public void test12() {
        Optional<String> optional = Optional.ofNullable(null);
        // optional值为null时, optional.get()抛空指针
        System.out.println("optional.get() = " + optional.get());
    }

    @Test(expected = NullPointerException.class)
    public void test13() {
        Optional<String> optional = Optional.of(null);
        // optional值为null时, 可以使用orElse提供默认值,避免空指针
        System.out.println("optional.orElse() = " + optional.orElse(null));
    }

    @Test(expected = NullPointerException.class)
    public void test14() {
        Optional<String> optional = Optional.of(null);
        // optional值为null时, 可以使用orElseGet提供默认值的suppler,避免空指针
        System.out.println("optional.orElse() = " + optional.orElseGet(() -> null));
    }
}
