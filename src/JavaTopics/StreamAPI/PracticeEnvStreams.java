package JavaTopics.StreamAPI;

import JavaTopics.StreamAPI.Entity.Employee;

import java.util.*;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class PracticeEnvStreams {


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



//  ===========================================================================================================================================================
//        Query 3.2 : Print the name of all departments in the organization?
//        HR
//        Sales And Marketing
//        Infrastructure
//        Product Development
//        Security And Transport
//        Account And Finance



//  ===========================================================================================================================================================
//        Query 3.3 : What is the average age of male and female employees?
//      {Male=30.25, Female=27.166666666666668}


//  ===========================================================================================================================================================
//        Query 3.4 : Get the details of highest paid employee in the organization?
//        Anuj Chettiar



//  ===========================================================================================================================================================
//        Query 3.5 : Get the names of all employees who have joined after 2015?
//        Id : 166, Name : Iqbal Hussain, age : 43, Gender : Male, Department : Security And Transport, Year Of Joining : 2016, Salary : 10500.0
//        Id : 199, Name : Amelia Zoe, age : 24, Gender : Female, Department : Sales And Marketing, Year Of Joining : 2016, Salary : 11500.0
//        Id : 222, Name : Nitin Joshi, age : 25, Gender : Male, Department : Product Development, Year Of Joining : 2016, Salary : 28200.0
//        Id : 244, Name : Nicolus Den, age : 24, Gender : Male, Department : Sales And Marketing, Year Of Joining : 2017, Salary : 10700.5
//        Id : 255, Name : Ali Baig, age : 23, Gender : Male, Department : Infrastructure, Year Of Joining : 2018, Salary : 12700.0


//  ===========================================================================================================================================================
//        Query 3.6 : Count the number of employees in each department?
//        {Product Development=6, Security And Transport=2, Sales And Marketing=3, Infrastructure=3, HR=2, Account And Finance=2}


//  ============================================================================================================================================================
//        Query 3.7 : What is the average salary of each department?
//        {Product Development=32583.333333333332,
//        Security And Transport=10750.25,
//        Sales And Marketing=11900.166666666666,
//        Infrastructure=15466.666666666666,
//        HR=23850.0,
//        Account And Finance=24150.0}



//  ============================================================================================================================================================
//        Query 3.8 : Get the details of youngest male employee in the product development department?
//        Optional[Id : 222, Name : Nitin Joshi, age : 25, Gender : Male, Department : Product Development, Year Of Joining : 2016, Salary : 28200.0]




//  ============================================================================================================================================================
//        Query 3.9 : Who has the most working experience in the organization?
//        Optional[Id : 177, Name : Manu Sharma, age : 35, Gender : Male, Department : Account And Finance, Year Of Joining : 2010, Salary : 27000.0]




//  ===========================================================================================================================================================================     ==
//        Query 3.10 : How many male and female employees are there in the sales and marketing team?
//        {Female=1, Male=2}



//  ============================================================================================================================================================
//        Query 3.11 : What is the average salary of male and female employees?
//        {Male=22500.083333333332, Female=20850.0}


//  ===================================================================================================================================
//        Query 3.12 : what is the avg salary dept wise of male and female ?
//          Product Development={Female=28900.0, Male=33320.0},
//          Security And Transport={Male=10750.25},
//          Sales And Marketing={Female=11500.0, Male=12100.25},
//          Infrastructure={Female=15700.0, Male=15350.0},
//          HR={Female=23850.0},
//          Account And Finance={Female=21300.0, Male=27000.0}}




//  =======================================================================================================================
//        Query 3.13 : what is highest salary by dept wise ?
//        Product Development=35700.0,
//        Security And Transport=11000.5,
//        Sales And Marketing=13500.0,
//        Infrastructure=18000.0,
//        HR=25000.0, Account And Finance=27000.0



//  ===================================================================================================================================
//        Query 3.14 : who have the highest salary by dept wise ?
//        Product Development=Anuj Chettiar,
//        Security And Transport=Jaden Dough,
//        Sales And Marketing=Paul Niksui,
//        Infrastructure=Martin Theron,
//        HR=Jiya Brein,
//        Account And Finance=Manu Sharma



//  ============================================================================================================================================================
//        Query 3.15 : List down the names of all employees in each department?
//        Product Development=[Murali Gowda, Wang Liu, Nitin Joshi, Sanvi Pandey, Anuj Chettiar, RS],
//        Security And Transport=[Iqbal Hussain, Jaden Dough],
//        Sales And Marketing=[Paul Niksui, Amelia Zoe, Nicolus Den],
//        Infrastructure=[Martin Theron, Jasna Kaur, Ali Baig], HR=[Jiya Brein, Nima Roy],
//        Account And Finance=[Manu Sharma, Jyothi Reddy]



//  ============================================================================================================================================================
//        Query 3.16 : What is the average salary and total salary of the whole organization?
//        DoubleSummaryStatistics{count=18, sum=395101.000000, min=10500.000000, average=21950.055556, max=35700.000000}


//  ============================================================================================================================================================
//        Query 3.17 : Separate the employees who are younger or equal to 25 years from those employees who are older than 25 years.
//        {YoungerThan25=[Id : 122, Name : Paul Niksui, age : 25, Gender : Male, Department : Sales And Marketing, Year Of Joining : 2015, Salary : 13500.0, Id : 199, Name : Amelia Zoe, age : 24, Gender : Female, Department : Sales And Marketing, Year Of Joining : 2016, Salary : 11500.0, Id : 222, Name : Nitin Joshi, age : 25, Gender : Male, Department : Product Development, Year Of Joining : 2016, Salary : 28200.0, Id : 244, Name : Nicolus Den, age : 24, Gender : Male, Department : Sales And Marketing, Year Of Joining : 2017, Salary : 10700.5, Id : 255, Name : Ali Baig, age : 23, Gender : Male, Department : Infrastructure, Year Of Joining : 2018, Salary : 12700.0], OlderThan25=[Id : 111, Name : Jiya Brein, age : 32, Gender : Female, Department : HR, Year Of Joining : 2011, Salary : 25000.0, Id : 133, Name : Martin Theron, age : 29, Gender : Male, Department : Infrastructure, Year Of Joining : 2012, Salary : 18000.0, Id : 144, Name : Murali Gowda, age : 28, Gender : Male, Department : Product Development, Year Of Joining : 2014, Salary : 32500.0, Id : 155, Name : Nima Roy, age : 27, Gender : Female, Department : HR, Year Of Joining : 2013, Salary : 22700.0, Id : 166, Name : Iqbal Hussain, age : 43, Gender : Male, Department : Security And Transport, Year Of Joining : 2016, Salary : 10500.0, Id : 177, Name : Manu Sharma, age : 35, Gender : Male, Department : Account And Finance, Year Of Joining : 2010, Salary : 27000.0, Id : 188, Name : Wang Liu, age : 31, Gender : Male, Department : Product Development, Year Of Joining : 2015, Salary : 34500.0, Id : 200, Name : Jaden Dough, age : 38, Gender : Male, Department : Security And Transport, Year Of Joining : 2015, Salary : 11000.5, Id : 211, Name : Jasna Kaur, age : 27, Gender : Female, Department : Infrastructure, Year Of Joining : 2014, Salary : 15700.0, Id : 233, Name : Jyothi Reddy, age : 27, Gender : Female, Department : Account And Finance, Year Of Joining : 2013, Salary : 21300.0, Id : 266, Name : Sanvi Pandey, age : 26, Gender : Female, Department : Product Development, Year Of Joining : 2015, Salary : 28900.0, Id : 277, Name : Anuj Chettiar, age : 31, Gender : Male, Department : Product Development, Year Of Joining : 2012, Salary : 35700.0, Id : 279, Name : RS, age : 31, Gender : Male, Department : Product Development, Year Of Joining : 2010, Salary : 35700.0]}



//  ============================================================================================================================================================
//        Query 3.18 : Who is the oldest employee in the organization? What is his age and which department he belongs to?
//        Security And Transport=Iqbal Hussain



//  ============================================================================================================================================================
//        Query 3.19 :Query 3.21 Find the Third max salary by each gender wise and name of employee?



//  ============================================================================================================================================================
//        Query 3.20   find the dept whose have highest number of employees?
//        Product Development=6



//============================================================================================================================================================
//        Query 3.21 Find the Third max salary by each Department ?




//  ============================================================================================================================================================
//        Query 3.22 Find the Third max salary by each Department and gender wise name and salary?



//         ============================================================================================================================================================



    }
}
