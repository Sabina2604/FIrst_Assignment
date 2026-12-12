public class Student {
    private String name;
    private int id;
    private String major;
    private double gpa;
    private int credits;

    public Student(int id, String major, String name) {
        this.id = id;
        this.major = major;
        this.name = name;
        this.gpa = 0.0;
        this.credits = 0;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public double getGpa() {
        return gpa;
    }
    public void setGpa(double gpa) {
        if(gpa >= 0.0 && gpa <= 4.0){
        this.gpa = gpa;}
    }
    public int getCredits() {
        return credits;
    }
    public void setCredits(int credits) {
        if(credits>0){
        this.credits = credits;}
    }

    public void addCredits(int c){
        if(c>0){
            credits += c;
        }
    }

    public void updateGPA(double newGPA){
        if(newGPA >= 0.0 && newGPA <= 4.0){
            gpa=newGPA;
        }
    }

    public boolean isHonors(){
        return gpa >=3.5;
    }

    @Override
    public String toString() {
        return "Name: " + name +
                ", ID: " + id +
                ", Major: " + major +
                ", GPA: " + gpa +
                ", Credits: " + credits;
    }
}
