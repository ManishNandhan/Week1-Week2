import java.util.*;

class Transaction{

    int id;
    int amount;

    Transaction(int id,int amount){

        this.id=id;
        this.amount=amount;
    }
}

public class FraudDetection {

    public static List<int[]> twoSum(List<Transaction> tx,int target){

        Map<Integer,Transaction> map=new HashMap<>();

        List<int[]> result=new ArrayList<>();

        for(Transaction t:tx){

            int complement=target-t.amount;

            if(map.containsKey(complement)){

                result.add(new int[]{
                        map.get(complement).id,t.id});
            }

            map.put(t.amount,t);
        }

        return result;
    }

    public static void main(String[] args){

        List<Transaction> tx=List.of(
                new Transaction(1,500),
                new Transaction(2,300),
                new Transaction(3,200));

        var res=twoSum(tx,500);

        for(var r:res)
            System.out.println(r[0]+" "+r[1]);
    }
}
