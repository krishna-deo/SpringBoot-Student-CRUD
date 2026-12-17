package in.strikes.demoDtoCrud.dto;

import jakarta.validation.constraints.*;

public class StudentUpdateDTO {
    @Size(min = 3, max = 50)
    private String name;

    @Email
    private String email;

    @Positive @Max(9999)
    private Long rollNo;

    @Min(18) @Max(50)
    private Integer age;


    public StudentUpdateDTO(){}
    public StudentUpdateDTO(String name, String email, Long rollNo, Integer age) {
        this.name = name;
        this.email = email;
        this.rollNo = rollNo;
        this.age = age;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public Long getRollNo() {
        return rollNo;
    }

    public void setRollNo(Long rollNo) {
        this.rollNo = rollNo;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
