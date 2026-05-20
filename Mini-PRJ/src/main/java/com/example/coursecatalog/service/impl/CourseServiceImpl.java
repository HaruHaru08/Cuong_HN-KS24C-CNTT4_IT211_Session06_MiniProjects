package com.example.coursecatalog.service.impl;

import com.example.coursecatalog.dto.CourseRequestDTO;
import com.example.coursecatalog.dto.CourseResponseDTO;
import com.example.coursecatalog.entity.Course;
import com.example.coursecatalog.exception.ResourceNotFoundException;
import com.example.coursecatalog.repository.CourseRepository;
import com.example.coursecatalog.service.CourseService;
import com.example.coursecatalog.service.FileStorageService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;
    private final FileStorageService fileStorageService;

    @Override
    public Page<CourseResponseDTO> getAllCourses(Pageable pageable) {
        return courseRepository.findAll(pageable).map(this::mapToDTO);
    }

    @Override
    public CourseResponseDTO getCourseById(Long id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id: " + id));
        return mapToDTO(course);
    }

    @Override
    @Transactional
    public CourseResponseDTO createCourse(CourseRequestDTO courseRequestDTO) {
        Course course = Course.builder()
                .name(courseRequestDTO.getName())
                .description(courseRequestDTO.getDescription())
                .price(courseRequestDTO.getPrice())
                .build();
        return mapToDTO(courseRepository.save(course));
    }

    @Override
    @Transactional
    public CourseResponseDTO updateCourse(Long id, CourseRequestDTO courseRequestDTO) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id: " + id));
        
        course.setName(courseRequestDTO.getName());
        course.setDescription(courseRequestDTO.getDescription());
        course.setPrice(courseRequestDTO.getPrice());
        
        return mapToDTO(courseRepository.save(course));
    }

    @Override
    @Transactional
    public CourseResponseDTO patchCourse(Long id, CourseRequestDTO courseRequestDTO) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id: " + id));

        if (courseRequestDTO.getName() != null) {
            course.setName(courseRequestDTO.getName());
        }
        if (courseRequestDTO.getDescription() != null) {
            course.setDescription(courseRequestDTO.getDescription());
        }
        if (courseRequestDTO.getPrice() != null) {
            course.setPrice(courseRequestDTO.getPrice());
        }

        return mapToDTO(courseRepository.save(course));
    }

    @Override
    @Transactional
    public void deleteCourse(Long id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id: " + id));
        
        if (course.getImageUrl() != null) {
            fileStorageService.deleteFile(course.getImageUrl());
        }
        
        courseRepository.delete(course);
    }

    @Override
    @Transactional
    public CourseResponseDTO uploadImage(Long id, MultipartFile file) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id: " + id));

        // Delete old image if exists
        if (course.getImageUrl() != null) {
            fileStorageService.deleteFile(course.getImageUrl());
        }

        String fileName = fileStorageService.storeFile(file);
        course.setImageUrl(fileName);
        
        return mapToDTO(courseRepository.save(course));
    }

    @Override
    @Transactional
    public void deleteImage(Long id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id: " + id));

        if (course.getImageUrl() != null) {
            fileStorageService.deleteFile(course.getImageUrl());
            course.setImageUrl(null);
            courseRepository.save(course);
        }
    }

    private CourseResponseDTO mapToDTO(Course course) {
        return CourseResponseDTO.builder()
                .id(course.getId())
                .name(course.getName())
                .description(course.getDescription())
                .price(course.getPrice())
                .imageUrl(course.getImageUrl())
                .build();
    }
}
