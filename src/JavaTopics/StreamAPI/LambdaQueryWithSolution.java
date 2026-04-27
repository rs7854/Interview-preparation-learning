package JavaTopics.StreamAPI;

import JavaTopics.StreamAPI.Entity.Employee;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class LambdaQueryWithSolution {


    public static void main(String[] args) {

        List<Employee> empList = new ArrayList<Employee>();

        empList.add(new Employee(111, "Jiya Brein", 32, "Female", "HR", 2011, 25000.0));
        empList.add(new Employee(122, "Paul Niksui", 25, "Male", "Sales And Marketing", 2015, 13500.0));
        empList.add(new Employee(133, "Martin Theron", 29, "Male", "Infrastructure", 2012, 18000.0));
        empList.add(new Employee(144, "Murali Gowda", 28, "Male", "Product Development", 2014, 32500.0));
        empList.add(new Employee(155, "Nima Roy", 27, "Female", "HR", 2013, 22700.0));
        empList.add(new Employee(166, "Iqbal Hussain", 43, "Male", "Security And Transport", 2016, 10500.0));
        empList.add(new Employee(177, "Manu Sharma", 35, "Male", "Account And Finance", 2010, 27000.0));
        empList.add(new Employee(188, "Wang Liu", 31, "Male", "Product Development", 2015, 34500.0));
        empList.add(new Employee(199, "Amelia Zoe", 24, "Female", "Sales And Marketing", 2016, 11500.0));
        empList.add(new Employee(200, "Jaden Dough", 38, "Male", "Security And Transport", 2015, 11000.5));
        empList.add(new Employee(211, "Jasna Kaur", 27, "Female", "Infrastructure", 2014, 15700.0));
        empList.add(new Employee(222, "Nitin Joshi", 25, "Male", "Product Development", 2016, 28200.0));
        empList.add(new Employee(233, "Jyothi Reddy", 27, "Female", "Account And Finance", 2013, 21300.0));
        empList.add(new Employee(244, "Nicolus Den", 24, "Male", "Sales And Marketing", 2017, 10700.5));
        empList.add(new Employee(255, "Ali Baig", 23, "Male", "Infrastructure", 2018, 12700.0));
        empList.add(new Employee(266, "Sanvi Pandey", 26, "Female", "Product Development", 2015, 28900.0));
        empList.add(new Employee(277, "Anuj Chettiar", 31, "Male", "Product Development", 2012, 35700.0));

        empList.add(new Employee(279, "RS", 31, "Male", "Product Development", 2010, 35700.0));

//  ====================================================================================================================================================================
//        Query 3.1 : How many male and female employees are there in the organization?
//        {Male=12, Female=6}

//        System.out.println(empList.stream().collect(Collectors.groupingBy(Employee::getGender, Collectors.counting())));

//  ===========================================================================================================================================================
//        Query 3.2 : Print the name of all departments in the organization?
//        HR
//        Sales And Marketing
//        Infrastructure
//        Product Development
//        Security And Transport
//        Account And Finance

//        empList.stream().map(Employee::getDepartment).distinct().forEach(System.out::println);

//  ===========================================================================================================================================================
//        Query 3.3 : What is the average age of male and female employees?
//      {Male=30.25, Female=27.166666666666668}

//        System.out.println(empList.stream().collect(Collectors.groupingBy(Employee::getGender, Collectors.averagingInt(Employee::getAge))));


//  ===========================================================================================================================================================
//        Query 3.4 : Get the details of highest paid employee in the organization?
//        Anuj Chettiar

//        empList.stream().max(Comparator.comparing(Employee::getSalary)).ifPresent(emp -> System.out.println("Highest Paid: " + emp.getName()));;


//  ===========================================================================================================================================================
//        Query 3.5 : Get the names of all employees who have joined after 2015?
//        Id : 166, Name : Iqbal Hussain, age : 43, Gender : Male, Department : Security And Transport, Year Of Joining : 2016, Salary : 10500.0
//        Id : 199, Name : Amelia Zoe, age : 24, Gender : Female, Department : Sales And Marketing, Year Of Joining : 2016, Salary : 11500.0
//        Id : 222, Name : Nitin Joshi, age : 25, Gender : Male, Department : Product Development, Year Of Joining : 2016, Salary : 28200.0
//        Id : 244, Name : Nicolus Den, age : 24, Gender : Male, Department : Sales And Marketing, Year Of Joining : 2017, Salary : 10700.5
//        Id : 255, Name : Ali Baig, age : 23, Gender : Male, Department : Infrastructure, Year Of Joining : 2018, Salary : 12700.0


//        empList.stream().filter(x->x.getYearOfJoining()>2015).forEach(System.out::println);


//  ===========================================================================================================================================================
//        Query 3.6 : Count the number of employees in each department?
//        {Product Development=6, Security And Transport=2, Sales And Marketing=3, Infrastructure=3, HR=2, Account And Finance=2}

//        System.out.println(empList.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting())));


//  ============================================================================================================================================================
//        Query 3.7 : What is the average salary of each department?
//        {Product Development=32583.333333333332,
//        Security And Transport=10750.25,
//        Sales And Marketing=11900.166666666666,
//        Infrastructure=15466.666666666666,
//        HR=23850.0,
//        Account And Finance=24150.0}

//        empList.stream().collect(
//                Collectors.groupingBy(Employee::getDepartment, Collectors.averagingDouble(Employee::getSalary))).forEach((key,value)->System.out.println(key+"="+ value));


//  ============================================================================================================================================================
//        Query 3.8 : Get the details of youngest male employee in the product development department?
//        Optional[Id : 222, Name : Nitin Joshi, age : 25, Gender : Male, Department : Product Development, Year Of Joining : 2016, Salary : 28200.0]


//        empList.stream()
//       .filter(e -> "Product Development".equals(e.getDepartment()))
//       .filter(e -> "Male".equalsIgnoreCase(e.getGender()))
//       .min(Comparator.comparing(Employee::getAge))
//       .ifPresent(System.out::println);

//  ============================================================================================================================================================
//        Query 3.9 : Who has the most working experience in the organization?
//        Optional[Id : 177, Name : Manu Sharma, age : 35, Gender : Male, Department : Account And Finance, Year Of Joining : 2010, Salary : 27000.0]

//        System.out.println(empList.stream().min(Comparator.comparing(Employee::getYearOfJoining)).get());

//  =============================================================================================================================================================================
//        Query 3.10 : How many male and female employees are there in the sales and marketing team?
//        {Female=1, Male=2}

//        System.out.println(empList.stream().filter(x->x.getDepartment().equalsIgnoreCase("sales and marketing"))
//                .collect(Collectors.groupingBy(Employee::getGender,Collectors.counting())));

//  ============================================================================================================================================================
//        Query 3.11 : What is the average salary of male and female employees?
//        {Male=22500.083333333332, Female=20850.0}

//        System.out.println(empList.stream().collect(Collectors.groupingBy(Employee::getGender,Collectors.averagingDouble(Employee::getSalary))));


//  ===================================================================================================================================
//        Query 3.11.1 : what is the avg salary dept wise of male and female ?
/*
--------------------------------------------------
Department: Product Development
    Gender: Female | Avg Salary: 28900.00
    Gender: Male   | Avg Salary: 33320.00
--------------------------------------------------
Department: Security And Transport
    Gender: Male   | Avg Salary: 10750.25
--------------------------------------------------
*/
        //1stWay
        empList.stream().collect(
                Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.groupingBy(
                                Employee::getGender,
                                Collectors.averagingDouble(Employee::getSalary))
                ));

        //2nd way
        Map<String, Double> avgSalary = empList.stream()
                .collect(Collectors.groupingBy(
                        e -> e.getDepartment() + "_" + e.getGender(),
                        Collectors.averagingDouble(Employee::getSalary)
                ));

//        avgSalaryByDeptAndGender.forEach((department, genderMap) -> {
//            System.out.println("Department: " + department);
//            genderMap.forEach((gender, avgSalary) -> {
//                System.out.printf("    Gender: %-6s | Avg Salary: %.2f%n", gender, avgSalary);
//            });
//            System.out.println("--------------------------------------------------");
//        });

//  =======================================================================================================================
//        Query 3.11.2 : what is highest salary by dept wise ?
//        Product Development=35700.0,
//        Security And Transport=11000.5,
//        Sales And Marketing=13500.0,
//        Infrastructure=18000.0,
//        HR=25000.0, Account And Finance=27000.0


//        empList.stream().collect(Collectors.groupingBy(
//                Employee::getDepartment,
//                Collectors.maxBy(Comparator.comparing(Employee::getSalary))
//        )).forEach((x,y)-> System.out.println(x+"="+y.map(Employee::getSalary).orElse(0.0)));


//  ===================================================================================================================================
//        Query 3.11.3 : who have the highest salary by dept wise ?
//        Product Development=Anuj Chettiar,
//        Security And Transport=Jaden Dough,
//        Sales And Marketing=Paul Niksui,
//        Infrastructure=Martin Theron,
//        HR=Jiya Brein,
//        Account And Finance=Manu Sharma


//        empList.stream().collect(Collectors.groupingBy(
//                Employee::getDepartment,
//                Collectors.maxBy(Comparator.comparing(Employee::getSalary))))
//                .forEach((x,y)->System.out.println(x+"-"+y.map(Employee::getName).orElse("")));


//  ============================================================================================================================================================
//        Query 3.12 : List down the names of all employees in each department?
//        Product Development=[Murali Gowda, Wang Liu, Nitin Joshi, Sanvi Pandey, Anuj Chettiar, RS],
//        Security And Transport=[Iqbal Hussain, Jaden Dough],
//        Sales And Marketing=[Paul Niksui, Amelia Zoe, Nicolus Den],
//        Infrastructure=[Martin Theron, Jasna Kaur, Ali Baig], HR=[Jiya Brein, Nima Roy],
//        Account And Finance=[Manu Sharma, Jyothi Reddy]


//        empList.stream().collect(Collectors.groupingBy(Employee::getDepartment,
//                Collectors.toList())).forEach((x,y)-> System.out.println(x+"="+y.stream().map(Employee::getName).toList()));


//  ============================================================================================================================================================
//        Query 3.13 : What is the average salary and total salary of the whole organization?
//        DoubleSummaryStatistics{count=18, sum=395101.000000, min=10500.000000, average=21950.055556, max=35700.000000}


//        System.out.println(empList.stream().collect(Collectors.summarizingDouble(Employee::getSalary)));


//  ============================================================================================================================================================
//        Query 3.14 : Separate the employees who are younger or equal to 25 years from those employees who are older than 25 years.

//        Map<String,List<Employee>> map = empList.stream().collect(Collectors.groupingBy(
//                e->e.getAge()>25 ? "OlderThan25" : "YoungerThan25"
//        ));


//        Map<Boolean, List<Employee>> partitioned = empList.stream().collect(Collectors.partitioningBy(x->x.getAge()>25));
//        Map<String, List<Employee>> customKeyMap = new HashMap<>();
//        customKeyMap.put("OlderThan25", partitioned.get(true));
//        customKeyMap.put("25OrYounger", partitioned.get(false));


//  ============================================================================================================================================================
//        Query 3.15 : Who is the oldest employee in the organization? What is his age and which department he belongs to?
//        Iqbal Hussain-Security And Transport

//        Employee employee = empList.stream().max(Comparator.comparing(Employee::getAge)).get();
//        System.out.println(employee.getName() + "-" + employee.getDepartment());

//  ============================================================================================================================================================
//        Query 3.16 :


//  ============================================================================================================================================================
//        Query 3.17   find the dept whose have highest number of employees?


//         String key = empList.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()))
//                .entrySet().stream().max(Comparator.comparing(Map.Entry::getValue)).orElse(null).getKey();
//
//        System.out.println(key);


//============================================================================================================================================================
//      3.18 find the Third max salary by dept

//        Map<String, Optional<Double>> thirdMaxSalaryByDept = empList.stream()
//                .collect(Collectors.groupingBy(
//                        Employee::getDepartment,
//                        Collectors.collectingAndThen(
//                                Collectors.mapping(
//                                        Employee::getSalary,
//                                        Collectors.toCollection((Supplier<TreeSet<Double>>) () -> new TreeSet<>(Comparator.reverseOrder()))
//                                ),
//                                set -> set.stream().skip(2).findFirst()
//                        )
//                ));


    }
}
