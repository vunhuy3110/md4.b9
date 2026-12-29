package com.example.session09.service;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.example.session09.exception.CustomException;
import com.example.session09.exception.DuplicateException;
import com.example.session09.exception.ResourceNotFoundException;
import com.example.session09.model.dto.EmployeeCreateDTO;
import com.example.session09.model.entity.Department;
import com.example.session09.model.entity.Employee;
import com.example.session09.repository.DepartmentRepository;
import com.example.session09.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Arrays;
import java.util.Map;

@Service
public class EmployeeService {
    @Autowired
    private EmployeeRepository employeeRepository;
    @Autowired
    private DepartmentRepository departmentRepository;
    @Autowired
    private Cloudinary cloudinary ;

    public ResponseEntity<Employee> add(EmployeeCreateDTO employeeCreateDTO) {
        Department department = departmentRepository.findById(employeeCreateDTO.getDepartmentId()).orElse(null);
        if (department == null) {
            throw new ResourceNotFoundException("Phòng ban không tồn tại");
        }
        Employee emailExist =  employeeRepository.findByEmail(employeeCreateDTO.getEmail()).orElse(null);
        if (emailExist != null) {
            throw new DuplicateException("Email đã được sử dụng");
        }
        Employee employee = new Employee();
        employee.setDepartment(department);
        employee.setEmail(employeeCreateDTO.getEmail());
        employee.setPhone(employeeCreateDTO.getPhone());
        employee.setSalary(employeeCreateDTO.getSalary());
        employee.setFullName(employeeCreateDTO.getFullName());
        return new ResponseEntity<>(employeeRepository.save(employee), HttpStatus.OK);
    }

    public Employee updateAvatar(long id , MultipartFile multipartFile){
        Employee employee = employeeRepository.findById(id).orElse(null);
        if(employee == null){
            throw new ResourceNotFoundException("Không tìm thấy nhân viên");
        }
        if (multipartFile == null) {
            throw new CustomException("File aảnh không để trống");
        }
        // Tính kích thước của file ảnh gửi lên (tính theo MB)
        long sizeFile = multipartFile.getSize() / (1024*1024);
        // Kiểm tra xem kích thước file có lớn hơn 2MB ko ?
        if (sizeFile > 2 ){
            throw new CustomException("Kích thước file lớn hơn 2MB");
        }
        // Kiểm tra xem file gửi lên có phải là file ảnh hay ko ?
        String[] validContentTypes = {"image/jpeg", "image/png", "image/jpg"};
        boolean isValidImage = Arrays.stream(validContentTypes)
                .anyMatch(type -> type.equals(multipartFile.getContentType()));

        if(!isValidImage){
            throw new CustomException("Yêu cầu chỉ upload file ảnh");
        }
        try {
            Map<String,Object> upload = cloudinary.uploader().upload(multipartFile.getBytes(), ObjectUtils.emptyMap());
            employee.setAvatarUrl(upload.get("secure_url").toString());
            return   employeeRepository.save(employee);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
