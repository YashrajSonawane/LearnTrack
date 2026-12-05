# Setup Instructions

## JDK version used

- **JDK 21** (Eclipse Temurin / Oracle JDK 21)
- IDE: IntelliJ IDEA Community Edition

> Check your own version with `java -version` and update the line above if it is different.

## Installing the JDK (Windows)

1. Download JDK 21 from https://adoptium.net (Temurin) and run the installer.
2. On the installer screen, enable **"Set JAVA_HOME variable"** and **"Add to PATH"**.
3. Open a new Command Prompt and check:
   ```
   java -version
   javac -version
   ```
   Both should print version 21.

## Hello World

`HelloWorld.java`:
```java
public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello World");
    }
}
```

Compile and run in the terminal:
```
javac HelloWorld.java     // creates HelloWorld.class (bytecode)
java HelloWorld           // the JVM runs the bytecode
```

Output:
```
Hello World
```

What happened:
1. `javac` (the Java compiler, part of the JDK) turned the `.java` source code into a `.class` file containing **bytecode**.
2. `java` started the **JVM**, which loaded `HelloWorld.class` and ran its `main` method.

> Add your screenshot of this run here: `![Hello World run](hello-world.png)`

## Running LearnTrack

See the "How to compile and run" section in the main `README.md`.
