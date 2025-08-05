package Entity;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

class Student {
    int id;

    String name;

    double percentage;

    String specialization;

    public Student(int id, String name, double percentage, String specialization) {
        this.id = id;

        this.name = name;

        this.percentage = percentage;

        this.specialization = specialization;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPercentage() {
        return percentage;
    }

    public String getSpecialization() {
        return specialization;
    }

    @Override
    public String toString() {
        return id + "-" + name + "-" + percentage + "-" + specialization;
    }

    public static void main(String[] args){

        List<Student> listOfStudents = new ArrayList<Student>();

        listOfStudents.add(new Student(111, "John", 81.0, "Mathematics"));

        listOfStudents.add(new Student(222, "Harsha", 79.5, "History"));

        listOfStudents.add(new Student(333, "Ruth", 87.2, "Computers"));

        listOfStudents.add(new Student(444, "Aroma", 63.2, "Mathematics"));

        listOfStudents.add(new Student(555, "Zade", 83.5, "Computers"));

        listOfStudents.add(new Student(666, "Xing", 58.5, "Geography"));

        listOfStudents.add(new Student(777, "Richards", 72.6, "Banking"));

        listOfStudents.add(new Student(888, "Sunil", 86.7, "History"));

        listOfStudents.add(new Student(999, "Jordan", 58.6, "Finance"));

        listOfStudents.add(new Student(101010, "Chris", 89.8, "Computers"));


        // Predicate – Tests an object

//    Predicate represents an operation which takes an argument T and returns a boolean. Use this functional interface,
//    if you want to define a lambda expression which performs some test on an argument
//    and returns true or false depending upon outcome of the test.

        // Example if you only want List of students whose specialisation is Mathematics;

        List<Student> result = listOfStudents.stream().filter(s -> s.getSpecialization().equalsIgnoreCase("Mathematics")).collect(Collectors.toList());

        System.out.println(result);

        // Now using the Predicate Interface :

        Predicate<Student> mathematicsStudent = (Student student) -> student.getSpecialization().equals("Mathematics");

        List<Student> result1 = new ArrayList<>();

        for(Student student : listOfStudents){
            if(mathematicsStudent.test(student)){
                result1.add(student);
            }
        }

        System.out.println(result1);

        Consumer<Student> percentageConsumer = (Student student) -> {
            System.out.println(student.getName()+" : "+student.getPercentage());
        };

        for (Student student : listOfStudents)
        {
            percentageConsumer.accept(student);
        }

        Function<Student, String> nameFunction = (Student Student) -> Student.getName();

        List<String> studentNames = new ArrayList<String>();

        for (Student student : listOfStudents)
        {
            studentNames.add(nameFunction.apply(student));
        }

        System.out.println(studentNames);


    }
}