import java.util.Map;
import java.util.TreeMap;

/**
 * HashMap
 */
public class TreeMapEx {

    public static void main(String[] args) {
        Map<Integer, String> map = new TreeMap<Integer, String>();
        map.put(1, "Earth");
        map.put(2, "Mars");
        map.put(3, "Jupiter");
        map.put(4, "Saturn");
        map.put(5, "Venus");
        System.out.println("Elements of Map: ");

        for (Map.Entry<Integer, String> m : map.entrySet()) {
            System.out.println("Key: " + m.getKey() + ", Value: " + m.getValue());
        }
    }
}