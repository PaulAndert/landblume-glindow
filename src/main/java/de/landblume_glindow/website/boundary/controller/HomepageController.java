package de.landblume_glindow.website.boundary.controller;

import de.landblume_glindow.website.boundary.dto.ImageDto;
import de.landblume_glindow.website.boundary.dto.TimeDto;
import de.landblume_glindow.website.boundary.dto.VacationDto;
import de.landblume_glindow.website.boundary.service.HomepageService;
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

    private final HomepageService homepageService;

    @GetMapping("/")
    public String buildHomepage(Model model) {
        model.addAttribute("categories", homepageService.loadAllCategories());
        List<TimeDto> times = homepageService.loadMatchingTimes();
        List<VacationDto> vacations = homepageService.loadMatchingVacations();
        System.out.println("Times: " + times + "\nVacations: " + vacations);
        model.addAttribute("times", times);
        model.addAttribute("vacations", vacations);
        return "home";
    }

    @GetMapping("/category/{category_id}")
    public String buildGalleryPage(@PathVariable("category_id") Long categoryId,
                                Model model){
        model.addAttribute("category", homepageService.loadCategoryById(categoryId));
        model.addAttribute("images", homepageService.loadMatchingImagesByCategoryId(categoryId));
        return "gallery";
    }

    @GetMapping("/image/{image_id}")
    public String buildImagePage(@PathVariable("image_id") Long imageId,
                              Model model){
        ImageDto imageDto = homepageService.loadImageById(imageId);
        model.addAttribute("image", imageDto);
        model.addAttribute("category", homepageService.loadCategoryById(imageDto.getCategoryId()));
        return "image";
    }

    @GetMapping("/datenschutz")
    public String datenschutz() {
        return "datenschutz";
    }
}