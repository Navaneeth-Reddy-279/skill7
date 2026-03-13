package com.example.demo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.Course;
import com.example.demo.service.CourseService;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService service;

    public CourseController(CourseService service){
        this.service=service;
    }

    @GetMapping
    public ResponseEntity<List<Course>> getAll(){
        return ResponseEntity.ok(service.getAllCourses());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getCourse(@PathVariable("id") int id){

        Optional<Course> course=service.getCourse(id);

        if(course.isPresent()){
            return ResponseEntity.ok(course.get());
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Course not found");
    }

    @PostMapping
    public ResponseEntity<?> addCourse(@RequestBody Course course){

        service.addCourse(course);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body("Course added successfully");
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateCourse(@PathVariable("id") int id,
                                          @RequestBody Course course){

        boolean updated=service.updateCourse(id,course);

        if(updated){
            return ResponseEntity.ok("Course updated successfully");
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Course not found");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCourse(@PathVariable("id") int id){

        boolean deleted=service.deleteCourse(id);

        if(deleted){
            return ResponseEntity.ok("Course deleted successfully");
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Course not found");
    }

    @GetMapping("/search/{title}")
    public ResponseEntity<List<Course>> search(@PathVariable("title") String title){

        return ResponseEntity.ok(service.searchByTitle(title));
    }
}