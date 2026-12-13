import java.util.HashSet;
import java.util.Set; 

public sealed interface MyMap<K, V> permits ArrayMap{
    V getOrThrow(K key) throws UnknownKeyException; 
    void put(K key, V value);
    Set<K> keysAsSet(); 
    
    default Set<V> getValuesAsSetOrThrow(Set<K> keys) throws UnknownKeyException {
        Set<V> result = new HashSet<>(); 
        for(K key : keys){
            result.add(getOrThrow(key)); 
        }
        return result;
    }
}
