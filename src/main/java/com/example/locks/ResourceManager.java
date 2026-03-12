package com.example.locks;

import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ResourceManager {

    private final List<ReentrantLock> locks;

    public ResourceManager(int count) {
        this.locks = IntStream.range(0, count)
            .mapToObj(i -> new ReentrantLock(true))
            .collect(Collectors.toList());
    }

    public List<ReentrantLock> getLocks() {
        return locks;
    }
}
