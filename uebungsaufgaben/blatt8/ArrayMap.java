import java.util.HashSet;
import java.util.Set;

public final class ArrayMap<K, V> implements MyMap<K, V> {

    private Entry<K, V>[] entries; 

    public ArrayMap(Entry<K, V>[] entries) {
        this.entries = GenericArrayHelper.copyArray(entries);
    }
    public ArrayMap() {
        this.entries = GenericArrayHelper.newEntryArrayOfSize(10);
    }

    @Override
    public void put(K key, V value){
        for (Entry<K, V> entry : entries) {
            if(entry == null || java.util.Objects.equals(entry.getKey(), key)){
                entry = new Entry<>(key, value); 
                return;
            }
        }
        this.entries = GenericArrayHelper.copyArrayWithIncreasedSize(entries, entries.length * 2); 
        for(Entry<K, V> entry : entries){
            if(entry == null){
                entry = new Entry<>(key, value); 
                return; 
            }
        }
    }

    @Override
    public V getOrThrow(K key) throws UnknownKeyException{
        for(Entry<K, V> entry : entries){
            if (entry != null && java.util.Objects.equals(entry.getKey(), key)){
                return entry.getValue();
            }
        }
        throw new UnknownKeyException(); 
    }

    @Override
    public Set<K> keysAsSet(){
        Set<K> result = new HashSet<>(); 
        for(Entry<K, V> entry : entries){
            if(entry != null){
                result.add(entry.getKey());
            }
        }
        return result; 
    }
}