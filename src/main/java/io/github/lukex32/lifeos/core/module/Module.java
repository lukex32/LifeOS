package main.java.io.github.lukex32.lifeos.core.module;

public interface Module {

    String getId();

    String getName();

    void initialize();

    void shutdown();
}