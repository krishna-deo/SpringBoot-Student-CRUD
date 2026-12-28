package in.strikes.demoDtoCrud.controller;

import in.strikes.demoDtoCrud.dto.StudentRequestDTO;
import in.strikes.demoDtoCrud.dto.StudentResponseDTO;
import in.strikes.demoDtoCrud.dto.StudentUpdateDTO;
import in.strikes.demoDtoCrud.entity.Student;
import in.strikes.demoDtoCrud.services.StudentServices;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/students")
public class StudentController {

    private final StudentServices studentServices;
     public StudentController(StudentServices studentServices){
         this.studentServices = studentServices;
     }

    //create
    @PostMapping("/create")
    public ResponseEntity<StudentResponseDTO> createStudent(@Valid @RequestBody StudentRequestDTO student){
     return new ResponseEntity<>(studentServices.createStudent(student), HttpStatus.CREATED);
     }

    //GetAll
    @GetMapping("/getAll")
    public ResponseEntity<List<StudentResponseDTO>> getAllStudents(){
         return new ResponseEntity<>(studentServices.getAllStudent(), HttpStatus.OK);
    }

    //GetOne
    @GetMapping("/get")
    public ResponseEntity<StudentResponseDTO> getStudentById(@RequestParam Long id){
        return new ResponseEntity<>(studentServices.getStudentById(id), HttpStatus.OK);
    }

    //GetWithDefaultPage
    @GetMapping("/default-page")
    public ResponseEntity<Page<StudentResponseDTO>> getAllStudentWithDefaultPagination(){
         Page<StudentResponseDTO> students = studentServices.getAllStudentWithDefaultPagination();
         return new ResponseEntity<>(students, HttpStatus.OK);
    }

    //GetStudentWithPAgination
    @GetMapping("/page")
    public ResponseEntity<Page<StudentResponseDTO>> getStudentWhitPagination(Pageable pageable){
         Page<StudentResponseDTO> students = studentServices.getStudentWithPagination(pageable);
         return new ResponseEntity<>(students, HttpStatus.OK);
    }

    //FilterByAge
    @GetMapping("/find")
    public ResponseEntity<List<StudentResponseDTO>> getStudentByFilter(@RequestParam int age){
         List<StudentResponseDTO> students = studentServices.getStudentByFilter(age);
         return new ResponseEntity<>(students, HttpStatus.OK);
    }

    //FindByAgeBetween
    @GetMapping("/age-between")
    public ResponseEntity<List<StudentResponseDTO>> findByAgeBetween(@RequestParam int minAge, @RequestParam int maxAge){
         List<StudentResponseDTO> students = studentServices.findByAgeBetween(minAge,maxAge);
         return new ResponseEntity<>(students, HttpStatus.OK);
    }

    //SearchByOptionalParameter
    @GetMapping("/search")
    public ResponseEntity<Page<StudentResponseDTO>> searchByOptionalParameters(
            @RequestParam(required = false)String name,
            @RequestParam(required = false)Integer rollNo,
            @RequestParam(required = false)Integer age,
            @RequestParam(required = false)Integer minAge,
            @RequestParam(required = false)Integer maxAge,
            Pageable pageable){
         Page<StudentResponseDTO> students = studentServices.searchByOptionalParameters(name, rollNo, age, minAge, maxAge, pageable);
         return new ResponseEntity<>(students, HttpStatus.OK);
    }

    //Update
    @PutMapping("/update/{id}")
    public ResponseEntity<StudentUpdateDTO> updateStudent(@PathVariable Long id, @Valid @RequestBody StudentRequestDTO student){
         return new ResponseEntity<>(studentServices.updateStudent(id,student), HttpStatus.OK);
    }

    //Patch
    @PatchMapping("/updateOne/{id}")
    public ResponseEntity<StudentUpdateDTO> updateStudentOne(@PathVariable Long id, @Valid  @RequestBody StudentUpdateDTO update){
         return new ResponseEntity<>(studentServices.updateStudentOne(id, update), HttpStatus.OK);
    }

    //Delete
    @DeleteMapping("/delete")
    public ResponseEntity<Student> deleteStudentById(@RequestParam Long id){
         return new ResponseEntity<>(studentServices.deleteStudentById(id), HttpStatus.OK);
    }
}
