
package com.aniket.try_with_resources;

import java.io.Closeable;
import java.io.IOException;

class DatabaseResource implements AutoCloseable {

    @Override
    public void close() {
        IO.println("Database resource closed");
    }
}

class FileResource implements Closeable {

    @Override
    public void close() throws IOException {
        IO.println("File resource closed");
    }
}

public class Demo1 {

    public static void main(String[] args) throws Exception {

        DatabaseResource dr = new DatabaseResource();
        FileResource fr = new FileResource();

        try (dr; fr) {
            IO.println(10 / 0);
        }
        catch (ArithmeticException e) {
            System.err.println("Divide by zero problem");
        }
    }
}
