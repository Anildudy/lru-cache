package com.example;

import java.util.HashMap;
import java.util.Map;

public class LRUCache {

  class Node {
    int key;
    int value;
    Node prev;
    Node next;

    Node(int key, int value) {
      this.key = key;
      this.value = value;
    }
  }

  private int capacity;
  private Map<Integer, Node> cacheMap;
  private Node head;
  private Node tail;

  public LRUCache(int capacity) {
    this.capacity = capacity;

    cacheMap = new HashMap<>();
    head = new Node(0, 0);
    tail = new Node(0, 0);
    head.next = tail;
    tail.prev = head;
  }

  private void addToHead(Node node) {
    node.prev = head;
    node.next = head.next;

    head.next.prev = node;
    head.next = node;
  }

  private void removeNode(Node node) {
    node.prev.next = node.next;
    node.next.prev = node.prev;
  }

  private void moveToHead(Node node) {
    removeNode(node);
    addToHead(node);
  }

  private Node removeTail() {
    Node lru = tail.prev;
    removeNode(lru);
    return lru;
  }

  public int get(int key) {
    Node node = cacheMap.get(key);

    if (node == null) {
      return -1;
    }

    moveToHead(node);
    return node.value;
  }

  public void put(int key, int value) {
    Node node = cacheMap.get(key);

    if (node != null) {
      node.value = value;
      moveToHead(node);
    } else {

      if (cacheMap.size() == capacity) {
        System.out.println("Capacity reached, removed the least used element!");
        Node lru = removeTail();
        cacheMap.remove(lru.key);
      }
      node = new Node(key, value);
      addToHead(node);
      cacheMap.put(key, node);
    }

  }
}
