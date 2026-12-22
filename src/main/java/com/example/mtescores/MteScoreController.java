package com.example.mtescores;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

@Controller
@RequestMapping("/scores")
public class MteScoreController {

    private final MteScoreService service;

    public MteScoreController(MteScoreService service) {
        this.service = service;
    }

    // ✅ subjects list
    private List<String[]> getSubjects() {
        return Arrays.asList(
            new String[]{"IT306", "Database Management Systems"},
            new String[]{"IT303", "Fundamentals of Networking"},
            new String[]{"ITEL1", "Professional Elective for IT Majors 1"},
            new String[]{"IT301", "Research for IT"},
            new String[]{"THED04", "Social Justice"},
            new String[]{"IT204", "Software Engineering"},
            new String[]{"IT304", "Software Quality Assurance"},
            new String[]{"IT302", "Web Programming 2"}
        );
    }

    @GetMapping
    public String listScores(Model model) {
        model.addAttribute("scores", service.listAll());
        return "scores";
    }

    @GetMapping("/new")
    public String newScoreForm(Model model) {
        model.addAttribute("score", new MteScore());
        model.addAttribute("subjects", getSubjects()); // 👈 send subjects to form
        return "score_form";
    }

    @PostMapping
    public String saveScore(@ModelAttribute("score") MteScore score) {
        // ✅ auto set subjectName based on subjectCode
        getSubjects().forEach(subj -> {
            if (subj[0].equals(score.getSubjectCode())) {
                score.setSubjectName(subj[1]);
            }
        });

        // ✅ auto set exam date if new
        if (score.getExamDate() == null) {
            score.setExamDate(LocalDateTime.now());
        }

        service.save(score);
        return "redirect:/scores";
    }

    @GetMapping("/edit/{id}")
    public String editScoreForm(@PathVariable Long id, Model model) {
        MteScore score = service.get(id);
        model.addAttribute("score", score);
        model.addAttribute("subjects", getSubjects()); // 👈 send subjects again
        return "score_form";
    }

    @GetMapping("/delete/{id}")
    public String deleteScore(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/scores";
    }
}
