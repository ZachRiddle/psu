import java.util.ArrayList;

public class AluminiumBlock {
    //Problem Statement: Describe what we did in class

    ArrayList<AluminiumBlock> connections = new ArrayList<AluminiumBlock>();
    
    ArrayList<ArrayList<AluminiumBlock>> cube = new ArrayList<ArrayList<AluminiumBlock>>();
    public double temp; //this is a field
    public static double pricePerGram = 1.01;

    public void connect(AluminiumBlock a) {
        connections.add(a);
        //same as this.connections.add(a);
        //this connects to a
        a.connections.add(this);
        //a connects to this
    }

    public String toString() {
        return("temperature: " + temp);
    }
    //toString is an existing method.
    //so we are defining what toString prints out as the code in the toString.
    //sense printing an object prints it as a string through toString.
    public void printMe() {
        System.out.println("temperature: " + temp);
    }
    //the print me method prints the temperature
    //it does not change what b1 prints

    public static void sillyMethod(ArrayList<AluminiumBlock> blocks) {
        ArrayList<AluminiumBlock> buffer = new ArrayList<AluminiumBlock>();
        int pass = 0;
        int fail = 0;
        for(AluminiumBlock b:blocks) {
            AluminiumBlock c = new AluminiumBlock();
            c.temp = b.temp;
            buffer.add(c);
        }
        for(AluminiumBlock ab:buffer) {
            ab.temp = 0;
        }
        for(int x=0; x<buffer.size(); x++) {
            if(buffer.get(x).temp != blocks.get(x).temp) pass++;
            else fail++;
        }
        System.out.println("Pass: " + pass + " Fail: " + fail);
    }
    public static void exchangeHelper(AluminiumBlock a, AluminiumBlock b) {
        double average = (a.temp + b.temp) / 2.0;
        a.temp = average;
        b.temp = average;
    }
    public static void EHE(AluminiumBlock[] cc) {
        for(int i = 0; i<cc.length; i++) {
            if(i<cc.length-2) {
                if(cc[i].connections.contains(cc[i+1])) cc[i+1].connections.remove(cc[i]);
            }
            if(i>0){
                if(cc[i].connections.contains(cc[i-1])) cc[i-1].connections.remove(cc[i]);
            }
            for(int j=0; j<cc[i].connections.size()-1; j++) {
                AluminiumBlock a = cc[i];
                AluminiumBlock b = cc[i].connections.get(j);
                double fraction = (double)a.connections.size()+(double)b.connections.size();
                if(fraction <= 1) fraction = 2;
                double average = (a.temp + b.temp) / fraction;
                a.temp = average;
                b.temp = average;
            }
        }
    }

    public static void heatExchange(AluminiumBlock[] ccc) {
        for(int i = 0; i<ccc.length; i++) {
            for(int j=0; j<ccc[i].connections.size(); j++) {
                exchangeHelper(ccc[i], ccc[i].connections.get(j));
            }
        }
    }

    public static String heatTest(AluminiumBlock[] ccc) {
        String retval = "";
        int count = 0;
        for(AluminiumBlock i:ccc) {
            count++;
            retval = retval + "Block" + count + " " + i.toString() + "\n";
        }
        retval = retval.substring(0, retval.length()-1);
        return retval;
    }
}
