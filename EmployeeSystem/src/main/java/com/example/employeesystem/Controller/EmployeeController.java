package com.example.employeesystem.Controller;

import com.example.employeesystem.Api.ApiResponse;
import com.example.employeesystem.Model.Employee;
import jakarta.validation.ReportAsSingleViolation;
import jakarta.validation.Valid;
import lombok.Cleanup;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.ResourceBundle;

@RestController

@RequestMapping("api/v1/Employee")

public class EmployeeController {


    ArrayList<Employee> employees = new ArrayList<>();


    @GetMapping("/get")

    public ResponseEntity<?> getEmployee() {
        return ResponseEntity.status(200).body(employees);
    }


    @PostMapping("/post")
    public ResponseEntity<?> CreateNewEmployee(@RequestBody @Valid Employee employee, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        employees.add(employee);
        return ResponseEntity.status(200).body(new ApiResponse("Created Employee"));
    }


    @PutMapping("/put/{index}")

    public ResponseEntity<?> updateEmployee(@PathVariable int index, @RequestBody  @Vaild Employee employee, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        employees.set(index, employee);

        return ResponseEntity.status(200).body(new ApiResponse("update Employee successfully "));
    }


    @DeleteMapping("/delete/{id}")
// remove object 
    public ResponseEntity<?> deleteEmployee(@PathVariable String id) {
        for (Employee employee : employees) {
            if (employee.getId().equals(id)) {
                employees.remove(id);
                return ResponseEntity.status(200).body(new ApiResponse(" Deleted"));
            }

        }
        return ResponseEntity.status(400).body(new ApiResponse("no found"));

    }


    @GetMapping("/search/{position}")
    public ResponseEntity<?> serachPosition(@PathVariable String position) {
        if (!position.equalsIgnoreCase("supervisor") && !position.equalsIgnoreCase("coordinator")) {
            return ResponseEntity.status(400).body(new ApiResponse("Position must be supervisor or coordinator"));
        }
        ArrayList<Employee> SerachPosition = new ArrayList<>();
        for (Employee employee : employees) {
            if (employee.getPosition().equalsIgnoreCase(position)) {
                SerachPosition.add(employee);
            }
        }
        return ResponseEntity.status(200).body(SerachPosition);
    }


    @GetMapping("/AgeRange/{min}/{max}")
    public ResponseEntity<?> AgeRange(@PathVariable int max, @PathVariable int min) {
        if (min > max)
        {
            return ResponseEntity.status(400).body(new ApiResponse("min cannot be greater than max"));
        }

        ArrayList<Employee> EmployeeRange = new ArrayList<>();

        for (Employee employee : employees) {
            if (employee.getAge() >= min && employee.getAge() <= max) {
                EmployeeRange.add(employee);
            }

        }
        return ResponseEntity.status(200).body(EmployeeRange);

    }


    @PutMapping("/leave/{id}")
    public ResponseEntity<?> AnnualLeaveEmployee(@PathVariable String id) {
        for (Employee employee : employees) {
            if (employee.getId().equals(id)) {
                if (employee.isOnLeave()) {
                    return ResponseEntity.status(400).body(new ApiResponse("Employee is already on leave"));
                }
                if (employee.getAnnuleave() < 1)
                {
                    return ResponseEntity.status(400).body(new ApiResponse("Not enough annual leave days remaining"));
                }
                employee.setOnLeave(true);
                employee.setAnnuleave(employee.getAnnuleave() - 1);
                return ResponseEntity.status(200).body(new ApiResponse("Leave applied successfully"));
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("Employee not found"));
    }


    @GetMapping("/no-leave")
    public ResponseEntity<?> noAnnualLeave() {
        ArrayList<Employee> noLeave = new ArrayList<>();
        for (Employee employee : employees) {
            if (employee.getAnnuleave() == 0) {
                noLeave.add(employee);
            }
        }
        return ResponseEntity.status(200).body(noLeave);
    }


  @PutMapping("/promote/{supervisorId}/{employeeId")

  public ResponseEntity<?> promoteEmployee(@PathVariable String supervisorId, @PathVariable String employeeId)
  {
        Employee supervisor = null;
        Employee employee = null;

      for (Employee emp : employees)
      {
          if (emp.getId().equals(supervisorId))
              supervisor = emp;
          if (emp.getId().equals(employeeId))
              employee = emp;
      }
      if (supervisor == null || !supervisor.getPosition().equalsIgnoreCase("supervisor")) {

          {;
          return ResponseEntity.status(400).body("only supervisor can promots ");
      }
          if (employee.getAge() < 30) {
              return ResponseEntity.status(400).body(new ApiResponse("Employee must be at least 30 years old"));
          }

          if (employee.isOnLeave()) {
              return ResponseEntity.status(400).body(new ApiResponse("Employee is currently on leave"));
          }

          employee.setPosition("supervisor");
          return ResponseEntity.status(200).body(new ApiResponse("Employee promoted to supervisor"));

  }




}



}





