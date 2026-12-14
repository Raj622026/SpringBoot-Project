package in.raj.controller;

import in.raj.dto.*;
import in.raj.service.StudentService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/api/students")
public class StudentController {
    private StudentService studentService;

    @PostMapping
    public ResponseEntity<CreateStudentResponseDto> createStudent(@Valid @RequestBody CreateStudentRequestDto studentRequestDto){

            CreateStudentResponseDto studentResponseDto=studentService.createStudent(studentRequestDto);
            return ResponseEntity.status(HttpStatus.CREATED).body(studentResponseDto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CreateStudentResponseDto> getStudent(@PathVariable Long id){
        CreateStudentResponseDto studentResponseDto=studentService.getStudent(id);
        return ResponseEntity.ok(studentResponseDto);
    }

    @GetMapping
    public ResponseEntity<List<CreateStudentResponseDto>> getAllStudents(){
        List<CreateStudentResponseDto> responseDtoList=studentService.getAllStudents();
        return ResponseEntity.ok(responseDtoList);
    }

    @PutMapping
    public ResponseEntity<UpdateStudentResponseDto> updateStudent(@RequestParam Long id, @RequestBody UpdateStudentRequestDto updateStudentRequestDto){
        UpdateStudentResponseDto  studentResponseDto=studentService.updateStudent(id,updateStudentRequestDto);
        return ResponseEntity.
                status(HttpStatus.OK).
                body(studentResponseDto);
    }

    @DeleteMapping
    public ResponseEntity<ExceptionResponseDto> deleteStudent(@RequestParam Long id){
        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/delete-soft")
    public ResponseEntity<ExceptionResponseDto> deleteStudentSoftly(@RequestParam Long id){
        studentService.deleteStudentSoftly(id);
        return ResponseEntity.noContent().build();
    }
}
