# 类加载器

## JDK 8 中,常见的类加载器

```text
JDK 8 中,常见的类加载器有三个：

Bootstrap ClassLoader       (加载 Java 核心类库)
        ⬇
Extension ClassLoader       (加载 JDK 扩展目录中的类库)
        ⬇
Application ClassLoader     (加载应用 ClassPath 中的类)


Bootstrap ClassLoader 主要从 rt.jar 等核心运行库中加载类.
Extension ClassLoader负责加载 JDK 扩展目录中的类库(<JAVA_HOME>/jre/lib/ext)
Application ClassLoader负责加载应用程序 ClassPath 中的类
```

```text
Extension ClassLoader 的父加载器确实是 Bootstrap ClassLoader.但这里有一个容易混淆的地方：
Bootstrap ClassLoader 是由 JVM 实现的,不是一个普通的 Java ClassLoader 对象.
因此,extClassLoader.getParent() 返回 null,并不意味着 Extension ClassLoader 没有父加载器.
而 Bootstrap ClassLoader 并不是一个 Java 层的 ClassLoader 实例,因此无法直接存储在这个 parent 字段中.
```



## JDK 9 之后的变化

```text
JDK 9 引入模块系统后,传统的 Extension ClassLoader 被移除

Bootstrap ClassLoader
        ⬇
Platform ClassLoader
        ⬇
Application ClassLoader
```

```text
JDK 9+ 内部确实存在 BootClassLoader 这样的 Java 类,但它主要是内部加载器架构中的辅助实现(用于实现getResource(xxx),并非用来加载类),并不意味着传统意义上的 Bootstrap ClassLoader 已经变成了普通 Java 对象.
```



## 一个非常重要的补充：类加载器与类身份

```text
在 Java 中,一个类的身份不仅由类的全限定名决定,还由：全限定名 + 定义该类的 ClassLoader   共同决定.
```