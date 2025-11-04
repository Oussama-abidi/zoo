import java.util.ArrayList;

public class Listvisitor {
    private ArrayList<Visitor> visitors;
    public Listvisitor() {
        this.visitors = new ArrayList<>();
    }
    public void addVisitor(Visitor visitor) {
        visitors.add(visitor);
        System.out.println(visitor.getName() + " has been added to the list.");
    }
    public void removeVisitor(String ticketNumber) {
        Visitor toRemove = null;
        for (Visitor visitor : visitors) {
            if (visitor.getTicketnumber().equals(ticketNumber)) {
                toRemove = visitor;
                break;
            }
        }
        if (toRemove != null) {
            visitors.remove(toRemove);
            System.out.println(toRemove.getName() + " has been removed from the list.");
        } else {
            System.out.println("No visitor found with ticket number: " + ticketNumber);
        }
    }
    public void displayVisitors() {
        if (visitors.isEmpty()) {
            System.out.println("The visitor list is empty.");
            return;
        }
        System.out.println("List of Visitors:");
        for (Visitor visitor : visitors) {
            System.out.println(visitor);
        }
    }
    public int getVisitorCount() {
        return visitors.size();
    }
}
