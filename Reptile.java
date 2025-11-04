public abstract  class Reptile extends Animal{
    private double ptemp;
    private boolean venemous;
    private String habitat; 
    public Reptile(int Id, String name, String species, int age,double ptemp,boolean venemous,String habitat) {
        super(Id, name, species, age);
        this.ptemp=ptemp;
        this.venemous=venemous;
        this.habitat=habitat;
    }
    public double getPtemp() {
        return ptemp;
    }
    public void setPtemp(double ptemp) {
        this.ptemp = ptemp;
    }
    public boolean isVenemous() {
        return venemous;
    }
    public void setVenemous(boolean venemous) {
        this.venemous = venemous;
    }
    public String getHabitat() {
        return habitat;
    }
    public void setHabitat(String habitat) {
        this.habitat = habitat;
    }




    
} 