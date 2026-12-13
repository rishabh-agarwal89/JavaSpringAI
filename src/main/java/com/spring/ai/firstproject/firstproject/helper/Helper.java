package com.spring.ai.firstproject.firstproject.helper;

import java.util.List;

public class Helper {

    public static List<String> getData(){
        return List.of(
                "Java is a high-level programming language.",
                "Java is an object-oriented programming language.",
                "Java was originally developed by James Gosling at Sun Microsystems.",
                "Java was released in 1995.",
                "Java follows the principle of write once, run anywhere.",
                "Java source code is compiled into bytecode.",
                "The Java Virtual Machine executes Java bytecode.",
                "The JVM converts bytecode into machine instructions at runtime using interpretation and JIT compilation.",
                "Java is a platform-independent programming language.",
                "Java supports inheritance, encapsulation, polymorphism, and abstraction.",
                "Java uses classes and objects to organize code.",
                "An object is an instance of a class in Java.",
                "A class is a blueprint for creating objects.",
                "Java supports single inheritance through classes.",
                "Java supports multiple inheritance through interfaces.",
                "Java interfaces define contracts that implementing classes must follow.",
                "Java provides automatic memory management through garbage collection.",
                "The garbage collector removes objects that are no longer reachable.",
                "Java uses stack memory for method calls and local variables.",
                "Java uses heap memory to store objects and arrays.",
                "Java supports multithreading and concurrent programming.",
                "A thread is a lightweight unit of execution.",
                "Java provides the ExecutorService framework for managing thread execution.",
                "The synchronized keyword helps control access to shared resources.",
                "Java provides the Collections Framework for storing and manipulating data.",
                "ArrayList is a resizable array implementation in Java.",
                "LinkedList implements both the List and Deque interfaces.",
                "HashMap stores data in key-value pairs.",
                "HashSet stores unique elements without guaranteeing insertion order.",
                "TreeMap stores key-value pairs in sorted key order.",
                "Java supports generic programming through generics.",
                "Generics provide compile-time type safety.",
                "Java supports lambda expressions for concise functional programming.",
                "The Stream API helps process collections of data declaratively.",
                "Optional helps represent values that may be absent.",
                "Java provides exception handling using try, catch, and finally blocks.",
                "Checked exceptions must be handled or declared in Java.",
                "Unchecked exceptions occur at runtime and extend RuntimeException.",
                "The final keyword can prevent variable reassignment, method overriding, and class inheritance.",
                "The static keyword associates members with a class rather than individual objects.",
                "Java supports method overloading and method overriding.",
                "The super keyword refers to members of a parent class.",
                "The this keyword refers to the current object.",
                "Java provides access modifiers such as public, private, protected, and default.",
                "String objects in Java are immutable.",
                "StringBuilder provides a mutable sequence of characters.",
                "Java supports file handling through the java.io and java.nio packages.",
                "JDBC allows Java applications to communicate with relational databases.",
                "Maven and Gradle are popular build automation tools for Java projects.",
                "Spring Boot simplifies the development of Java-based enterprise applications.",
                "JUnit is a popular framework for testing Java applications."
        );
    }
}
