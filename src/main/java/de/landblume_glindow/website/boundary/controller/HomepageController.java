package de.landblumeglindow.website.boundary.controller;

import de.landblumeglindow.website.store.entity.ImageEntity;
import de.landblumeglindow.website.store.entity.TimeEntity;
import de.landblumeglindow.website.store.entity.VacationEntity;
import de.landblumeglindow.website.boundary.service.CategoryService;
import de.landblumeglindow.website.boundary.service.ImageService;
import de.landblumeglindow.website.boundary.service.TimeService;
import de.landblumeglindow.website.boundary.service.VacationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping
@RequiredArgsConstructor
public class HomepageController {

    private final ImageService imageService;
    private final CategoryService categoryService;
    private final TimeService timeService;
    private final VacationService vacationService;

    @GetMapping("/")
    public String doHomepage(Model model) {
        model.addAttribute("categories", categoryService.loadAll());
        List<TimeEntity> times = timeService.loadMatchingCurrentDate();
        List<VacationEntity> vacations = vacationService.loadActiveVacations();
        System.out.println("Times: " + times + "\nVacations: " + vacations);
        model.addAttribute("times", times);
        model.addAttribute("vacations", vacations);
        return "home";
    }

    @GetMapping("/cat/{id}")
    public String chooseGallery(@PathVariable("id") Long id,
                                Model model){
        model.addAttribute("category", categoryService.loadById(id));
        model.addAttribute("images", imageService.loadAllByCategoryId(id));
        return "gallery";
    }

    @GetMapping("/img/{id}")
    public String chooseImage(@PathVariable("id") Long id,
                              Model model){
        ImageEntity img = imageService.loadbyId(id);
        model.addAttribute("image", img);
        model.addAttribute("category", categoryService.loadById(img.getCategoryId()));
        return "image";
    }

}