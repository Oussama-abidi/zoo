public abstract class Animal implements AnimalBehavior{
    private int animalID;
    private String name;
    private String species;
    private int age;
    public Animal(int Id,String name,String species,int age){
        animalID=Id;
        this.name=name;
        this.species=species;
        this.age=age;
    }

    public int getAnimalID() {
        return animalID;
    }
    public void setAnimalID(int animalID) {
        this.animalID = animalID;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getSpecies() {
        return species;
    }

    public void setSpecies(String species) {
        this.species = species;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    @Override
    public abstract String eat();
    @Override
    public abstract String sleep();
    @Override
    public abstract String makesound();
}