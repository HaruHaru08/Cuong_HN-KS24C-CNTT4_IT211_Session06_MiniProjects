package com.example.coursecatalog.service;

import com.example.coursecatalog.dto.CourseRequestDTO;
import com.example.coursecatalog.dto.CourseResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.multipart.MultipartFile;

public interface CourseService {
    Page<CourseResponseDTO> getAllCourses(Pageable pageable);
    CourseResponseDTO getCourseById(Long id);
    CourseResponseDTO createCourse(CourseRequestDTO courseRequestDTO);
    CourseResponseDTO updateCourse(Long id, CourseRequestDTO courseRequestDTO);
    CourseResponseDTO patchCourse(Long id, CourseRequestDTO courseRequestDTO);
    void deleteCourse(Long id);
    CourseResponseDTO uploadImage(Long id, MultipartFile file);
    void deleteImage(Long id);
}
