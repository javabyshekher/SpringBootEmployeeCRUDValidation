package in.ashokit.controller;

import in.ashokit.entity.Employee;
import in.ashokit.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class EmployeeController {

    @Autowired
    EmployeeService service;

    @GetMapping(value = "/")
    public String returnIndex(Model model) {
        model.addAttribute("employees", service.fetchAll());
        return "index";
    }

    @GetMapping(value = "/new")
    public String newEmployee(Model model) {
        model.addAttribute("employee", new Employee());
        return "employee-form";
    }

    @PostMapping(value = "/save")
    public String saveEmployee(@Valid @ModelAttribute("employee") Employee employee, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            return "employee-form";
        }
        service.save(employee);
        return "redirect:/";
    }

    @GetMapping(value = "/edit")
    public String editEmployee(@RequestParam("empno")Integer empno, Model model) {
        model.addAttribute("employee", service.fetchById(empno));
        return "employee-edit";
    }

    @PostMapping(value = "/update")
    public String updateEmployee(@RequestParam("empno")Integer empno, @Valid @ModelAttribute("employee") Employee employee, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            return "employee-edit";
        }
        employee.setEmpno(empno);
        service.save(employee);
        return "redirect:/";
    }

    @GetMapping(value = "/delete")
    public String deleteEmployee(@RequestParam("empno")Integer empno) {
        service.delete(empno);
        return "redirect:/";
    }
}
