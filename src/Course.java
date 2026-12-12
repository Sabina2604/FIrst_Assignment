public class Course {
    private String courseName;
    private String instructor;
    private Student[] students;

    public Course(String courseName, String instructor, int size) {
        this.courseName = courseName;
        this.instructor = instructor;
        if (size < 0) {
            size = 0;
        }
        this.students = new Student[size];
    }

    public void addStudent(Student s, int index) {
        if (index >= 0 && index < students.length && s != null) {
            students[index] = s;
        }
    }

    public double courseAverageGPA() {
        double sum = 0;
        int cnt = 0;
        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                sum += students[i].getGpa();
                cnt++;
            }
        }
        if (cnt == 0) {
            return 0.0;
        }
        return sum / cnt;
    }

    public Student highestCreditStudent() {
        Student max = null;
        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                if (max == null || students[i].getCredits() > max.getCredits()) {
                    max = students[i];
                }
            }
        }
        return max;
    }

    public String toString() {
        return "Course: " + courseName +
                ", Instructor: " + instructor +
                ", Average GPA: " + courseAverageGPA();
    }
}
