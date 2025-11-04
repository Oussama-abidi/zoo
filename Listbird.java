import java.util.ArrayList;
public class Listbird{
    private ArrayList<Object> birds;
    public Listbird(){
        birds = new ArrayList<>();
    }
    public void addbird(Object bird){
        if(bird instanceof Eagle || bird instanceof Penguin){
            birds.add(bird);
        }else{
            System.out.println("this is not a valid bird");
        }
    }
    public void displaybird(){
        System.out.println("the bird in the zoo");
        for(Object bird:birds){
            System.out.println(bird.toString());
        }
    }

    public ArrayList<Object> getbird() {
        return birds;
    }

    public void setbirds(ArrayList<Object> birds) {
        this.birds = birds;
    }
}