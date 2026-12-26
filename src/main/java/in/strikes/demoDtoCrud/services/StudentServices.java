package in.strikes.demoDtoCrud.services;

import in.strikes.demoDtoCrud.dto.StudentRequestDTO;
import in.strikes.demoDtoCrud.dto.StudentResponseDTO;
import in.strikes.demoDtoCrud.dto.StudentUpdateDTO;
import in.strikes.demoDtoCrud.entity.Student;
import in.strikes.demoDtoCrud.exception.StudentNotFoundException;
import in.strikes.demoDtoCrud.repository.StudentRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentServices {

    //Constructor Mapping
   private final StudentRepository studentRepository;
   public StudentServices(StudentRepository studentRepository){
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

   //GetAllStudentWithDefaultPagination
    public Page<StudentResponseDTO> getAllStudentWithDefaultPagination(){
       Pageable pageable = PageRequest.of(0,10, Sort.by("name").ascending());
       Page<Student> students = studentRepository.findAll(pageable);
       return students.map(student -> convertResponseDTO(student));
    }

    //GetStudentWithPagination
    public Page<StudentResponseDTO> getStudentWithPagination(Pageable pageable){
       Page<Student> students =  studentRepository.findAll(pageable);
       return students.map(student-> convertResponseDTO(student));
    }


   //GetOne
   public StudentResponseDTO getStudentById(Long id){
        Student student= studentRepository.findById(id)
               .orElseThrow(()-> new StudentNotFoundException("Student not found with ID:" + id ));
       return convertResponseDTO(student);
   }

   //PutUpdate
   public StudentUpdateDTO updateStudent(Long id, StudentRequestDTO studentReq){
       Student existingStudent = studentRepository.findById(id)
               .orElseThrow(() -> new StudentNotFoundException("Student not found with ID:" + id));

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
               .orElseThrow(() -> new StudentNotFoundException("Student not found with ID:" +id));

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
               .orElseThrow(() -> new StudentNotFoundException("Student not found with ID:" +id));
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
