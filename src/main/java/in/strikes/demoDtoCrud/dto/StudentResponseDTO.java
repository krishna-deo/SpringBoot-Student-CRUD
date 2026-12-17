package in.strikes.demoDtoCrud.dto;

public class StudentResponseDTO {
    private Long id;
    private String name;
    private String email;
    private Long rollNo;
    private Integer age;

    public StudentResponseDTO() {}
    public StudentResponseDTO(Long id, String name, String email, Long rollNo, Integer age) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.rollNo = rollNo;
        this.age = age;
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Long getRollNo() {
        return rollNo;
    }

    public void setRollNo(Long rollNo) {
        this.rollNo = rollNo;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

}
