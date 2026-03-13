import java.util.*;

class DNSCache {

    class DNSEntry {
        String domain;
        String ip;
        long expiryTime;

        DNSEntry(String domain, String ip, long ttlSeconds) {
            this.domain = domain;
            this.ip = ip;
            this.expiryTime = System.currentTimeMillis() + ttlSeconds * 1000;
        }

        boolean isExpired() {
            return System.currentTimeMillis() > expiryTime;
        }
    }

    private final int capacity = 5;

    private LinkedHashMap<String, DNSEntry> cache =
            new LinkedHashMap<>(16,0.75f,true);

    private int hits = 0;
    private int misses = 0;

    public String resolve(String domain) {

        DNSEntry entry = cache.get(domain);

        if(entry != null && !entry.isExpired()) {
            hits++;
            return "Cache HIT → " + entry.ip;
        }

        misses++;

        String ip = queryUpstreamDNS(domain);

        if(cache.size() >= capacity) {
            String oldest = cache.keySet().iterator().next();
            cache.remove(oldest);
        }

        cache.put(domain,new DNSEntry(domain,ip,5));

        return "Cache MISS → " + ip;
    }

    private String queryUpstreamDNS(String domain) {
        return "172.217." + new Random().nextInt(255) + "." + new Random().nextInt(255);
    }

    public void getStats() {
        int total = hits + misses;
        double hitRate = (total==0)?0:(hits*100.0/total);
        System.out.println("Hit Rate: "+hitRate+"%");
    }

    public static void main(String[] args) {

        DNSCache dns = new DNSCache();

        System.out.println(dns.resolve("google.com"));
        System.out.println(dns.resolve("google.com"));
        System.out.println(dns.resolve("facebook.com"));

        dns.getStats();
    }
}