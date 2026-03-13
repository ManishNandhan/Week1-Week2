import java.util.*;

public class MultiLevelCache {

    int L1_CAP=3;
    int L2_CAP=5;

    LinkedHashMap<String,String> L1=
            new LinkedHashMap<>(16,0.75f,true);

    LinkedHashMap<String,String> L2=
            new LinkedHashMap<>(16,0.75f,true);

    Map<String,String> DB=new HashMap<>();

    public MultiLevelCache(){

        DB.put("video1","data1");
        DB.put("video2","data2");
        DB.put("video3","data3");
    }

    public String getVideo(String id){

        if(L1.containsKey(id)){

            System.out.println("L1 HIT");
            return L1.get(id);
        }

        if(L2.containsKey(id)){

            System.out.println("L2 HIT");

            promoteToL1(id,L2.get(id));

            return L2.get(id);
        }

        System.out.println("DB HIT");

        String data=DB.get(id);

        addToL2(id,data);

        return data;
    }

    void promoteToL1(String id,String data){

        if(L1.size()>=L1_CAP)
            L1.remove(L1.keySet().iterator().next());

        L1.put(id,data);
    }

    void addToL2(String id,String data){

        if(L2.size()>=L2_CAP)
            L2.remove(L2.keySet().iterator().next());

        L2.put(id,data);
    }

    public static void main(String[] args){

        MultiLevelCache c=new MultiLevelCache();

        c.getVideo("video1");
        c.getVideo("video1");
        c.getVideo("video2");
    }
}
