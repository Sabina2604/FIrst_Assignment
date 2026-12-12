public class Main {
    public static void main(String[] args) {
        Student s1 = new Student(101, "IT", "Asem");
        Student s2 = new Student(102, "IT", "Asell");
        Student s3 = new Student(103, "IT", "Miras");
        Student s4 = new Student(104, "IT", "Sabina");
        Student s5 = new Student(105, "IT", "Adil");

        s1.updateGPA(3.8);
        s1.addCredits(25);
        s2.updateGPA(3.4);
        s2.addCredits(15);
        s3.updateGPA(3.3);
        s3.addCredits(20);
        s4.updateGPA(3.9);
        s4.addCredits(10);
        s5.updateGPA(3.7);
        s5.addCredits(5);

        Student[] students = {s1, s2, s3, s4, s5};
        System.out.println("All students: ");
        for (int i = 0; i < students.length; i++) {
            System.out.println(students[i].toString());
        }

        Course course = new Course("OOP", "Aidana", 5);
        for (int i = 0; i < students.length; i++) {
            course.addStudent(students[i], i);
        }

        System.out.println("\nCourse information: ");
        System.out.println(course.toString());
        System.out.println("Highest credit student: ");
        System.out.println(course.highestCreditStudent());

        System.out.println("Top student: "+ getTopStudent(students));
        System.out.println("Honors Students: "+ countHonors(students));
        System.out.println("Total credits: " + totalCredits(students));
    }

    public static Student getTopStudent(Student[] arr){
        Student max = null;
        for(int i=0;i< arr.length ; i++){
            if(arr[i]!=null){
                if(max==null || arr[i].getGpa()>max.getGpa()){
                    max=arr[i];
                }
            }
        }
        return max;
    }

    public static int countHonors(Student[] arr){
        int cnt=0;
        for(int i=0;i<arr.length ; i++){
            if(arr[i]!=null && arr[i].isHonors()){
                cnt++;
            }
        }
        return cnt;
    }

    public static int totalCredits(Student[] arr){
        int sum=0;
        for (int i=0; i<arr.length;i++){
            if (arr[i]!=null) {
                sum+=arr[i].getCredits();
            }
        }
        return sum;
    }

}