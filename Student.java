class Student {
    private int roll_no;
    private String name;
    private float marks;

    public void setter(int roll_no, String name, float marks) {
        this.roll_no = roll_no;
        this.name = name;
        this.marks = marks;
    }

    public void getter() {
        System.out.println("Student Information");
        System.out.println("Roll No = " + roll_no);
        System.out.println("Name = " + name);
        System.out.println("Marks = " + marks);
    }
}

class Ex_1 {
    public static void main(String[] args) {
        Student s = new Student();
        s.setter(10, "Atmaram Tukaram Bhide", 30.2f);
        s.getter();
    }
}
