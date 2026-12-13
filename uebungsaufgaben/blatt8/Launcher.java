import java.util.Set;

public class Launcher {

    public static void main(String[] args) {
        MyMap<String, Integer> map = new ArrayMap<>(); 
        putEntries(map); 
        printMap(map);

        Set<String> set = Set.of("unknown");
        try {
            map.getValuesAsSetOrThrow(set); 
        } catch (UnknownKeyException e) {
            IO.println("unknown key");
        }

    }

    public static void putEntries(MyMap<String, Integer> map){
        map.put("sizeInMB", 42);
        map.put("version", 4); 
        map.put("yearOfRelease", 2015);
    }

    public static <K, V> void printMap(MyMap<K, V> map){
        for(K key : map.keysAsSet()){
            try {
                IO.println(key.toString() + ": " + map.getOrThrow(key).toString());
            } 
            catch(UnknownKeyException e){
                IO.println("unknown key");
            }
        }
    }
}

