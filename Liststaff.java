import java.util.ArrayList;

public class Liststaff {
    private ArrayList<Staff> staff;
    public Liststaff() {
        this.staff = new ArrayList<>();
    }
    public void addStaff(Staff staf) {
        staff.add(staf);
        System.out.println(staf.getName() + " has been added to the staff list.");
    }
    public void removeStaff(int  staffId) {
        Staff toRemove = null;
        for (Staff staf : staff) {
            if (staf.getIdstaff()==(staffId)) {
                toRemove = staf;
                break;
            }
        }
        if (toRemove != null) {
            staff.remove(toRemove);
            System.out.println(toRemove.getName() + " has been removed from the staff list.");
        } else {
            System.out.println("No staff member found with ID: " + staffId);
        }
    }
    public Staff findStaff(int staffId) {
        for (Staff staf : staff) {
            if (staf.getIdstaff()==(staffId)) {
                return staf;
            }
        }
        System.out.println("No staff member found with ID: " + staffId);
        return null;
    }
    public void displayStaff() {
        if (staff.isEmpty()) {
            System.out.println("The staff list is empty.");
            return;
        }
        System.out.println("List of Staff Members:");
        for (Staff staf : staff) {
            System.out.println(staf);
        }
    }
    public int getStaffCount() {
        return staff.size();
    }
}
