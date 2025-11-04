import java.util.ArrayList;
public class Listmammals{
    private ArrayList<Object> mammals;
    public Listmammals(){
        mammals = new ArrayList<>();
    }
    public void addmammal(Object mammal){
        if(mammal instanceof Lion || mammal instanceof Elephant){
            mammals.add(mammal);
        }else{
            System.out.println("this is not a valid mammal");
        }
    }
    public void displaymammal(){
        System.out.println("the Mammls in the zoo");
        for(Object mammal:mammals){
            System.out.println(mammal.toString());
        }
    }

    public ArrayList<Object> getMammals() {
        return mammals;
    }

    public void setMammals(ArrayList<Object> mammals) {
        this.mammals = mammals;
    }
}