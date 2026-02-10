# Setup Instructions

## My Java Environment

**JDK Version:** OpenJDK 25 (Temurin-25+36 LTS)
**Operating System:** Windows 11
**IDE Used:** IntelliJ IDEA

---

## How I Set Up Java

I downloaded the JDK from Adoptium (https://adoptium.net) which provides OpenJDK builds.
I chose the LTS version because it is stable and gets long term support updates.

After downloading I ran the installer and it automatically set up the PATH variable on Windows
so I could use `java` and `javac` from the command line without doing anything extra.

To confirm everything was working I opened PowerShell and ran:

```
java -version
```

Output I got:
```
openjdk version "25" 2025-09-16 LTS
OpenJDK Runtime Environment Temurin-25+36 (build 25+36-LTS)
OpenJDK 64-Bit Server VM Temurin-25+36 (build 25+36-LTS, mixed mode, sharing)
```

Then I checked the compiler:
```
javac -version
```

Output:
```
javac 25
```

Both were working so I knew Java was properly installed.

---

## Hello World Program

The first program I wrote was the classic Hello World. I created a file called `HelloWorld.java`:

```java
public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
    }
}
```

### How I Compiled It

I opened the terminal, navigated to the folder where the file was saved and ran:

```
javac HelloWorld.java
```

This created a new file called `HelloWorld.class` in the same folder.
That `.class` file is the bytecode - the compiled version of my code.

### How I Ran It

After compiling, I ran:

```
java HelloWorld
```

Output:
```
Hello, World!
```

It worked on the first try which was a good feeling honestly.

### Running in IntelliJ IDEA

In IntelliJ it is even simpler. I just right clicked the file and clicked
"Run HelloWorld.main()" and the output appeared in the console at the bottom
of the screen. No need to type any commands manually.

---

## Project Compilation

For the LearnTrack project, since there are many files inside packages, I compile
everything from the `src` folder using:

```
javac com/airtribe/learntrack/enums/*.java ^
      com/airtribe/learntrack/exception/*.java ^
      com/airtribe/learntrack/util/*.java ^
      com/airtribe/learntrack/entity/*.java ^
      com/airtribe/learntrack/repository/*.java ^
      com/airtribe/learntrack/service/*.java ^
      com/airtribe/learntrack/constants/*.java ^
      com/airtribe/learntrack/Main.java
```

And to run the application:

```
java com.airtribe.learntrack.Main
```

The `com.airtribe.learntrack.Main` is the full class name including the package path.
If you just type `java Main` it will not find the class because Java needs the full name.

---

## Folder Structure of My Project

```
LearnTrack/
└── src/
    └── com/
        └── airtribe/
            └── learntrack/
                ├── Main.java
                ├── entity/
                ├── repository/
                ├── service/
                ├── exception/
                ├── util/
                ├── constants/
                └── enums/
```

Each subfolder is a package. The package name matches the folder path which is
how Java knows where to find classes.
