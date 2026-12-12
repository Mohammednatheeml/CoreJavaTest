package corejavaprogramming;

class Student {
    
    private String name;
    private int rollNumber;
    private double marks;

    
    public void setName(String name) {
        this.name = name;
    }

    public void setRollNumber(int rollNumber) {
        this.rollNumber = rollNumber;
    }

    public void setMarks(double marks) {
        if (marks >= 0 && marks <= 100) {
            this.marks = marks;
        } else {
            System.out.println("Invalid marks! Must be between 0 and 100.");
        }
    }

    
    public String getName() {
        return name;
    }

    public int getRollNumber() {
        return rollNumber;
    }

    public double getMarks() {
        return marks;
    }



    public static void main(String[] args) {
        
        Student s1 = new Student();
        s1.setName("Ananya");
        s1.setRollNumber(101);
        s1.setMarks(88.5);

    
        System.out.println("Student Name: " + s1.getName());
        System.out.println("Roll Number: " + s1.getRollNumber());
        System.out.println("Marks: " + s1.getMarks());
    }   
}
