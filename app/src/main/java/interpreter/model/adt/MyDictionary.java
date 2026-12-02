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
    public boolean isDefined(K key) {
        return dictionary.containsKey(key);
    }

    @Override
    public void put(K key, V value) {
        dictionary.put(key, value);
    }

    @Override
    public V lookup(K key) throws ADTException {
        V value = dictionary.get(key);
        if (value == null) {
            throw new ADTException("Key " + key + " is not defined in the dictionary.");
        }
        return value;
    }

    @Override
    public void update(K key, V value) throws ADTException {
        if (!dictionary.containsKey(key)) {
            throw new ADTException("Key " + key + " is not defined, cannot update.");
        }
        dictionary.put(key, value);
    }

    @Override
    public void remove(K key) throws ADTException {
        if (!dictionary.containsKey(key)) {
            throw new ADTException("Key " + key + " does not exist.");
        }
        dictionary.remove(key);
    }

    @Override
    public Map<K, V> toMap() {
        return new HashMap<>(dictionary);
    }

    public IDictionary<K,V> copy() {
        return new MyDictionary<>(new HashMap<>(dictionary));
    }

    @Override
    public String toString() {
        return dictionary.toString();
    }
}