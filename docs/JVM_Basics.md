# JVM Basics

## JDK, JRE and JVM

- **JVM (Java Virtual Machine):** the engine that actually runs a Java program. It reads bytecode and executes it on your computer. Each operating system (Windows, macOS, Linux) has its own JVM.
- **JRE (Java Runtime Environment):** the JVM plus the standard libraries (like `String`, `ArrayList`, `Scanner`). It is everything needed to **run** a Java program.
- **JDK (Java Development Kit):** the JRE plus developer tools such as the compiler `javac`, the debugger and `jar`. It is everything needed to **write and build** Java programs.

In short: **JDK = JRE + development tools**, and **JRE = JVM + libraries**. Developers install the JDK; someone who only runs Java apps needs just a runtime.

## What is bytecode?

When we compile `Main.java` with `javac`, Java does not create a Windows or Mac program. It creates `Main.class`, which contains **bytecode**: a set of simple instructions written for the JVM, not for any particular processor. The JVM reads this bytecode and converts it into instructions the real machine understands while the program runs.

## "Write once, run anywhere"

Because the compiler produces bytecode instead of machine-specific code, the same `.class` files can run on any computer that has a JVM. I can compile LearnTrack on Windows, copy the `out` folder to a Linux or Mac machine, and run it there without changing or recompiling the code.

The JVM handles the differences between operating systems, so the programmer writes the code once and it runs everywhere a JVM exists. This is the meaning of Java's slogan "write once, run anywhere".
