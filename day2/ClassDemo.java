package day2;

import java.util.Scanner;

public class ClassDemo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the student details\nName: ");
        String name = sc.nextLine();

        System.out.print("USN: ");
        String usn = sc.nextLine();

        Student st = new Student();

        st.setName(name);
        st.setUsn(usn);

        System.out.println(st);

        sc.close();
    }
}

class Student {

    private String name;
    private String usn;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUsn() {
        return usn;
    }

    public void setUsn(String usn) {
        this.usn = usn;
    }

    @Override
    public String toString() {
        return "Student Details\nName = " + name + "\nUSN = " + usn;
    }
}