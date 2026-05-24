package com.hotel.booking;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("emp")
public class Test3 {

    //Write the rest end point using java8 & springboot :-
    //a) post end point fetching the all the JobType?
    //b) highest salary for specified jobtype?[{empName ="A" , "JOB_TYPE_1" , 20000},
    // {empName ="B" , "JOB_TYPE_2" , 10000},{empName ="C" , "JOB_TYPE_1" , 15000}
    //, {empName ="D" , "JOB_TYPE_2" , 14000}]

    @PostMapping("/job-types")
    public List<String> getAllJobTypes(){
        List<Employee> employees = List.of(new Employee("A","JOB_TYPE_1", 20000),
                new Employee("B","JOB_TYPE_1", 10000),
                new Employee("C","JOB_TYPE_2", 15000),
                new Employee("C","JOB_TYPE_2", 14000));

        return employees.stream().map(Employee::getJobType).distinct().toList();
    }
}

@Data
@AllArgsConstructor
class Employee{
    private String empName;
    private String jobType;
    private double salary;
}









//Write SQL Query to find out highest salary in each department (tables: employee,dept)


// select d.dept, e.salary from employee join dept d on e.department_id = d.department_id
// where e.salary =
// (select MAX(e2.salary) from employee e2 where e2.department_id = e.department_id);












