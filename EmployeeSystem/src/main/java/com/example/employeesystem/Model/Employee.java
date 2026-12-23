package com.example.employeesystem.Model;


import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@AllArgsConstructor
@Data
public class Employee
{

    // ID
    @NotEmpty(message = "Cannot be null")
    @Size(min = 3, message = "Lenght must be more than 2 ")
    private String id;

    // Name // 
    @NotEmpty(message = "Cannot be null")
    @Size(min = 5, message = "Lenght must be more than 4 ")
    private String name;

    // Email :

    @NotEmpty(message = "Cannot be null")
    @Email(message = "Must be a valid email")
    private String email;

    //Must vaild email

    // PhoneNumber:

    @NotEmpty(message = "Phone Number Cannot be null")
    @Pattern(regexp = "^05\\d{8}$", message = "Phone number must start with 055 and be 10 digits")
    private String phonenumber;




    // Age

    @NotEmpty(message = "Age Cannot be null")
    @Min (value = 26,message = "Lenght must be more than 25")
    private Integer age;


    // Postition
    @NotEmpty(message = "Position Cannot be null")
    @Pattern(regexp ="^(Supervisor|coordinator)$",message ="The Postiton is Not Found")
    private String position;


    // onleave


    @AssertFalse(message = "On leave must initially be false")
   private boolean onLeave;

    // hireDate

    @NotNull(message = "Hire date cannot be null")
    @PastOrPresent(message = "Hire date must be in the past or present")
    private LocalDate hireDate;

    // AnnualLeave
    @NotNull(message =  "cannot be null")
    @Positive(message = "must be a positive number")
    private Integer annuleave;


}


