public class Penguin extends Bird{
    public Penguin(int Id,String name,String species,int age){
        super(Id, name, species, age,"black and white",false);
    }
    public String makesound(){
        return this.getName()+" is braying ";
    }
    public String eat(){
        return this.getName()+" eat fishes ";
    }
    public String sleep(){
        return this.getName()+" sleeps for 11 hours ";
    }
    @Override
      public  String toString(){
        return super.toString();
    }

}