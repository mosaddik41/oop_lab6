import java.util.*;


class Student {
    private int studentId;
    private String studentName;
    private String major;

    public Student(int studentId, String studentName, String major) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.major = major;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getMajor() {
        return major;
    }

    @Override
    public String toString() {
        return "Student[ID: " + studentId + ", Name: " + studentName + ", Major: " + major + "]";
    }

    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Student student = (Student) obj;
        return studentId == student.studentId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(studentId);
    }
}

public class StudentInformation {
    public static void main(String[] args) {

   
        List<Student> allStudents = new ArrayList<>();

        Student s1 = new Student(101, "Alice", "Computer Science");
        Student s2 = new Student(102, "Bob", "Electrical Engineering");
        Student s3 = new Student(103, "Charlie", "Mechanical Engineering");
        Student s4 = new Student(104, "David", "Civil Engineering");
        Student s5 = new Student(105, "Eve", "Information Technology");

        // Add students to ArrayList
        allStudents.add(s1);
        allStudents.add(s2);
        allStudents.add(s3);
        allStudents.add(s4);
        allStudents.add(s5);

        System.out.println("=== All Students ===");
        for (Student s : allStudents) {
            System.out.println(s);
        }

        Student newStudent = new Student(106, "Frank", "Architecture");
        allStudents.add(2, newStudent);

        allStudents.remove(4);

        System.out.println("\n=== After Add/Remove in ArrayList ===");
        for (Student s : allStudents) {
            System.out.println(s);
        }

        Set<Student> courseEnrollment = new HashSet<>();
        courseEnrollment.add(s1);
        courseEnrollment.add(s2);
        courseEnrollment.add(s3);

        Student duplicate = new Student(101, "Alice", "Computer Science");
        courseEnrollment.add(duplicate); 

        System.out.println("\nIs Alice enrolled? " + courseEnrollment.contains(s1));

        System.out.println("\n=== Students Enrolled in Course (HashSet) ===");
        for (Student s : courseEnrollment) {
            System.out.println(s);
        }
        System.out.println("Note: Order is not preserved in HashSet.");

        Map<Integer, Student> studentMap = new HashMap<>();
        for (Student s : allStudents) {
            studentMap.put(s.getStudentId(), s);
        }

        int searchId = 103;
        Student foundStudent = studentMap.get(searchId);
        System.out.println("\nStudent with ID " + searchId + ": " + foundStudent);
    }
}
