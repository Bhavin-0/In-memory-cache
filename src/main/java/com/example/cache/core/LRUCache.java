package com.example.cache.core;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;

public class LRUCache<K, V>{
    private int capacity;
    private Map<K, Node<K, V>> cache;
    private Node<K, V> head;    //Most Recently Used
    private Node<K, V> tail;    //Least Recently Used
    private final ReentrantLock lock = new ReentrantLock();

    public LRUCache(int capacity){
        this.capacity = capacity;
        this.cache = new HashMap<>();
    }

    public V get(K key){
        lock.lock();
        try{
            if(!cache.containsKey(key))     return null;

            Node<K, V> node = cache.get(key);
            moveToHead(node);        //Declare most recently used
            return node.value;
        }finally {
            lock.unlock();
        }
    }
    public void put(K key, V value){
        lock.lock();
        try{
            // Case 1: Key already exists
            // → Update value and move node to head (most recently used)
            if(cache.containsKey(key)){
                Node<K, V> node = cache.get(key);
                node.value = value;
                moveToHead(node);
                return;
            }else{
                //case 2: key is new & cache has space
                Node<K , V> node = new Node<>(key, value);
                if(cache.size() < capacity){
                    addToHead(node);
                    cache.put(key, node);       //update in hashmap
                }else{
                    //case 3: Key is new and cache is full
                    //-> rm tail node and its key form map
                    //-> create new node put it in map & add to head
                    cache.remove(tail.key);
                    removeNode(tail);
                    addToHead(node);
                    cache.put(key, node);
                }
            }

        }finally {
            lock.unlock();
        }
    }

    private void addToHead(Node<K, V> node){
        //approach
        //1. add the node.next  -> head
        //2. node.prev -> null
        //3. head != null then head.prev = node
        //4. assign new head
        //5. if tail is null then assign it to node
        node.next = head;
        node.prev = null;

        if(head != null)    head.prev = node;
        head = node;

        //tail = head means (1 node)
        if(tail == null)    tail = node;
    }

    private void removeNode(Node<K, V> node){
        //To rm prev node
        if(node.prev != null){
            node.prev.next = node.next;
        }else{
            head = node.next;
        }
        //To rm next node
        if(node.next != null){
            node.next.prev = node.prev;
        }else{
            tail = node.prev;
        }
    }

    private void moveToHead(Node<K, V> node){
        removeNode(node);
        addToHead(node);
    }

    public boolean manualDeletion(K key){
        //remove node & update map and shrink size
        Node<K ,V> node = cache.get(key);
        if(node == null)    return false;

        removeNode(node);
        cache.remove(key);
        return true;
    }
}
