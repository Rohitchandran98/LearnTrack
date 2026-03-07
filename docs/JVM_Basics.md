# JVM Basics

## JDK, JRE and JVM - What Are These?

When I first started with Java I kept seeing these three terms and honestly got confused
between them. After spending some time reading and experimenting I finally understood how
they relate to each other.

Think of it like layers inside each other. JVM is the innermost layer, JRE wraps around it,
and JDK is the outermost layer that contains everything.

---

### JVM – Java Virtual Machine

JVM is the engine that actually runs Java programs. When I type `java HelloWorld` in the
terminal, the JVM is what reads the compiled file and executes it.

The important thing to understand is that JVM is not real hardware. It is a software program
that pretends to be a computer. My Java code does not run on Windows directly, it runs on
the JVM, and the JVM handles talking to Windows underneath.

Every operating system (Windows, Mac, Linux) has its own version of JVM but they all
understand the same Java bytecode. That is the whole point.

---

### JRE – Java Runtime Environment

JRE is the package you need if you just want to **run** Java programs. It contains:
- The JVM
- Standard Java libraries (things like ArrayList, System.out.println etc.)
- Other files needed to run Java applications

If someone just wants to use my LearnTrack application without writing any Java code
themselves, they only need the JRE installed on their machine.

---

### JDK – Java Development Kit

JDK is what I installed when I wanted to **write and compile** Java programs. It contains:
- Everything in the JRE
- The Java compiler (`javac`) - this converts my `.java` files into `.class` files
- Debugging tools
- Other developer tools

As a developer I always need the JDK. If I only had the JRE I could run Java programs
but I would not be able to compile my own code.

**Simple way to remember it:**
- JVM → runs bytecode
- JRE → JVM + libraries (to run Java apps)
- JDK → JRE + compiler + tools (to build Java apps)

---

## What is Bytecode?

When I write Java code in a `.java` file, it is written in a way humans can read.
But computers do not directly understand that. So I need to convert it.

When I run `javac HelloWorld.java`, the Java compiler converts my code into **bytecode**
and saves it as `HelloWorld.class`. Bytecode is a set of instructions that is not tied
to any specific operating system or processor. It is kind of in the middle - not human
readable but also not specific to any machine.

When I then run `java HelloWorld`, the JVM reads the bytecode from the `.class` file
and converts it into instructions that my specific computer understands and executes.

A simple way I think about it:

```
My Code (.java)  →  javac compiler  →  Bytecode (.class)  →  JVM  →  Program runs
```

The bytecode step is what makes Java work the same on different platforms.

---

## Write Once, Run Anywhere

This is one of the most important ideas behind Java and once I understood bytecode
it made complete sense.

In older languages like C, when you write a program and compile it on Windows, it creates
an executable file that only works on Windows. If you want to run it on a Mac you would
have to rewrite or recompile it specifically for Mac. This is a lot of extra work and
sometimes the code itself needs changes too because different operating systems work
differently.

Java solves this in a clever way. When I compile my Java code it does not compile it
into Windows instructions or Mac instructions. It compiles into bytecode which is
platform independent. This bytecode can run on any machine that has a JVM installed.
Windows has a JVM, Mac has a JVM, Linux has a JVM. They are all different programs
but they all understand the same bytecode. So I write my Java code once, compile it once,
and the `.class` file runs everywhere without any changes.

That is what "Write Once, Run Anywhere" means. I wrote the LearnTrack application on
my Windows machine and the same compiled `.class` files would run on any other operating
system as long as Java is installed there. I do not need to touch the code or recompile
anything.
