package de.landblume_glindow.website.boundary.controller;

import de.landblume_glindow.website.boundary.dto.AdminResponseDto;
import de.landblume_glindow.website.boundary.dto.CategoryDto;
import de.landblume_glindow.website.boundary.service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {
    private final AdminService adminService;

    @GetMapping(value = "/category", produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.OK)
    public List<CategoryDto> loadCategories() {
        return adminService.loadCategories();
    }

    @PostMapping("/category")
    @ResponseStatus(HttpStatus.CREATED)
    public AdminResponseDto saveCategory(@RequestParam("name") String name) {
        return adminService.saveCategory(name);
    }

    @PostMapping(value = "/image", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    public AdminResponseDto uploadImage(
            @RequestParam("image") MultipartFile image,
            @RequestParam("categoryId") Long categoryId,
            @RequestParam("description") String description) {
        return adminService.uploadImage(image, categoryId, description);
    }

    @PostMapping(value = "/vacation/default")
    @ResponseStatus(HttpStatus.CREATED)
    public AdminResponseDto saveDefaultVacation(
            @RequestParam("from")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate from,
            @RequestParam("until")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate until) {
        return adminService.saveDefaultVacation(from, until);
    }

//    @PostMapping(value = "/vacation/custom")
//    @ResponseStatus(HttpStatus.CREATED)
//    public AdminResponseDto saveCustomVacation(
//            @RequestParam("from") String from,
//            @RequestParam("until") String until,
//            @RequestParam("title") String title,
//            @RequestParam("description") String description) {
//        return adminService.uploadImage(image, categoryId, description);
//    }
}
