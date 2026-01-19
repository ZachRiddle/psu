public class Main {

    public static void main(String[] args) {
        AluminiumBlock b1 = new AluminiumBlock();
        AluminiumBlock b2 = new AluminiumBlock();
        AluminiumBlock b3 = new AluminiumBlock();
        b1.connect(b2);
        b1.connect(b3);
        b1.temp = 2.0;
        b2.temp = 4.0;
        b3.temp = 6.0;
        AluminiumBlock[] Pile = {b1, b2, b3};
        AluminiumBlock.sillyMethod(b1.connections);
        //AluminiumBlock.heatExchange(Pile);
        AluminiumBlock.EHE(Pile);
        System.out.println(AluminiumBlock.heatTest(Pile));
    }
}
