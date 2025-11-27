package com.org.repositories;

import com.org.model.Course;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface CourseRepository extends MongoRepository<Course, String> {

    List<Course> findByAssignedTeacherId(String teacherId);
}
