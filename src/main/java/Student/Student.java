
package Student;

public class Student 
{

    private String name;
    private int rollNumber;

    private int math_Marks;
    private int science_Marks;
    private int english_Marks;
    private int PHE_Marks;
    private int nativLang_Marks;

    private int average;
    private String grade;

    // HAS-A Relationship
    private Address address;

    // Getter and Setter Methods

    public String getName() 
    {
        return name;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public int getRollNumber()
    {
        return rollNumber;
    }

    public void setRollNumber(int rollNumber) 
    {
        this.rollNumber = rollNumber;
    }

    public int getMath_Marks() 
    {
        return math_Marks;
    }

    public void setMath_Marks(int math_Marks)
    {
        this.math_Marks = math_Marks;
    }

    public int getScience_Marks()
    {
        return science_Marks;
    }

    public void setScience_Marks(int science_Marks) 
    {
        this.science_Marks = science_Marks;
    }

    public int getEnglish_Marks() {
        return english_Marks;
    }

    public void setEnglish_Marks(int english_Marks) 
    {
        this.english_Marks = english_Marks;
    }

    public int getPHE_Marks() 
    {
        return PHE_Marks;
    }

    public void setPHE_Marks(int PHE_Marks) 
    {
        this.PHE_Marks = PHE_Marks;
    }

    public int getNativLang_Marks() 
    {
        return nativLang_Marks;
    }

    public void setNativLang_Marks(int nativLang_Marks)
    {
        this.nativLang_Marks = nativLang_Marks;
    }

    public int getAverage()
    {
        return average;
    }

    public void setAverage(int average) 
    {
        this.average = average;
    }

    public String getGrade() 
    {
        return grade;
    }

    public void setGrade(String grade)
    {
        this.grade = grade;
    }

    public Address getAddress()
    {
        return address;
    }

    public void setAddress(Address address)
    {
        this.address = address;
    }

    // 1. Find Total Marks
    public int findTotal() {

        int total = math_Marks + science_Marks
                  + english_Marks + PHE_Marks
                  + nativLang_Marks;

        return total;
    }

    // 2. Find Average
    public int findAverage() {

        int total = findTotal();

        average = total / 5;

        return average;
    }

    // 3. Find Grade
    public void findGrade() {

        int total = findTotal();

        if (total >= 180) {

            if (average >= 90 && average <= 100) {
                grade = "A+";
            }
            else if (average >= 70 && average <= 89) {
                grade = "A";
            }
            else if (average >= 60 && average <= 69) {
                grade = "B";
            }
            else if (average < 60) {
                grade = "C";
            }
        }
        else {

            grade = "";
            System.out.println("Student fail");
        }
    }

    // 4. Print Student Details
    public void printDetail() {

        System.out.println("\n========== STUDENT REPORT ==========");

        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNumber);

        System.out.println("\n---------- SUBJECT MARKS ----------");

        System.out.println("Math Marks: " + math_Marks);
        System.out.println("Science Marks: " + science_Marks);
        System.out.println("English Marks: " + english_Marks);
        System.out.println("PHE Marks: " + PHE_Marks);
        System.out.println("Native Language Marks: " + nativLang_Marks);

        System.out.println("\nTotal Marks: " + findTotal());
        System.out.println("Average: " + average);
        System.out.println("Grade: " + grade);

        System.out.println("\n---------- ADDRESS DETAILS ----------");

        address.displayAddress();

        System.out.println("====================================");
    }
}
