package com.example.cache.service;

import com.example.cache.core.LRUCache;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class CacheService {

    @Value("${cache.capacity}")
    private int capacity;

    private LRUCache<String, String> cache;

    @PostConstruct
    public void init(){
        System.out.println("Cache Capacity : " + capacity);
        this.cache = new LRUCache<>(capacity);
    }

    public void put(String key, String value){
        cache.put(key, value);
    }
    public String get(String key){
        return cache.get(key);
    }

    public boolean delete(String key){
        return cache.manualDeletion(key);
    }
}
