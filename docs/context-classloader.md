# Thread.contextClassLoader

## contextClassLoader 赋值

创建Thread示例时, contextClassLoader被赋值,取父线程的.
```java
private void init(ThreadGroup g, Runnable target, String name, long stackSize, AccessControlContext acc, boolean inheritThreadLocals) {
    // ...
    
    Thread parent = currentThread();
    SecurityManager security = System.getSecurityManager();
    
    // ...
    
    if (security == null || isCCLOverridden(parent.getClass()))
        this.contextClassLoader = parent.getContextClassLoader();
    else
        this.contextClassLoader = parent.contextClassLoader;
    
    // ...
}
```

```text
如果普通线程的 contextClassLoader 都是从创建它的线程继承的,那么就需要追溯到最初的线程——main 线程.
main 线程的 contextClassLoader 并不是通过 Java 代码中的 new Thread() 从另一个普通 Java 线程继承来的.
JVM 启动应用时,会创建一个初始线程,通常称为 main 线程.
在 JVM 启动初始化过程中,main 线程的 Context ClassLoader 会被设置为系统类加载器（System ClassLoader）.在普通应用中,系统类加载器通常是 Application ClassLoader.
```

```text
JDK 9 及之后的初始化过程

在较新的 OpenJDK 实现中,java.lang.System 的初始化阶段会明确执行类似操作：

ClassLoader scl = ClassLoader.initSystemClassLoader();
Thread.currentThread().setContextClassLoader(scl);

也就是：
1. 初始化系统类加载器.
2. 将当前初始线程的 Context ClassLoader 设置为系统类加载器.
```