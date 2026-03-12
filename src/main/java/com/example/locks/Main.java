package com.example.locks;

public class Main {

    public static void main(String[] args) {

        ResourceManager manager = new ResourceManager(5);

        Thread t1 = new Thread(new FirstWorker(manager), "FirstWorker");
        Thread t2 = new Thread(new SecondWorker(manager), "SecondWorker");

        t1.start();
        t2.start();
    }
}
