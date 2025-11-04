public abstract  class Bird extends Animal{
    private String color;
    private boolean canfly;
    public Bird(int Id,String name,String species,int age,String color,boolean canfly){
        super(Id, name, species, age);
        this.color=color;
        this.canfly=canfly;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public boolean isCanfly() {
        return canfly;
    }

    public void setCanfly(boolean canfly) {
        this.canfly = canfly;
    }
    @Override
    public String toString(){
        return" Id: "+this.getAge()+" name: "+this.getName()+" species "+this.getSpecies()+" age: "+this.getAge()+" color: "+this.getColor()+" can he fly: "+ this.isCanfly();
    }

}