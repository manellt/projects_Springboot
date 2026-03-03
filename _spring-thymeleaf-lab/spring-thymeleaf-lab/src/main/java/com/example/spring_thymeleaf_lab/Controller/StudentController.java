package com.example.spring_thymeleaf_lab.Controller;

import com.example.spring_thymeleaf_lab.models.Student;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/students")
public class StudentController {

    private List<Student> students = new ArrayList<>();

    // LIST
    @GetMapping("/list")
    public String listStudents(Model model) {
        model.addAttribute("students", students);
        return "students/list";
    }

    // REGISTER FORM
    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("student", new Student());
        return "students/register";
    }

    // SAVE STUDENT
    @PostMapping("/register")
    public String registerStudent(@Valid @ModelAttribute("student") Student student,
                                  BindingResult result) {
        if (result.hasErrors()) {
            return "students/register";
        }
        students.add(student);
        return "redirect:/students/list";
    }

    // DELETE
    @GetMapping("/delete/{index}")
    public String deleteStudent(@PathVariable int index) {
        students.remove(index);
        return "redirect:/students/list";
    }

    // EDIT FORM
    @GetMapping("/edit/{index}")
    public String editForm(@PathVariable int index, Model model) {
        model.addAttribute("student", students.get(index));
        model.addAttribute("index", index);
        return "students/edit";
    }

    // UPDATE
    @PostMapping("/update/{index}")
    public String updateStudent(@PathVariable int index,
                                @Valid @ModelAttribute("student") Student student,
                                BindingResult result) {
        if (result.hasErrors()) {
            return "students/edit";
        }
        students.set(index, student);
        return "redirect:/students/list";
    }

    // SEARCH
    @GetMapping("/search")
    public String search(@RequestParam String keyword, Model model) {
        List<Student> filtered = students.stream()
                .filter(s -> s.getName().toLowerCase().contains(keyword.toLowerCase())
                        || s.getMajor().toLowerCase().contains(keyword.toLowerCase()))
                .toList();

        model.addAttribute("students", filtered);
        return "students/list";
    }

    // DASHBOARD
    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        Map<String, Long> stats = students.stream()
                .collect(Collectors.groupingBy(Student::getMajor, Collectors.counting()));

        model.addAttribute("stats", stats);
        return "students/dashboard";
    }
}