package com.example.student.controller;

import com.example.student.dto.EnrollmentDto;
import com.example.student.service.EnrollmentService;
import lombok.RequiredArgsConstructor;
import com.example.student.service.CourseService;
import com.example.student.service.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/enrollments")
@RequiredArgsConstructor
public class EnrollmentViewController {

    private final EnrollmentService enrollmentService;
    private final CourseService courseService;
    private final StudentService studentService;

    @GetMapping("/enroll")
    public String showAddForm(Model model) {
        model.addAttribute("enrollment", new EnrollmentDto());
        model.addAttribute("students", studentService.getAll(0,Integer.MAX_VALUE));
        model.addAttribute("courses", courseService.getAll(0,Integer.MAX_VALUE));
        return "enrollments/enrollment-form";
    }

    @PostMapping("/create")
    public String createEnroll(@Valid @ModelAttribute("enrollment") EnrollmentDto enrollmentDto,
                               BindingResult result,
                               Model model) {
        if (result.hasErrors()) {
            model.addAttribute("students", studentService.getAll(0,Integer.MAX_VALUE));
            model.addAttribute("courses", courseService.getAll(0,Integer.MAX_VALUE));
            return "enrollments/enrollment-form";
        }

        try {
            enrollmentService.createEnroll(enrollmentDto);
            return "enrollments/registration-successful";
        } catch (Exception e) {
            model.addAttribute("students", studentService.getAll(0,Integer.MAX_VALUE));
            model.addAttribute("courses", courseService.getAll(0,Integer.MAX_VALUE));
            model.addAttribute("errorMessage", e.getMessage());
            return "enrollments/enrollment-form";
        }
    }

    @GetMapping("/successful")
    public String success(Model model) {
        return "enrollments/registration-successful";
    }

    @GetMapping("/list/{studentId}")
    public String showStudentEnrollments(@PathVariable Long studentId, Model model) {
        model.addAttribute("student", studentService.getById(studentId));
        model.addAttribute("enrollments", enrollmentService.getEnrollmentsByStudentId(studentId));
        return "enrollments/enrollment-list";
    }

    @GetMapping("/withdraw/{studentId}/{courseId}")
    public String withdrawFromCourse(@PathVariable Long studentId,
                                     @PathVariable Long courseId,
                                     RedirectAttributes redirectAttributes) {
        try {
            enrollmentService.withdrawFromCourse(studentId, courseId);
            redirectAttributes.addFlashAttribute("successMessage", "Successfully withdrawn from the course!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/enrollments/list/" + studentId;
    }
}
