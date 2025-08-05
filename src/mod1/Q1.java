class Student {
    private String name;
    public void setName(String name) {
        this.name = name;
    }
    public String getName() {
        return this.name;
    }
}

public class Q1 {
    public static void main(String[] args) {
        Student st = new Student();
        st.setName("John Doe");
        System.out.println("Student name is: " + st.getName());
    }
}
