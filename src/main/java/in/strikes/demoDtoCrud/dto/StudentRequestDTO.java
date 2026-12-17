package in.strikes.demoDtoCrud.dto;

import jakarta.validation.constraints.*;

public class StudentRequestDTO {
    @NotBlank @Size(min = 3, max = 50)
    private String name;

    @NotBlank @Email
    private String email;

    @NotNull @Positive @Max(9999)
    private Long rollNo;

    @NotNull @Min(18) @Max(50)
    private Integer age;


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

    public StudentRequestDTO() {} //Default Constructor
    public StudentRequestDTO(String name, String email, Integer age, Long rollNo) {
        this.name = name;
        this.email = email;
        this.age = age;
        this.rollNo = rollNo;
    }

}
