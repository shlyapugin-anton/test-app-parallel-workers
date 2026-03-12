package com.example.locks;

public class FirstWorker extends Worker {

    public FirstWorker(ResourceManager manager) {
        super(manager, 10_000, 3, 12);
    }
}