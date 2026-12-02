package interpreter.model.adt;

import interpreter.exceptions.ADTException;
import interpreter.exceptions.MyException;
import interpreter.exceptions.MyException;

import java.util.Dictionary;
import java.util.HashMap;
import java.util.Map;

public class MyDictionary<K, V> implements IDictionary<K, V> {
    private final Map<K, V> dictionary;

    public MyDictionary(){
        this.dictionary = new HashMap<>();
    }

    public MyDictionary(Map<K,V> dictionary){
        this.dictionary = dictionary;
    }

    @Override
    public synchronized boolean isDefined(K key) {
        return dictionary.containsKey(key);
    }

    @Override
    public synchronized void put(K key, V value) {
        dictionary.put(key, value);
    }

    @Override
    public synchronized V lookup(K key) throws ADTException {
        V value = dictionary.get(key);
        if (value == null) {
            throw new ADTException("Key " + key + " is not defined in the dictionary.");
        }
        return value;
    }

    @Override
    public synchronized void update(K key, V value) throws ADTException {
        if (!dictionary.containsKey(key)) {
            throw new ADTException("Key " + key + " is not defined, cannot update.");
        }
        dictionary.put(key, value);
    }

    @Override
    public synchronized void remove(K key) throws ADTException {
        if (!dictionary.containsKey(key)) {
            throw new ADTException("Key " + key + " does not exist.");
        }
        dictionary.remove(key);
    }

    @Override
    public synchronized Map<K, V> toMap() {
        return new HashMap<>(dictionary);
    }

    public synchronized IDictionary<K,V> copy() {
        return new MyDictionary<>(new HashMap<>(dictionary));
    }

    @Override
    public synchronized String toString() {
        return dictionary.toString();
    }
}