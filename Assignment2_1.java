package Assignments.Assignment2_1;
import java.util.*;

/**
 * Assignment 2_1
 * Instructor: Zaki Asmat
 * Class: PROG 24178
 * @author Zubear Nassimi
 * Student id# 991628529
 * Date: February 7th 2021
 */

public class Assignment2_1 
{
    public static void main(String[]args)
    {
        //Technology Department
        
        ArrayList<Student>  johnsStudents        = new ArrayList<>();
        ArrayList<Student>  julietsStudents      = new ArrayList<>();
        ArrayList<Teacher>  technologyTeachers   = new ArrayList<>();
        ArrayList<Staff>    nightStaff           = new ArrayList<>();

        Student cindy       = new Student ("Cindy", "Female", 21, 123456);
        Student mark        = new Student ("Mark", "Male", 23, 789123);
        Student peter       = new Student ("Peter", "Male", 24, 123845);
        Student stephanie   = new Student ("Stephanie", "Female", 19, 345123);
        Teacher john        = new Teacher ("John", "Male", 35, 45000, johnsStudents);
        Teacher juliet      = new Teacher ("Juliet", "Female", 32, 53000, julietsStudents);
        Staff   bob         = new Staff   ("Bob", "Male", 40, 25000, 24);
        Staff   jason       = new Staff   ("Jason", "Male", 36, 19000, 18);
        
        johnsStudents       .add(cindy);
        johnsStudents       .add(mark);
        julietsStudents     .add(peter);
        julietsStudents     .add(stephanie);
        technologyTeachers  .add(john);
        technologyTeachers  .add(juliet);
        nightStaff          .add(bob);
        nightStaff          .add(jason);
        
        Department technology = new Department("Technology", nightStaff, technologyTeachers);
        
        System.out.println(technology.toString());
    }
}

class Department
{   
    private String              name;
    private ArrayList<Staff>    staff   = new ArrayList<>();
    private ArrayList<Teacher>  teacher = new ArrayList<>();
    
    public Department(String name, ArrayList<Staff>staff, ArrayList<Teacher> teacher)                                                
    {
        this.name    = name;
        this.staff   = staff;
        this.teacher = teacher;
    }
    
    public Department()
    {
        this.name = " ";
    }
    
    public void setDepartmentName(String name)
    {
        this.name = name;
    }
    
    public String getDepartmentName()
    {
        return this.name;
    }
    
    public void addStaff(Staff staff)                                         
    {
        this.staff.add(staff);
    }
    
    public ArrayList<Staff> getStaff()                                      
    {
        return this.staff;
    }
    
    public void addTeacher(Teacher teacher)                                         
    {
        this.teacher.add(teacher);
    }
    
    public ArrayList<Teacher> getTeacher()                                      
    {
        return this.teacher;
    }
 
    public String toString()
    {                                                                           
        return (" This is the " + this.name + " department and it consists of "
                + "\n*************************************\n" 
                + this.staff 
                + "\n*************************************\n" 
                + this.teacher);
    }
}

class Staff extends Employee
{
    private int locker;
    
    public Staff (String name, String sex, int age, int income, int locker)
    {
        super           (name, sex, age, income);      // from employee
        this.locker =   locker;
    }
    
    public Staff()
    {
        this.locker = 0;
    }
    
    public void setLocker(int locker)
    {
        this.locker = locker;
    }
    
    public int getLocker()
    {
        return this.locker;
    }
    
    public String toString()
    {
        return ("\n I am staff worker "                + this.name +
                "\n I am a "                           + this.sex +
                " and "                                + this.age +
                " years old\n I make $"                + this.income +
                " in a year\n My locker number is "    + this.locker +
                "\n");
    }
}

class Teacher extends Employee
{
    private ArrayList<Student> student = new ArrayList<>();
    
    public Teacher (String name, String sex, int age, int income, ArrayList<Student> student)
    {
        super           (name, sex, age, income);      // from employee
        this.student =  student;
    }
    
    public void addStudent(Student student)                                         
    {
        this.student.add(student);
    }
    
    public ArrayList<Student> getStudent()                                      
    {
        return this.student;
    }
    
    public String toString()
    {
        return ("\n i am teacher "                          + this.name +
                "\n I am a "                                + this.sex +
                " and "                                     + this.age +
                " years old\n I make $"                     + this.income +
                " in a year\n My students are: \n"          + this.student +
                "\n-------------------------------------\n");
    }
}

class Student extends Person
{
    private int id;
    
    public Student (String name, String sex, int age, int id)
    {
        super       (name, sex, age);      //person
        this.id =   id;
    }
    
    public Student ()
    {
        this.id = 0;
    }
    
    public void setId(int id)
    {
        this.id = id;
    }
    
    public int getId()
    {
        return this.id;
    }
    
    public String toString()
    {
        return ("\n Hi i am student "                       + this.name +
                "\n I am "                                  + this.sex +
                " and "                                     + this.age +
                " years old\n My student id number is "     + this.id +
                "\n");
    }
}

abstract class Employee extends Person
{
    int income;
    
    public Employee(String name, String sex, int age, int income)
    {
        super           (name, sex, age);      //person
        this.income =   income;
    }
    
    public Employee()
    {
        this.income = 0;
    }
    
    public void setIncome(int income)
    {
        this.income = income;
    }
    
    public int getIncome()
    {
        return this.income;
    }
    
    public String toString()
    {
        return (" i am an employee, my name is "    + this.name +
                "\n I am a "                        + this.sex +
                " and "                             + this.age +
                " years old\n I make $"             + this.income +
                " in a year");
    }
}

abstract class Person
{
    String  name;
    String  sex;
    int     age;
   
    public Person(String name, String sex, int age)
    {
        this.name   = name;
        this.sex    = sex;
        this.age    = age;
    }
    
    public Person()
    {
        this.name   = "";
        this.sex    = "";
        this.age    = 1;
    }
    
    public void setName(String name)
    {
        this.name = name;
    }
    
    public String getName()
    {
        return this.name;
    }
    
    public void setSex(String sex)
    {
        this.sex = sex;
    }
    
    public String getSex()
    {
        return this.sex;
    }
    
    public void setAge(int age)
    {
        this.age = age;
    }
    
    public int getAge()
    {
        return this.age;
    }
    
    public String toString()
    {
        return (" i am a person, my name is "   + this.name +
                "\n I am "                      + this.sex +
                " and "                         + this.age +
                " years old.");
    }
}