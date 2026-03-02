package in.bhargav.Student_Info.Service;

import in.bhargav.Student_Info.Dto.AddStudentRequestDto;
import in.bhargav.Student_Info.Dto.StudentDto;
import in.bhargav.Student_Info.Entity.Student;
import in.bhargav.Student_Info.Repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService{
    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper;
    @Override
    public List<StudentDto> getAllStudent() {
        List<Student>students= studentRepository.findAll();
        return students.stream().map(student -> modelMapper.map(student, StudentDto.class)).toList();
    }
    @Override
    public StudentDto getstudentById(Long id) {
        Student student= studentRepository.findById(id).orElseThrow(()->new IllegalArgumentException("Student not found:"+id));
        return modelMapper.map((Object) student, StudentDto.class);
    }
    @Override
    public StudentDto creatNewstudent(AddStudentRequestDto addStudentRequestDto) {
        Student newstudent=modelMapper.map(addStudentRequestDto, Student.class);
        Student student=studentRepository.save(newstudent);
        return modelMapper.map(student, StudentDto.class);
    }
    @Override
    public void deletStudentById(Long id) {
        if (!studentRepository.existsById(id)){
            throw new IllegalArgumentException("Student Does not exist by Id"+id);
        }
        studentRepository.deleteById(id);
    }
    @Override
    public StudentDto updateStudent(Long id, AddStudentRequestDto addStudentRequestDto) {
        Student student= studentRepository.findById(id).orElseThrow(()->new IllegalArgumentException("Student not found:"+id));
        modelMapper.map(addStudentRequestDto, student);

        student = studentRepository.save(student);
        return modelMapper.map(student, StudentDto.class);
    }
    @Override
    public StudentDto updatePartialStudent(Long id, Map<String, Object> updates) {
        Student student= studentRepository.findById(id).orElseThrow(()->new IllegalArgumentException("Student not found:"+id));
        updates.forEach((field, value)->{
            switch (field){
                case "name":student.setName((String) value);
                break;
                case "email":student.setEmail((String) value);
                break;
                default: throw new IllegalArgumentException("Field is not supported");
            }
        });

        Student saveStudent = studentRepository.save(student);
        return modelMapper.map(saveStudent  , StudentDto.class);
    }
}
