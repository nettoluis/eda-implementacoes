public class LFUCachePolicyAsserts {
    public static void main(String[] args) {
        LFUCachePolicy cache = new LFUCachePolicy(2);
        
        cache.put(1, "a");
        cache.put(2, "b");
        assert cache.get(1).equals("a");
        cache.put(3, "c");                       // remove key 2
        assert cache.get(2) == null;      // returns null (not found)
        assert cache.get(3).equals("c");
        cache.put(4, "d");                       // remove key 1
        assert cache.get(2) == null;      // returns null (not found)
        assert cache.get(3).equals("c");
        assert cache.get(4).equals("d");
    }
}
