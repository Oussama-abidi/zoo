public class Elephant extends Mammals{

    public Elephant(int Id,String name,String species,int age) {
        super(Id,name,species, age, true,"fur");
    }

    @Override
    public String makesound() {
        return  this.getName()+" make trumpet";
    }

    @Override
    public String eat() {
        return this.getName()+" eats grasses and fruit";
    }

    @Override
    public String sleep() {
        return this.getName()+" sleeps around 4 to 6 hours ";
    }
    @Override
    public String toString(){
        return ("id: "+getAnimalID()+" Name: "+getName()+" species: "+getSpecies()+" age: "+getAge()+" he have a "+getHave()+" warmblood: "+isIswarmblood());
    }
    
}