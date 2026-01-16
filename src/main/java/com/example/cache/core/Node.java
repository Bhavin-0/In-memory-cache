package com.example.cache.core;

//Doubly Linked List
//Generic Class - followed java collection design principles
public class Node<K, V> {
    K key;
    V value;
    Node<K, V> prev;
    Node<K, V> next;

    Node(K key, V value){
        this.key = key;
        this.value = value;
    }
}

//Why doubly linked list for in-memory-cache?
// -> O(1) - remove & O(1) - move