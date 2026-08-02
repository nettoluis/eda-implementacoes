public class NonOptimizedLFUCachePolicyAsserts {
    public static void main(String[] args) {
        NonOptimizedLFUCachePolicy cache = new NonOptimizedLFUCachePolicy(2);
        
        assert !cache.isFull(); //empty cache
        cache.put(1, "a");
        assert !cache.isFull(); //not full cache 
        cache.put(2, "b");
        assert cache.get(1).equals("a");
        assert cache.isFull();  //from this point, the cache will be always full           
        cache.put(3, "c");                       // remove key 2
        assert cache.get(2) == null;      // returns null (not found)
        assert cache.get(3).equals("c");
        cache.put(4, "d");                       // remove key 1
        assert cache.get(2) == null;      // returns null (not found)
        assert cache.get(3).equals("c");
        assert cache.get(4).equals("d");
    }
}
