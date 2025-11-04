public class Lion extends Mammals{
    public Lion(int Id,String name,String species,int age){
        super(Id, name, species, age,true,"fur");
    }
    @Override
    public String makesound(){
        return this.getName()+" is Roaring";
    }
    @Override
    public String eat(){
        return  this.getName()+" eats between 5kg and 7kg of meat a day";
    }
    @Override
    public String sleep(){
         return  this.getName()+" sleeps about 21 hours a day";
    }
    @Override
    public String toString(){
        return ("id: "+getAnimalID()+" Name: "+getName()+" species: "+getSpecies()+" age: "+getAge()+" he have a "+getHave()+" warmblood: "+isIswarmblood());
    }

}