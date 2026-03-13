import java.util.*;

public class RateLimiter {

    class TokenBucket {

        int tokens;
        int maxTokens;
        long lastRefill;

        TokenBucket(int max){

            this.tokens=max;
            this.maxTokens=max;
            this.lastRefill=System.currentTimeMillis();
        }
    }

    Map<String,TokenBucket> clients = new HashMap<>();

    int limit=1000;

    public synchronized boolean checkRateLimit(String id){

        clients.putIfAbsent(id,new TokenBucket(limit));

        TokenBucket bucket=clients.get(id);

        long now=System.currentTimeMillis();

        if(now-bucket.lastRefill>3600000){

            bucket.tokens=limit;
            bucket.lastRefill=now;
        }

        if(bucket.tokens>0){

            bucket.tokens--;
            System.out.println("Allowed "+bucket.tokens+" remaining");
            return true;
        }

        System.out.println("Denied request");
        return false;
    }

    public static void main(String[] args){

        RateLimiter r=new RateLimiter();

        r.checkRateLimit("abc123");
        r.checkRateLimit("abc123");
    }
}
