package in.raj.service;

import in.raj.dto.CreateStudentRequestDto;
import in.raj.dto.CreateStudentResponseDto;
import in.raj.dto.UpdateStudentRequestDto;
import in.raj.dto.UpdateStudentResponseDto;
import in.raj.entity.Student;
import in.raj.exception.DuplicateResourceException;
import in.raj.exception.ResourceNotFoundException;
import in.raj.repository.StudentRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@AllArgsConstructor
@Service
public class StudentService {
    private StudentRepository studentRepository;


    public CreateStudentResponseDto createStudent(CreateStudentRequestDto studentRequestDto) {
        Student student=mapToEntity(studentRequestDto);
        if(emailExist(student)){
            throw new DuplicateResourceException("Student with email"+student.getEmail()+"already exist");
        }
        Student studentRes=studentRepository.save(student);
        return mapToDto(studentRes);
    }
    public CreateStudentResponseDto getStudent(Long id) {
        Student studentRes=studentRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Student with id " + id + " not found"));
        return mapToDto(studentRes);
    }

    private boolean emailExist(Student student) {
        return  studentRepository.existsByEmail(student.getEmail());
    }
    private Student mapToEntity(CreateStudentRequestDto studentReqDto) {
        Student student = new Student();

        student.setName(studentReqDto.getName());
        student.setAge(studentReqDto.getAge());
        student.setEmail(studentReqDto.getEmail());
        student.setRollNo(studentReqDto.getRollNo());
        student.setSubject(studentReqDto.getSubject());
        student.setCreatedAt(LocalDateTime.now());
        student.setUpdatedAt(LocalDateTime.now());

        student.setDeleted(false);

        return student;

    }
    private CreateStudentResponseDto mapToDto(Student student) {
        CreateStudentResponseDto responseDto = new CreateStudentResponseDto();

        responseDto.setId(student.getId());
        responseDto.setName(student.getName());
        responseDto.setAge(student.getAge());
        responseDto.setEmail(student.getEmail());
        responseDto.setRollNo(student.getRollNo());
        responseDto.setSubject(student.getSubject());
        responseDto.setMessage("Student saved successfully");
        responseDto.setCreatedAt(student.getCreatedAt());
        responseDto.setUpdatedAt(student.getUpdatedAt());

        return responseDto;

    }


    public List<CreateStudentResponseDto> getAllStudents() {
        List<Student> studentList=studentRepository.findByDeletedIsFalse();
        return studentList.stream()
                .map(this::mapToDto)
                .toList();
    }

    public UpdateStudentResponseDto updateStudent(Long id, UpdateStudentRequestDto updateStudentRequestDto) {

        Student existStudent=studentRepository.
                findByIdAndDeletedIsFalse(id).
                orElseThrow(()->new ResourceNotFoundException("Student with id " + id + " not found"));

        existStudent.setName(updateStudentRequestDto.getName());
        existStudent.setAge(updateStudentRequestDto.getAge());
        existStudent.setRollNo(updateStudentRequestDto.getRollNo());
        existStudent.setSubject(updateStudentRequestDto.getSubject());
        existStudent.setDeleted(false);
        existStudent.setUpdatedAt(LocalDateTime.now());

        Student studentRes=studentRepository.save(existStudent);
        return mapToUpdateDto(studentRes);
    }

    private UpdateStudentResponseDto mapToUpdateDto(Student student) {
        UpdateStudentResponseDto responseDto = new UpdateStudentResponseDto();

        responseDto.setId(student.getId());
        responseDto.setName(student.getName());
        responseDto.setAge(student.getAge());
        responseDto.setEmail(student.getEmail());
        responseDto.setRollNo(student.getRollNo());
        responseDto.setSubject(student.getSubject());
        responseDto.setMessage("Student updated successfully");
        responseDto.setUpdatedAt(student.getUpdatedAt());

        return responseDto;
    }

    public void deleteStudent(Long id) {
        Student studentToBeDeleted=studentRepository.findById(id).
                orElseThrow(()->new ResourceNotFoundException("Student with id " + id + " not found"));
        studentRepository.delete(studentToBeDeleted);
    }

    public void deleteStudentSoftly(Long id) {
        Student studentToBeDeleted=studentRepository.findById(id).
                orElseThrow(()->new ResourceNotFoundException("Student with id " + id + " not found"));
        studentToBeDeleted.setDeleted(true);
        studentRepository.save(studentToBeDeleted);
    }
}
