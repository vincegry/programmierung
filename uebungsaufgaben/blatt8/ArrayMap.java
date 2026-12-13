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
        for (int i = 0; i<entries.length; i++) {
            if(entries[i] == null || java.util.Objects.equals(entries[i].getKey(), key)){
                entries[i] = new Entry<>(key, value); 
                return;
            }
        }
        this.entries = GenericArrayHelper.copyArrayWithIncreasedSize(entries, entries.length * 2); 
        for(int x = 0; x<entries.length; x++){
            if(entries[x] == null){
                entries[x] = new Entry<>(key, value); 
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