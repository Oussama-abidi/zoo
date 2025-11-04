public class Turtule extends Reptile{

    public Turtule(int Id, String name, String species, int age, double ptemp, boolean venemous, String habitat) {
        super(Id, name, species, age, ptemp, venemous, habitat);
    }

    @Override
    public String makesound() {
        return this.getName()+" burp ";
    }

    @Override
    public String eat() {
        return this.getName()+" love frech fruits and vegtebals :) ";
    }

    @Override
    public String sleep() {
        return this.getName()+" sleep 8 to 10 houres per night ";
    }
    @Override
    public String toString(){
        return ("id: "+getAnimalID()+" Name: "+getName()+" species: "+getSpecies()+" age: "+getAge()+" prefer a body temprture of: "+getPtemp()+" venmous: "+isVenemous()+" habitat: "+getHabitat());
    }

}