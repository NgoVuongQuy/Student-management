package com.example.student.controller;

import com.example.student.dto.CourseDto;
import com.example.student.dto.EnrollmentDto;
import com.example.student.dto.StudentDto;
import com.example.student.service.CourseService;

import com.example.student.service.EnrollmentService;
import com.example.student.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.*;
import java.util.stream.Collectors;

@Controller
@RequiredArgsConstructor
public class DashboardViewController {
    private final EnrollmentService enrollmentService;
    private final CourseService courseService;
    private final StudentService studentService;

    @GetMapping("/dashboard")
    public String showDashboard(Model model) {
        Page<StudentDto> students = studentService.getAll(0, Integer.MAX_VALUE); // Find all students

        List<StudentDto> studentsWithOneCourse = new ArrayList<>(); // Find student with one course
        Map<Long, String> studentCourses = new HashMap<>(); // To store course name for each student

        for (StudentDto student : students.getContent()) {
            List<EnrollmentDto> enrollments = enrollmentService.getEnrollmentsByStudentId(student.getId());
            if (enrollments.size() == 1) {
                studentsWithOneCourse.add(student);
                CourseDto course = courseService.getById(enrollments.get(0).getCourseId());
                studentCourses.put(student.getId(), course.getName());
            }
        }

        Page<CourseDto> courses = courseService.getAll(0,Integer.MAX_VALUE);
        Map<String, Integer> courseEnrollments = new HashMap<>();
        int maxEnrollments = 0;

        for (CourseDto course : courses) {
            int count = enrollmentService.getActiveEnrollmentCountByCourseId(course.getId());
            courseEnrollments.put(course.getName(), count);

            if (count > maxEnrollments) {
                maxEnrollments = count;
            }
        }

        List<Map.Entry<String, Integer>> sortedEnrollments = new ArrayList<>(courseEnrollments.entrySet());
        sortedEnrollments.sort((a, b) -> b.getValue().compareTo(a.getValue()));
        List<Map.Entry<String, Integer>> top5Courses = sortedEnrollments.stream()
                .limit(5)
                .collect(Collectors.toList());

        Map<String, Integer> topCoursesPercentages = new LinkedHashMap<>();
        Map<String, Integer> topCoursesEnrollments = new LinkedHashMap<>();

        for (Map.Entry<String, Integer> entry : top5Courses) {
            int percentage = (int) ((entry.getValue() * 100.0) / maxEnrollments);
            topCoursesPercentages.put(entry.getKey(), percentage);
            topCoursesEnrollments.put(entry.getKey(), entry.getValue());
        }

        model.addAttribute("studentsWithOneCourse", studentsWithOneCourse);
        model.addAttribute("studentCourses", studentCourses);
        model.addAttribute("topCoursesPercentages", topCoursesPercentages);
        model.addAttribute("topCoursesEnrollments", topCoursesEnrollments);

        return "dashboard";
    }
}



