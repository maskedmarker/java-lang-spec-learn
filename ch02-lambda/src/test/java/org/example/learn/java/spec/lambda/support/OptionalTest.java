package org.example.learn.java.spec.lambda.support;

import org.junit.Test;

import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class OptionalTest {

    @Test
    public void testMap1() {
        Optional<User> user = Optional.of(new User());
        // 注意观察map方法的返回值类型是Optional<Optional<XXXX>>
        Optional<Optional<Address>> result = user.map(u -> Optional.ofNullable(u.getAddress()));
        System.out.println("result = " + result);
    }

    @Test
    public void testMap2() {
        Optional<User> user = Optional.of(new User());
        // Optional.map方法的入参mapper不需要对结果进行Optional.ofNullable封装,Optional.map自己会处理的
        Optional<Address> result = user.map(u -> u.getAddress());
        System.out.println("result = " + result);
    }

    @Test
    public void testFlatMap() {
        Optional<User> user = Optional.of(new User());
        // Optional.flatMap方法的入参mapper需要对结果进行Optional.ofNullable封装,Optional.flatMap自己不会处理的
        Optional<Address> result = user.flatMap(u -> Optional.ofNullable(u.getAddress()));
        System.out.println("result = " + result);
    }

    /**
     * 可以讲flatMap和map串起来使用
     *
     */
    @Test
    public void testMapAll() {
        Optional<User> user = Optional.of(new User());
        String city = user.flatMap(u -> Optional.of(u).map(User::getAddress).map(Address::getCity)).orElse(Address.Default);
        System.out.println("city = " + city);
    }



    class User {
        private Address address;

        public Address getAddress() {
            return address;
        }
    }

    class Address {
        public static final String Default = "beijing";

        private String city;

        public String getCity() {
            return city;
        }
    }
}
