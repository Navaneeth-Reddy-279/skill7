package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Course;

@Service
public class CourseService {

    List<Course> courses=new ArrayList<>();

    public List<Course> getAllCourses(){
        return courses;
    }

    public Optional<Course> getCourse(int id){
        return courses.stream()
                .filter(c->c.getCourseId()==id)
                .findFirst();
    }

    public void addCourse(Course c){
        courses.add(c);
    }

    public boolean updateCourse(int id,Course course){

        Optional<Course> existing=getCourse(id);

        if(existing.isPresent()){
            Course c=existing.get();
            c.setTitle(course.getTitle());
            c.setDuration(course.getDuration());
            c.setFee(course.getFee());
            return true;
        }

        return false;
    }

    public boolean deleteCourse(int id){
        return courses.removeIf(c->c.getCourseId()==id);
    }

    public List<Course> searchByTitle(String title){
        return courses.stream()
                .filter(c->c.getTitle().toLowerCase()
                .contains(title.toLowerCase()))
                .toList();
    }
}