public class Serpent extends Reptile{
    public Serpent(int Id, String name,String species,int age,double ptemp,boolean venemous,String  habitat){
        super( Id, name, species, age,ptemp, venemous, habitat);
    }

    @Override
    public String makesound() {
        return this.getName()+" hisses";
    }

    @Override
    public String eat() {
        return this.getName()+" eats rabitts and birds";
    }

    @Override
    public String sleep() {
        return this.getName()+" sleeps about 16 per day";
    }
    @Override
    public String toString(){
        return ("id: "+getAnimalID()+" Name: "+getName()+" species: "+getSpecies()+" age: "+getAge()+" prefer a body temprture of: "+getPtemp()+" venmous: "+isVenemous()+" habitat: "+getHabitat());
    }

}