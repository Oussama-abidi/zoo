public class Test{
    public static void main(String[] args) {
        Lion lion1=new Lion(123,"simba","Mammals",5);
        Elephant elephant1=new Elephant(157,"babar","Mammal",8);
        Listmammals list=new Listmammals();
        list.addmammal(lion1);
        list.addmammal(elephant1);
        Serpent serpent1=new Serpent(789,"obama","reptiles",55,25.5,true,"trees");
        Turtule turtule1=new Turtule(258," aqua titan","reptiles",47,14.2,false,"lakes");
        Listreptile listr=new Listreptile();
        listr.addretiles(serpent1);
        listr.addretiles(turtule1);
        Listbird listb=new Listbird();
        Eagle egale =new Eagle(148, "sa9r", "birds", 1);
        listb.addbird(egale);
        new ZooGUI(list,listb,listr);
        new Personmamgment();


    }
} 