package JavaTopics.StreamAPI.FlatMap;

import java.util.List;


public class Exp {


    public static void main(String[] args) {


        List<Employee> employees = List.of(
                new Employee("RS", List.of("Java", "Spring", "Docker")),
                new Employee("Anuj", List.of("Spring", "Kubernetes", "AWS")),
                new Employee("Riya", List.of("Python", "ML"))
        );


//        Get all unique skills (flattened)

        System.out.println(employees);
        List<String> list = employees.stream().map(Employee::getSkills).flatMap(List::stream).distinct().toList();
        System.out.println(list);



    }








}


