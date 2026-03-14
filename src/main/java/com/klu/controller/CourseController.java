package com.klu.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.klu.entity.Course;
import com.klu.service.CourseService;

@RestController
@RequestMapping("/courses")
public class CourseController {

    @Autowired
    private CourseService service;

    @PostMapping
    public ResponseEntity<?> addCourse(@RequestBody Course course) {
        Course c = service.addCourse(course);
        return new ResponseEntity<>(c, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<?> getAllCourses() {
        List<Course> list = service.getAllCourses();
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getCourseById(@PathVariable Long id) {
        Course c = service.getCourseById(id);
        if (c != null)
            return new ResponseEntity<>(c, HttpStatus.OK);
        else
            return new ResponseEntity<>("Course Not Found", HttpStatus.NOT_FOUND);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateCourse(@PathVariable Long id, @RequestBody Course course) {
        Course c = service.updateCourse(id, course);
        if (c != null)
            return new ResponseEntity<>(c, HttpStatus.OK);
        else
            return new ResponseEntity<>("Course Not Found", HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCourse(@PathVariable Long id) {
        String msg = service.deleteCourse(id);
        if (msg.equals("Course Deleted"))
            return new ResponseEntity<>(msg, HttpStatus.OK);
        else
            return new ResponseEntity<>(msg, HttpStatus.NOT_FOUND);
    }

    @GetMapping("/search/{title}")
    public ResponseEntity<?> searchCourse(@PathVariable String title) {
        List<Course> list = service.searchByTitle(title);
        return new ResponseEntity<>(list, HttpStatus.OK);
    }
}