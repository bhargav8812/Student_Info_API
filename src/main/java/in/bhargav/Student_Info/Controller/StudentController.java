package in.bhargav.Student_Info.Controller;

import in.bhargav.Student_Info.Dto.AddStudentRequestDto;
import in.bhargav.Student_Info.Dto.StudentDto;
import in.bhargav.Student_Info.Entity.Student;
import in.bhargav.Student_Info.Repository.StudentRepository;
import in.bhargav.Student_Info.Service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
public class StudentController {
    private final StudentService studentService;


    @GetMapping("/student")
    public ResponseEntity<List<StudentDto>> student(){
    return ResponseEntity.ok(studentService.getAllStudent());
    }
    @GetMapping("/student/{id}")
    public ResponseEntity<StudentDto> getstudentById(@PathVariable Long id){
        StudentDto studentDto = studentService.getstudentById(id);
        return ResponseEntity.ok(studentService.getstudentById(id));
    }
    @PostMapping("/student")
    public ResponseEntity<StudentDto>creatNewStudent(@RequestBody AddStudentRequestDto addStudentRequestDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.creatNewstudent(addStudentRequestDto));
    }
    @DeleteMapping("/student/{id}")
    public ResponseEntity<Void>deletStudentById(@PathVariable Long id){
        studentService.deletStudentById(id);
        return ResponseEntity.noContent().build();
    }
    @PutMapping("/student/{id}")
    public ResponseEntity<StudentDto>updateStudent(@PathVariable Long id, @RequestBody AddStudentRequestDto addStudentRequestDto){
        return ResponseEntity.ok(studentService.updateStudent(id,addStudentRequestDto));
    }
    @PatchMapping("/student/{id}")
    public ResponseEntity<StudentDto>updatePartialStudent(@PathVariable Long id, @RequestBody Map<String, Object> updates) {
        return ResponseEntity.ok(studentService.updatePartialStudent(id, updates));
    }
}
