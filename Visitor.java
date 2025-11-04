public class Visitor extends Person{
    private String ticketnumber;
    private double duration;
    public Visitor(String name,int age, String gender,String ticketnumber,double duration){
        super(name,age,gender);
        this.ticketnumber=ticketnumber;
        this.duration=duration;
    }

    public String getTicketnumber() {
        return ticketnumber;
    }

    public void setTicketnumber(String ticketnumber) {
        this.ticketnumber = ticketnumber;
    }

    public double getDuration() {
        return duration;
    }

    public void setDuration(double duration) {
        this.duration = duration;
    }
    public void extandvisit(double extrah){
        this.duration+=extrah;
        System.err.println(getName()+" has extanded thier visit by "+extrah);
    }
    @Override
    public String toString(){
        return super.toString()+", ticket number: "+ticketnumber+",Duration"+duration+" hours ";
    }


}