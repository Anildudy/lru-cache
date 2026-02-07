package com.example;

import java.util.Scanner;

/**
 * Hello world!
 *
 */
public class App {
  public static void main(String[] args) {
    System.out.println("LRU Cache!");

    LRUCache lruCache = new LRUCache(5);

    Scanner scanner = new Scanner(System.in);
    while (true) {
      System.out.print("Enter key: ");
      int key = scanner.nextInt();

      if (key == -1) {
        break;
      }
      System.out.print("Enter value: ");
      int value = scanner.nextInt();

      lruCache.put(key, value);

      System.out.println(lruCache.get(key));
    }

    scanner.close();
  }
}
