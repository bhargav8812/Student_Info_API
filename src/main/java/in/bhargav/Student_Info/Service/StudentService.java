package in.bhargav.Student_Info.Service;

import in.bhargav.Student_Info.Dto.AddStudentRequestDto;
import in.bhargav.Student_Info.Dto.StudentDto;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.Map;

public interface StudentService {
    List<StudentDto>getAllStudent();

    StudentDto getstudentById(Long id);
    StudentDto creatNewstudent(AddStudentRequestDto addStudentRequestDto);

     void deletStudentById(Long id);

     StudentDto updateStudent(Long id, AddStudentRequestDto addStudentRequestDto);
     StudentDto updatePartialStudent(Long id, Map<String, Object> updates);
}
