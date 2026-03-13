import java.util.*;

public class AnalyticsDashboard {

    private Map<String,Integer> pageViews = new HashMap<>();
    private Map<String,Set<String>> uniqueVisitors = new HashMap<>();
    private Map<String,Integer> trafficSources = new HashMap<>();

    public void processEvent(String url,String userId,String source){

        pageViews.put(url,pageViews.getOrDefault(url,0)+1);

        uniqueVisitors.putIfAbsent(url,new HashSet<>());
        uniqueVisitors.get(url).add(userId);

        trafficSources.put(source,
                trafficSources.getOrDefault(source,0)+1);
    }

    public void getDashboard(){

        PriorityQueue<Map.Entry<String,Integer>> pq =
                new PriorityQueue<>((a,b)->b.getValue()-a.getValue());

        pq.addAll(pageViews.entrySet());

        System.out.println("Top Pages:");

        for(int i=0;i<10 && !pq.isEmpty();i++){

            var e=pq.poll();

            System.out.println(e.getKey()+" → "+
                    e.getValue()+" views ("+
                    uniqueVisitors.get(e.getKey()).size()+" unique)");
        }

        System.out.println("\nTraffic Sources:");

        for(var s:trafficSources.entrySet())
            System.out.println(s.getKey()+" → "+s.getValue());
    }

    public static void main(String[] args){

        AnalyticsDashboard a = new AnalyticsDashboard();

        a.processEvent("/news","user1","google");
        a.processEvent("/news","user2","facebook");
        a.processEvent("/sports","user3","google");

        a.getDashboard();
    }
}
