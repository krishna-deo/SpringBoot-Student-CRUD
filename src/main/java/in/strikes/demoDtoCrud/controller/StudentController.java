package in.strikes.demoDtoCrud.controller;

import in.strikes.demoDtoCrud.dto.StudentRequestDTO;
import in.strikes.demoDtoCrud.dto.StudentResponseDTO;
import in.strikes.demoDtoCrud.dto.StudentUpdateDTO;
import in.strikes.demoDtoCrud.entity.Student;
import in.strikes.demoDtoCrud.services.StudentServies;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("api/students")
public class StudentController {

    private final StudentServies studentServies;
     public StudentController(StudentServies studentServies){
         this.studentServies = studentServies;
     }

    //create
    @PostMapping("/create")
    public ResponseEntity<StudentResponseDTO> createStudent(@Valid @RequestBody StudentRequestDTO student){
     return new ResponseEntity<>(studentServies.createStudent(student), HttpStatus.CREATED);
     }

    //GetAll
    @GetMapping("/getAll")
    public ResponseEntity<List<StudentResponseDTO>> getAllStudents(){
         return new ResponseEntity<>(studentServies.getAllStudent(), HttpStatus.OK);
    }

    //GetOne
    @GetMapping("/get")
    public ResponseEntity<StudentResponseDTO> getStudentById(@RequestParam Long id){
         return new ResponseEntity<>(studentServies.getStudentById(id), HttpStatus.OK);
    }

    //Update
    @PutMapping("/update/{id}")
    public ResponseEntity<StudentUpdateDTO> updateStudent(@PathVariable Long id, @Valid @RequestBody StudentRequestDTO student){
         return new ResponseEntity<>(studentServies.updateStudent(id,student), HttpStatus.OK);
    }

    //Patch
    @PatchMapping("/updateOne/{id}")
    public ResponseEntity<StudentUpdateDTO> updateStudentOne(@PathVariable Long id, @Valid  @RequestBody StudentUpdateDTO update){
         return new ResponseEntity<>(studentServies.updateStudentOne(id, update), HttpStatus.OK);
    }

    //Delete
    @DeleteMapping("/delete")
    public ResponseEntity<Student> deleteStudentById(@RequestParam Long id){
         return new ResponseEntity<>(studentServies.deleteStudentById(id), HttpStatus.OK);
    }
}
