package com.applytrack.applytrack;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.List;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {

    private final InternshipRepository repository;

    public HomeController(InternshipRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("total", repository.count());
        model.addAttribute("interviews", repository.countByStatus("Interview"));
        model.addAttribute("selected", repository.countByStatus("Selected"));
        model.addAttribute("rejected", repository.countByStatus("Rejected"));
        return "home";
    }

    @GetMapping("/add")
    public String addForm() {
        return "add";
    }

    @PostMapping("/add")
    public String save(Internship internship) {
        repository.save(internship);
        return "redirect:/list";
    }

    @GetMapping("/list")
    public String list(@RequestParam(required = false) String search,
                       @RequestParam(required = false) String status,
                       Model model) {

        String keyword = (search == null) ? "" : search.toLowerCase().trim();

        List<Internship> result = repository.findAll().stream()
                .filter(i -> keyword.isEmpty()
                        || (i.getCompany() != null && i.getCompany().toLowerCase().contains(keyword))
                        || (i.getRole() != null && i.getRole().toLowerCase().contains(keyword)))
                .filter(i -> status == null || status.isEmpty() || i.getStatus().equals(status))
                .toList();

        model.addAttribute("internships", result);
        model.addAttribute("search", search);
        model.addAttribute("status", status);
        return "list";
    }
    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        repository.deleteById(id);
        return "redirect:/list";
    }
    @PostMapping("/status/{id}")
    public String updateStatus(@PathVariable Long id, @RequestParam String status) {
        Internship internship = repository.findById(id).orElseThrow();
        internship.setStatus(status);
        repository.save(internship);
        return "redirect:/list";
    }
}