import java.util.ArrayList;
public class Listreptile{
    private ArrayList<Object> reptiles;
    public Listreptile(){
        reptiles = new ArrayList<>();
    }
    public void addretiles(Object reptile){
        if( reptile instanceof Serpent || reptile instanceof Turtule){
            reptiles.add(reptile);
        }else{
            System.out.println("this is not a valid reptile");
        }
    }
    public void displayreptiles(){
        System.out.println("the reptiles in the zoo");
        for(Object reptile:reptiles){
            System.out.println(reptiles.toString());
        }
    }

    public ArrayList<Object> getreptile() {
        return reptiles;
    }

    public void setMammals(ArrayList<Object> reptiles) {
        this.reptiles = reptiles;
    }
}