package in.student.service;

import in.student.dto.StudentRequestDto;
import in.student.dto.StudentResponseDto;
import in.student.entity.Student;
import in.student.exception.DuplicateEmailException;
import in.student.repository.StudentRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@AllArgsConstructor
@Service
public class StudentService {
    private StudentRepository studentRepository;

    public StudentResponseDto createStudent(StudentRequestDto request){

        if(studentRepository.existsByEmail(request.email().trim()) ){
            throw new DuplicateEmailException("Student already exists with email: "+request.email());
        }

        Student student=new Student();
        student.setFirstName(request.firstName());
        student.setLastName(request.lastName());
        student.setEmail(request.email());
        student.setGender(request.gender());
        student.setDateOfBirth(request.dateOfBirth());
        student.setAddress(request.address());
        student.setPhone(request.phone());


        Student savedStudent=studentRepository.save(student);

        return mapToResponse(savedStudent);



    }

    private StudentResponseDto mapToResponse(Student savedStudent){
        return new StudentResponseDto(
                savedStudent.getId(),
                savedStudent.getFirstName(),
                savedStudent.getLastName(),
                savedStudent.getEmail(),
                savedStudent.getPhone(),
                savedStudent.getGender(),
                savedStudent.getDateOfBirth(),
                savedStudent.getAddress(),
                savedStudent.getCreatedAt(),
                savedStudent.getUpdatedAt()
        );
    }

    public List<StudentResponseDto> getAllStudent(int page,int size){
        Page<Student>pageResponse =studentRepository.findAll(PageRequest.of(page,size));
        List<StudentResponseDto>response=new ArrayList<StudentResponseDto>();
        for(Student student:pageResponse.getContent()){
            response.add(mapToResponse(student));
        }
        return response;
    }


    public StudentResponseDto getStudentById(Long id) {
        Optional<Student>studentRes=studentRepository.findById(id);
        return mapToResponse(studentRes.get());
    }

    public StudentResponseDto updateStudentById(Long id,StudentRequestDto studentRequestDto) {
       Optional<Student>studentRes=studentRepository.findById(id);
       if(studentRes.isPresent()){
         Student existStudent=studentRes.get();
         existStudent.set

       }
    }
}
