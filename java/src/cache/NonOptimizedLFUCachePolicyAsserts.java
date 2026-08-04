public class NonOptimizedLFUCachePolicyAsserts {
    public static void main(String[] args) {
        NonOptimizedLFUCachePolicy cache = new NonOptimizedLFUCachePolicy(3);
        
        assert !cache.isFull(); //empty cache
        cache.get("a");
        assert !cache.isFull(); //not full cache 
        cache.get("b");
        assert cache.get("a").equals("a");
        assert !cache.isFull();  //from this point, the cache will be always full           
        assert cache.get("c") == null;                       // remove "b"
        assert cache.get("c").equals("c");
        assert cache.get("d") == null;                       // remove "a"
        assert cache.get("c").equals("c");
        assert cache.get("d").equals("d");
        assert cache.getLFU().equals("a");
    }
}
