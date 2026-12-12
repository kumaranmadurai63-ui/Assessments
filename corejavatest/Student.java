package corejavatest;

public class Student {

    private int studentId;
    private String studentName;

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    
        public static void main(String[] args) {
        	// TODO Auto-generated method stub

        Student student = new Student();

        student.setStudentId(101);
        student.setStudentName("Anupriya");

        System.out.println("Student ID: " + student.getStudentId());
        System.out.println("Student Name: " + student.getStudentName());
    }
}