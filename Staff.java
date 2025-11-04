public class Staff extends Person {
    private int idstaff;
    private String jobTitle;
    private double salary;
    private String shiftTiming;
    public Staff(String name, int age, String gender, String jobTitle, double salary, String shiftTiming,int idsatff) {
        super(name, age, gender);
        this.jobTitle = jobTitle;
        this.salary = salary;
        this.shiftTiming = shiftTiming;
        this.idstaff=idsatff;
    }
     public int getIdstaff() {
        return idstaff;
    }

    public void setIdstaff(int idsaff) {
        this.idstaff = idsaff;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getShiftTiming() {
        return shiftTiming;
    }

    public void setShiftTiming(String shiftTiming) {
        this.shiftTiming = shiftTiming;
    }

    public void performDuty(String duty) {
        System.out.println(getName() + " is performing duty: " + duty);
    }

    public void increaseSalary(double increment) {
        this.salary += increment;
        System.out.println("New salary for " + getName() + " is " + salary);
    }

    @Override
    public String toString() {
        return super.toString() +", id staff: "+idstaff+ ", Job Title: " + jobTitle + ", Salary: " + salary + ", Shift Timing: " + shiftTiming;
    }
}
