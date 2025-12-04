package com.example.Construction.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.Construction.model.DailyReport;
import com.example.Construction.model.Material;
import com.example.Construction.model.MaterialDelivery;
import com.example.Construction.model.MaterialUsage;
import com.example.Construction.model.Project;
import com.example.Construction.repository.DailyReportRepository;
import com.example.Construction.repository.MaterialDeliveryRepository;
import com.example.Construction.repository.MaterialRepository;
import com.example.Construction.repository.MaterialUsageRepository;
import com.example.Construction.repository.ProjectRepository;

import java.util.List;
import java.util.Optional;

@Controller
public class MainController {
	
	@Autowired
    private ProjectRepository projectRepository;
	
	@Autowired
    private MaterialRepository materialRepository;


    private final ProjectRepository projectRepo;
    private final MaterialRepository materialRepo;
    private final MaterialDeliveryRepository deliveryRepo;
    private final MaterialUsageRepository usageRepo;
    private final DailyReportRepository reportRepo;

    public MainController(ProjectRepository projectRepo,
                          MaterialRepository materialRepo,
                          MaterialDeliveryRepository deliveryRepo,
                          MaterialUsageRepository usageRepo,
                          DailyReportRepository reportRepo) {
        this.projectRepo = projectRepo;
        this.materialRepo = materialRepo;
        this.deliveryRepo = deliveryRepo;
        this.usageRepo = usageRepo;
        this.reportRepo = reportRepo;
    }

//    @GetMapping("/")
//    public String index(Model model){
//        model.addAttribute("projects", projectRepo.findAll());
//        model.addAttribute("materials", materialRepo.findAll());
//        return "index";
//    }
//    @GetMapping("/")
//    public String redirectToLogin() {
//        return "redirect:/login";
//    }
    
    @GetMapping("/")
    public String login(@RequestParam(value = "error", required = false) String error,
                        Model model) {

        if (error != null) {
            model.addAttribute("error", "Invalid username or password!");
        }

        return "login";  // login.html
    }
    
    @PostMapping("/login")
    public String doLogin(
            @RequestParam String username,
            @RequestParam String password,
            @RequestParam String role) {

        // Authenticate manually (not recommended)
        return "redirect:/index";
    }


//    @GetMapping("/index")
//    public String index() {
//        return "index";  // index.html
//    }
    
    @GetMapping("/index")
    public String index(Model model) {
    // Projects
        List<Project> projects = projectRepository.findAll();
        model.addAttribute("projects", projects);
        
     // Materials
        List<Material> materials = materialRepository.findAll();
        model.addAttribute("materials", materials);

        return "index";
    }
    
    // Projects
    @GetMapping("/projects/new")
    public String newProjectForm(Model model){
        model.addAttribute("project", new Project());
        return "project_form";
    }
    @PostMapping("/projects")
    public String createProject(Project project){
        projectRepo.save(project);
        return "redirect:/index";
    }

    // Materials
    @GetMapping("/materials/new")
    public String newMaterialForm(Model model){
        model.addAttribute("material", new Material());
        return "material_form";
    }
    @PostMapping("/materials")
    public String createMaterial(Material material){
        if(material.getQuantity()==null) material.setQuantity(0);
        materialRepo.save(material);
        return "redirect:/index";
    }

    // Delivery
    @GetMapping("/deliveries/new")
    public String newDeliveryForm(Model model){
        model.addAttribute("delivery", new MaterialDelivery());
        model.addAttribute("materials", materialRepo.findAll());
        return "delivery_form";
    }
    @PostMapping("/deliveries")
    public String createDelivery(@RequestParam Long materialId, @RequestParam Integer deliveredQuantity, @RequestParam String supplierName){
        Optional<Material> om = materialRepo.findById(materialId);
        if(om.isPresent()){
            Material m = om.get();
            m.setQuantity(m.getQuantity()==null?deliveredQuantity:m.getQuantity()+deliveredQuantity);
            materialRepo.save(m);
            MaterialDelivery d = new MaterialDelivery();
            d.setMaterial(m);
            d.setDeliveredQuantity(deliveredQuantity);
            d.setSupplierName(supplierName);
            deliveryRepo.save(d);
        }
        return "redirect:/index";
    }

    // Usage
    @GetMapping("/usage/new")
    public String newUsageForm(Model model){
        model.addAttribute("usage", new MaterialUsage());
        model.addAttribute("materials", materialRepo.findAll());
        model.addAttribute("projects", projectRepo.findAll());
        return "usage_form";
    }
    @PostMapping("/usage")
    public String createUsage(@RequestParam Long projectId, @RequestParam Long materialId, @RequestParam Integer usedQuantity, @RequestParam String usedOnDate){
        Optional<Project> op = projectRepo.findById(projectId);
        Optional<Material> om = materialRepo.findById(materialId);
        if(op.isPresent() && om.isPresent()){
            Material m = om.get();
            int newQ = (m.getQuantity()==null?0:m.getQuantity()) - (usedQuantity==null?0:usedQuantity);
            m.setQuantity(Math.max(0,newQ));
            materialRepo.save(m);
            MaterialUsage u = new MaterialUsage();
            u.setProject(op.get());
            u.setMaterial(m);
            u.setUsedQuantity(usedQuantity);
            u.setUsedOnDate(usedOnDate);
            usageRepo.save(u);
        }
        return "redirect:/index";
    }

    // Daily report
    @GetMapping("/reports/new")
    public String newReportForm(Model model){
        model.addAttribute("report", new DailyReport());
        model.addAttribute("projects", projectRepo.findAll());
        return "report_form";
    }
    @PostMapping("/reports")
    public String createReport(@RequestParam Long projectId, @RequestParam String reportDate, @RequestParam String summary){
        Optional<Project> op = projectRepo.findById(projectId);
        if(op.isPresent()){
            DailyReport r = new DailyReport();
            r.setProject(op.get());
            r.setReportDate(reportDate);
            r.setSummary(summary);
            reportRepo.save(r);
        }
        return "redirect:/index";
    }
}
