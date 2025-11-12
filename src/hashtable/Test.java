package src.hashtable;

import java.util.HashMap;
import java.util.Random;

public class Test {
    static final int NUMBER_OF_KEYS = 1000000;
    static final int MOD = 1000000;
    static int[] keys = new int[NUMBER_OF_KEYS];
    static int[] values = new int[NUMBER_OF_KEYS];
    public static void main(String[] args) {
        Random rand = new Random();
        for (int i = 0; i < keys.length; i++) {
            keys[i] = rand.nextInt() % MOD;
            values[i] = rand.nextInt() % MOD;
        }
        testSeparateChaining();
    }

    private static void testSeparateChaining() {
        HashTableADT<Integer, Integer> hashTable = new SeparateChainingHashTable<>(MOD);
        long start = System.nanoTime();
        for (int i = 0; i < NUMBER_OF_KEYS; i++) {
            hashTable.insert(keys[i], values[i]);
            int value =  hashTable.get(keys[i]);
            if (value != values[i]) {
                System.out.println(keys[i] + " " + values[i]);
            }
        }
            long end = System.nanoTime();
            System.out.println((end - start) / 1000000000.0 + " ms");
    }
}
