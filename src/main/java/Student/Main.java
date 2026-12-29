
package Student;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

    public static void main(String[] args)
    {
    	System.out.println("hi");

        // Create Spring IoC Container
        ClassPathXmlApplicationContext context =
                new ClassPathXmlApplicationContext(
                        "applicationContext.xml");

        // Retrieve Student Object from Spring Container
        Student student =
                context.getBean("student", Student.class);

        // Calculate Total
        System.out.println("Total Marks: " + student.findTotal());

        // Calculate Average
        System.out.println("Average: " + student.findAverage());

        // Calculate Grade
        student.findGrade();

        // Display Complete Student Details
        student.printDetail();

        // Close Spring Container
        context.close();
    }
}
