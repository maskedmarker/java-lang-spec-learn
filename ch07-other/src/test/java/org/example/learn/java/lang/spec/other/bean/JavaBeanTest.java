package org.example.learn.java.lang.spec.other.bean;

import org.junit.Test;

import java.beans.BeanInfo;
import java.beans.IntrospectionException;
import java.beans.Introspector;
import java.beans.PropertyDescriptor;

/**
 * 根据 JavaBeans Specification，如果一个属性的类型是基本类型 boolean，其 Getter 和 Setter 方法命名规则如下：
 *  JavaBeans 规范允许基本类型 boolean 使用 is 前缀作为 Getter。对于 Boolean 包装类型，标准 Getter 使用 get 前缀。
 *      如果getter/setter命名错误,在Java Introspector、Spring Bean 属性解析以及 ORM 框架中都可能产生影响
 *
 *  JavaBeans 规范定义的 Property 本质上是一个逻辑属性（Logical Property）,不要求必须存在对应的成员变量（Field）
 */
public class JavaBeanTest {

    private static class MyBean {
        String name;
        boolean isOk;
        Boolean active;
        Boolean enable;  // 错误示范


        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        // boolean类型的getter用is-xxx
        public boolean isOk() {
            return isOk;
        }

        public void setOk(boolean ok) {
            isOk = ok;
        }

        // Boolean类型的getter用get-xxx
        public Boolean getActive() {
            return active;
        }

        public void setActive(Boolean active) {
            this.active = active;
        }

        // 错误示范
        public Boolean isEnable() {
            return enable;
        }

        public void setEnable(Boolean enable) {
            this.enable = enable;
        }

        // 逻辑属性
        public String getMockName() {
            return "my-bean";
        }

        public void setMockName(String name) {
            // do not support
        }
    }

    @Test
    public void test0() throws IntrospectionException {
        // Introspector主要依据是 Getter 和 Setter 方法，而不是字段。
        // 如果bean只有Getter/Setter而没有对应的Field,那么Introspector也会会正常识别
        // JavaBeans 规范定义的 Property 本质上是一个逻辑属性（Logical Property）,不要求必须存在对应的成员变量（Field）
        BeanInfo beanInfo = Introspector.getBeanInfo(MyBean.class);

        for (PropertyDescriptor pd : beanInfo.getPropertyDescriptors()) {
            System.out.println("属性名称: " + pd.getName());
            System.out.println("属性类型: " + pd.getPropertyType());
            System.out.println("Getter: " + pd.getReadMethod());
            System.out.println("Setter: " + pd.getWriteMethod());
            System.out.println("-------------------------");
        }
    }

    @Test
    public void test1() throws IntrospectionException {
        BeanInfo beanInfo = Introspector.getBeanInfo(MyBean.class);

        // enable的getter是找不到的,因为不符合java-bean-spec的命名规范
        for (PropertyDescriptor pd : beanInfo.getPropertyDescriptors()) {
            if ("enable".equals(pd.getName())) {
                System.out.println(pd.getReadMethod());
            }
        }
    }

    @Test
    public void test2() throws IntrospectionException {
        BeanInfo beanInfo = Introspector.getBeanInfo(MyBean.class);

        // mockName符合java-bean-spec的命名规范
        for (PropertyDescriptor pd : beanInfo.getPropertyDescriptors()) {
            if ("mockName".equals(pd.getName())) {
                System.out.println(pd.getReadMethod());
                System.out.println(pd.getWriteMethod());
            }
        }
    }
}
