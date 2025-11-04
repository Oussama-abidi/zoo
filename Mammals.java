abstract class Mammals extends Animal{
    private boolean iswarmblood;
    private String have;
    public Mammals(int Id, String name, String species, int age,boolean iswarmblood,String have) {
        super(Id, name, species, age);
        this.iswarmblood=iswarmblood;
        this.have=have;
    }

    public boolean isIswarmblood() {
        return iswarmblood;
    }
    public String getHave() {
        return have;
    }

}