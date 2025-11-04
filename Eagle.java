public class Eagle extends Bird{
    public Eagle(int Id,String name,String species,int age){
        super(Id, name, species, age,"brown",true);
}

    @Override
    public String makesound() {
        return this.getName()+" is peal call ";
    }

    @Override
    public String eat() {
        return this.getName()+" eats from 250-550 graams per day ";
    }

    @Override
    public String sleep() {
        return this.getName()+" sleeps around 9 hours a day";
    }
    @Override
    public  String toString(){
        return super.toString();
    }
}