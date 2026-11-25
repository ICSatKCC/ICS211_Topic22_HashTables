package hashtables;
import linkedlists.*;
/** Implementation of a hash table using chaining for collision resolution.
 * @author Lisa Miller
 * @since 11/13/2025
 */
public class HashTableChaining<V> implements HashTable<V> {
    // Implementation details would go here
    SingleLinkedList<HashTableEntry<V>>[] table;
    int capacity;
    int size; 

    /**
     * Constructor to create a hash table with the specified capacity.
     * @param capacity the number of buckets in the hash table
     */
    @SuppressWarnings("unchecked")
    public HashTableChaining(int capacity) {
        this.capacity = capacity;
        this.size = 0;
        table = new SingleLinkedList[capacity];
        for (int i = 0; i < capacity; i++) {
            table[i] = new SingleLinkedList<HashTableEntry<V>>();
        }
    }

    @Override
    public V put(V value) {
        // Implementation of put method
        HashTableEntry<V> entry = new HashTableEntry<V>(value);
        int index = entry.getKey() % this.capacity;
        table[index].add(entry);
        size++;
        return value;
    }

    @Override
    public V get(V value) {
        HashTableEntry<V> entry = new HashTableEntry<V>(value);
        int index = entry.getKey() % this.capacity;
        if (table[index].contains(entry)) {
            return value;
        }
        return null;
    }

    @Override
    public V remove(V value) {
        HashTableEntry<V> entry = new HashTableEntry<V>(value);
        int index = entry.getKey() % this.capacity;
        if (table[index].contains(entry)) {
            table[index].remove(entry);
            size--;
            return value;
        }
        return null;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public void clear() {
        for (int i = 0; i < capacity; i++) {
            table[i] = new SingleLinkedList<HashTableEntry<V>>();
        }
        size = 0;
    }

    @Override
    public String toString() {
        String s = "";
       for (int i = 0; i < capacity; i++) {
            if (table[i].isEmpty()) {
                s += ("Bucket " + i + ": empty\n");
            } else {
                s += ("Bucket " + i + ": " + table[i] + "\n");
            }
        }
        return s;
    }


public static void main(String[] args) {
    HashTableChaining<String> hashTable = new HashTableChaining<>(10);  
    hashTable.put("Alice");
    hashTable.put("Bob");
    hashTable.put("Charlie");
    hashTable.put("David");
    hashTable.put("Eve");
    hashTable.put("Frank");
    hashTable.put("Grace");
    hashTable.put("Henry");
    hashTable.put("Isaac");
    hashTable.put("James");
    hashTable.put("Karen");
    System.out.println(hashTable);

    System.out.println("Value for Alice: " + hashTable.get("Alice"));
    System.out.println("Value for Bob: " + hashTable.get("Bob"));
    System.out.println("Value for Cathy: " + hashTable.get("Cathy"));

    hashTable.remove("David");
    System.out.println("After removing David:");    
    System.out.println(hashTable);

    hashTable.remove("Karen");
    System.out.println("After removing Karen:");
    System.out.println(hashTable);

    System.out.println("Size of hash table: " + hashTable.size());
    System.out.println("Is hash table empty? " + hashTable.isEmpty());
    System.out.println("Clearing hash table...");
    hashTable.clear();  
    System.out.println("After clearing:");
    System.out.println(hashTable);  
    System.out.println("Size of hash table: " + hashTable.size());
    System.out.println("Is hash table empty? " + hashTable.isEmpty());
}


}

