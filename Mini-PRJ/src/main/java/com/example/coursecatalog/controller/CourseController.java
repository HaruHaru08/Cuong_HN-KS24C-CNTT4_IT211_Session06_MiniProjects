package com.example.coursecatalog.controller;

import com.example.coursecatalog.dto.CourseRequestDTO;
import com.example.coursecatalog.dto.CourseResponseDTO;
import com.example.coursecatalog.service.CourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    // GET: http://localhost:8080/api/courses?page=0&size=10&sort=name,asc
    @GetMapping
    public ResponseEntity<Page<CourseResponseDTO>> getAllCourses(Pageable pageable) {
        return ResponseEntity.ok(courseService.getAllCourses(pageable));
    }

    // GET: http://localhost:8080/api/courses/{id}
    @GetMapping("/{id}")
    public ResponseEntity<CourseResponseDTO> getCourseById(@PathVariable Long id) {
        return ResponseEntity.ok(courseService.getCourseById(id));
    }

    // POST: http://localhost:8080/api/courses
    // Body: { "name": "...", "description": "...", "price": 0.0 }
    @PostMapping
    public ResponseEntity<CourseResponseDTO> createCourse(@Valid @RequestBody CourseRequestDTO courseRequestDTO) {
        return new ResponseEntity<>(courseService.createCourse(courseRequestDTO), HttpStatus.CREATED);
    }

    // PUT: http://localhost:8080/api/courses/{id}
    @PutMapping("/{id}")
    public ResponseEntity<CourseResponseDTO> updateCourse(@PathVariable Long id, @Valid @RequestBody CourseRequestDTO courseRequestDTO) {
        return ResponseEntity.ok(courseService.updateCourse(id, courseRequestDTO));
    }

    // PATCH: http://localhost:8080/api/courses/{id}
    @PatchMapping("/{id}")
    public ResponseEntity<CourseResponseDTO> patchCourse(@PathVariable Long id, @RequestBody CourseRequestDTO courseRequestDTO) {
        return ResponseEntity.ok(courseService.patchCourse(id, courseRequestDTO));
    }

    // DELETE: http://localhost:8080/api/courses/{id}
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCourse(@PathVariable Long id) {
        courseService.deleteCourse(id);
    }

    // POST: http://localhost:8080/api/courses/{id}/image
    // Multipart Form Data (key: file)
    @PostMapping("/{id}/image")
    public ResponseEntity<CourseResponseDTO> uploadImage(@PathVariable Long id, @RequestParam("file") MultipartFile file) {
        return ResponseEntity.ok(courseService.uploadImage(id, file));
    }

    // DELETE: http://localhost:8080/api/courses/{id}/image
    @DeleteMapping("/{id}/image")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteImage(@PathVariable Long id) {
        courseService.deleteImage(id);
    }
}
