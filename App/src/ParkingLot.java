import java.util.*;

public class ParkingLot {

    class Spot{
        String plate;
        long entryTime;
    }

    Spot[] table=new Spot[500];

    int hash(String plate){
        return Math.abs(plate.hashCode())%table.length;
    }

    public void parkVehicle(String plate){

        int index=hash(plate);
        int probes=0;

        while(table[index]!=null){

            index=(index+1)%table.length;
            probes++;
        }

        table[index]=new Spot();
        table[index].plate=plate;
        table[index].entryTime=System.currentTimeMillis();

        System.out.println("Assigned spot "+index+
                " probes "+probes);
    }

    public void exitVehicle(String plate){

        for(int i=0;i<table.length;i++){

            if(table[i]!=null && table[i].plate.equals(plate)){

                long duration=(System.currentTimeMillis()
                        -table[i].entryTime)/60000;

                table[i]=null;

                System.out.println("Freed spot "+i+
                        " duration "+duration+" mins");

                return;
            }
        }
    }

    public static void main(String[] args){

        ParkingLot p=new ParkingLot();

        p.parkVehicle("ABC1234");
        p.parkVehicle("XYZ9999");

        p.exitVehicle("ABC1234");
    }
}
