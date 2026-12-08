package collections;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

/** HashMap, LinkedHashMap, TreeMap and Java 8 map methods. */
public class MapExamples {
    public static void main(String[] args) {
        Map<String, Integer> stock = new HashMap<>();
        stock.put("Apple", 50);
        stock.put("Banana", 20);
        stock.put("Cherry", 75);
        stock.putIfAbsent("Apple", 999);        // ignored, key exists
        System.out.println("HashMap        : " + stock);
        System.out.println("get(Banana)    : " + stock.get("Banana"));
        System.out.println("getOrDefault   : " + stock.getOrDefault("Kiwi", 0));

        stock.merge("Banana", 5, Integer::sum); // 20 + 5
        stock.computeIfAbsent("Kiwi", k -> 10);
        stock.computeIfPresent("Cherry", (k, v) -> v - 25);
        System.out.println("After updates  : " + stock);

        System.out.println("Iterate entries:");
        for (Map.Entry<String, Integer> e : stock.entrySet()) {
            System.out.println("  " + e.getKey() + " -> " + e.getValue());
        }

        // Word frequency count
        String text = "the quick brown fox jumps over the lazy dog the end";
        Map<String, Integer> freq = new LinkedHashMap<>();
        for (String w : text.split(" ")) {
            freq.merge(w, 1, Integer::sum);
        }
        System.out.println("Word freq (LinkedHashMap): " + freq);

        TreeMap<String, Integer> sorted = new TreeMap<>(freq);
        System.out.println("Sorted (TreeMap)         : " + sorted);
        System.out.println("firstKey / lastKey       : " + sorted.firstKey() + " / " + sorted.lastKey());
        System.out.println("ceilingKey(m)            : " + sorted.ceilingKey("m"));
    }
}
