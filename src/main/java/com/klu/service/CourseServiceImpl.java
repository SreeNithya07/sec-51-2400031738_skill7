package com.klu.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klu.entity.Course;
import com.klu.repository.CourseRepository;

@Service
public class CourseServiceImpl implements CourseService {

    @Autowired
    private CourseRepository repo;

    public Course addCourse(Course course) {
        return repo.save(course);
    }

    public Course updateCourse(Long id, Course course) {
        Course c = repo.findById(id).orElse(null);
        if (c != null) {
            c.setTitle(course.getTitle());
            c.setDuration(course.getDuration());
            c.setFee(course.getFee());
            return repo.save(c);
        }
        return null;
    }

    public String deleteCourse(Long id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return "Course Deleted";
        }
        return "Course Not Found";
    }

    public List<Course> getAllCourses() {
        return repo.findAll();
    }

    public Course getCourseById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public List<Course> searchByTitle(String title) {
        return repo.findByTitleContaining(title);
    }
}