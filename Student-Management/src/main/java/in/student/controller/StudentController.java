package in.student.controller;

import in.student.dto.StudentRequestDto;
import in.student.dto.StudentResponseDto;
import in.student.service.StudentService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/api/v1/students")
public class StudentController {
    private StudentService studentService;
    @PostMapping
    public StudentResponseDto registerStudent(@RequestBody @Valid StudentRequestDto studentRequestDto){
        return studentService.createStudent(studentRequestDto);
    }
    @GetMapping
    public List<StudentResponseDto> getAllStudent(@RequestParam int page,@RequestParam int size){
        return studentService.getAllStudent(page,size);
    }
    @GetMapping("/{id}")
    public StudentResponseDto getStudent(@PathVariable Long id){
        return studentService.getStudentById(id);
    }
    @PutMapping
    public StudentResponseDto updateStudent(@PathVariable Long id,@RequestBody StudentRequestDto studentRequestDto){
        return studentService.updateStudentById(id,studentRequestDto);
    }

}
