package in.strikes.demoDtoCrud.services;

import in.strikes.demoDtoCrud.dto.StudentRequestDTO;
import in.strikes.demoDtoCrud.dto.StudentResponseDTO;
import in.strikes.demoDtoCrud.dto.StudentUpdateDTO;
import in.strikes.demoDtoCrud.entity.Student;
import in.strikes.demoDtoCrud.repository.StudentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class StudentServies {

    //Constructor Mapping
   private final StudentRepository studentRepository;
   public StudentServies(StudentRepository studentRepository){
       this.studentRepository = studentRepository;
   }

   //Create
   public StudentResponseDTO createStudent(StudentRequestDTO studentReq){
       Student student = convertToEntity(studentReq);
       Student savedStudent = studentRepository.save(student);
       return convertResponseDTO(savedStudent);
   }

   //GetAll
   public List<StudentResponseDTO> getAllStudent(){
      List<Student> students = studentRepository.findAll();
      List<StudentResponseDTO> responseList = new ArrayList<>();
      for(Student s:students){
          StudentResponseDTO responseDTO = convertResponseDTO(s);
          responseList.add(responseDTO);
      }
       return responseList;
   }

   //GetOne
   public StudentResponseDTO getStudentById(Long id){
        Student student= studentRepository.findById(id)
               .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not Found"));
       return convertResponseDTO(student);
   }

   //PutUpdate
   public StudentUpdateDTO updateStudent(Long id, StudentRequestDTO studentReq){
       Student existingStudent = studentRepository.findById(id)
               .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not Found"));

       existingStudent.setName(studentReq.getName());
       existingStudent.setEmail(studentReq.getEmail());
       existingStudent.setAge(studentReq.getAge());
       existingStudent.setRollNo(studentReq.getRollNo());

       studentRepository.save(existingStudent);
       return convertUpdatedResponseDTO(existingStudent);
   }

   //Patch Update
   public StudentUpdateDTO updateStudentOne(Long id, StudentUpdateDTO update){
       Student exisitingStudent = studentRepository.findById(id)
               .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not Found"));

       if(update.getName()!= null){
           exisitingStudent.setName(update.getName());
       }
       if(update.getEmail() != null){
           exisitingStudent.setEmail(update.getEmail());
       }
       if(update.getRollNo()!=null){
           exisitingStudent.setRollNo(update.getRollNo());
       }
       if(update.getAge()!=null){
           exisitingStudent.setAge(update.getAge());
       }

       Student updateStudent =  studentRepository.save(exisitingStudent);
       return convertUpdatedResponseDTO(updateStudent);
   }

   //Delete
   public Student deleteStudentById(Long id){
       Student existingStudent = studentRepository.findById(id)
               .orElseThrow(() -> new RuntimeException("Student not found"));
        studentRepository.deleteById(id);

        return existingStudent;
   }

   private Student convertToEntity(StudentRequestDTO dto){
       Student student = new Student();

       student.setName(dto.getName());
       student.setEmail(dto.getEmail());
       student.setRollNo(dto.getRollNo());
       student.setAge(dto.getAge());

       return student;
   }

   private StudentResponseDTO convertResponseDTO(Student student){
       StudentResponseDTO dto = new StudentResponseDTO();
       dto.setId(student.getId());
       dto.setName(student.getName());
       dto.setEmail(student.getEmail());
       dto.setAge(student.getAge());
       dto.setRollNo(student.getRollNo());
       return dto;
   }
    private StudentUpdateDTO convertUpdatedResponseDTO(Student student){
        StudentUpdateDTO dto = new StudentUpdateDTO();
        dto.setName(student.getName());
        dto.setEmail(student.getEmail());
        dto.setAge(student.getAge());
        dto.setRollNo(student.getRollNo());
        return dto;
    }
}
