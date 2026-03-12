package com.example.locks;

public class SecondWorker extends Worker {

    public SecondWorker(ResourceManager manager) {
        super(manager, 5_000, 2, 7);
    }
}