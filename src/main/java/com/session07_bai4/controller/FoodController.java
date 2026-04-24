package com.session07_bai4.controller;

import com.session07_bai4.model.Food;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;

@Controller
@RequestMapping("/foods")
public class FoodController {

    private static final Path UPLOAD_DIR = Path.of("C:/RikkeiFood_Temp/");
    private static final long MAX_UPLOAD_SIZE = 2L * 1024L * 1024L;
    private static final List<String> CATEGORIES = List.of("Khai vi", "Mon chinh", "Do uong", "Trang mieng");
    private static final List<Food> FOODS = new ArrayList<>();

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        fillCommonData(model);
        return "food-form";
    }

    @PostMapping
    public String createFood(
            @RequestParam("name") String name,
            @RequestParam("category") String category,
            @RequestParam("price") BigDecimal price,
            @RequestParam(value = "description", required = false) String description,
            @RequestParam("image") MultipartFile file,
            Model model,
            RedirectAttributes redirectAttributes
    ) throws IOException {
        List<String> errors = validateInput(name, category, price, file);
        if (!errors.isEmpty()) {
            model.addAttribute("errors", errors);
            model.addAttribute("name", name);
            model.addAttribute("category", category);
            model.addAttribute("price", price);
            model.addAttribute("description", description);
            fillCommonData(model);
            return "food-form";
        }

        Files.createDirectories(UPLOAD_DIR);
        String storedFileName = buildUniqueStoredFileName(file.getOriginalFilename());
        Path destination = UPLOAD_DIR.resolve(storedFileName);
        file.transferTo(destination.toFile());

        Food food = new Food(
                (long) (FOODS.size() + 1),
                name.trim(),
                category,
                price,
                description,
                storedFileName,
                destination.toAbsolutePath().toString()
        );
        FOODS.add(food);

        System.out.println("Da them mon moi: " + food);
        System.out.println("Tong so mon hien tai: " + FOODS.size());

        redirectAttributes.addFlashAttribute("successMessage", "Them mon an thanh cong!");
        return "redirect:/foods/detail?id=" + food.getId();
    }

    @GetMapping("/detail")
    public String showFoodDetail(@RequestParam("id") Long id, Model model, RedirectAttributes redirectAttributes) {
        Food food = findFoodById(id);
        if (food == null) {
            redirectAttributes.addFlashAttribute("errors", List.of("Khong tim thay mon an voi id = " + id));
            return "redirect:/foods/new";
        }

        model.addAttribute("food", food);
        return "food-detail";
    }

    @GetMapping({"", "/"})
    public String redirectToCreateForm() {
        return "redirect:/foods/new";
    }

    private List<String> validateInput(String name, String category, BigDecimal price, MultipartFile file) {
        List<String> errors = new ArrayList<>();

        if (name == null || name.isBlank()) {
            errors.add("Ten mon an khong duoc de trong.");
        }

        if (!CATEGORIES.contains(category)) {
            errors.add("Danh muc khong hop le.");
        }

        if (price == null || price.compareTo(BigDecimal.ZERO) < 0) {
            errors.add("Gia tien phai lon hon hoac bang 0.");
        }

        if (file == null || file.isEmpty()) {
            errors.add("Ban phai dinh kem anh mon an.");
            return errors;
        }

        if (file.getSize() > MAX_UPLOAD_SIZE) {
            errors.add("Kich thuoc file khong duoc vuot qua 2MB.");
        }

        String originalName = StringUtils.cleanPath(Objects.requireNonNullElse(file.getOriginalFilename(), ""));
        String lowerName = originalName.toLowerCase(Locale.ROOT);
        boolean extensionValid = lowerName.endsWith(".jpg") || lowerName.endsWith(".jpeg") || lowerName.endsWith(".png");
        if (!extensionValid) {
            errors.add("Anh chi chap nhan dinh dang .jpg, .jpeg, .png.");
        }

        String contentType = file.getContentType();
        if (contentType == null || !contentType.toLowerCase(Locale.ROOT).startsWith("image/")) {
            errors.add("File tai len phai thuoc nhom image/*.");
        }

        return errors;
    }

    private String buildUniqueStoredFileName(String originalFileName) {
        String cleanName = StringUtils.cleanPath(Objects.requireNonNullElse(originalFileName, "unknown.png"));
        String safeName = cleanName.replaceAll("[^a-zA-Z0-9._-]", "_");

        String candidate = System.currentTimeMillis() + "_" + safeName;
        Path candidatePath = UPLOAD_DIR.resolve(candidate);
        while (Files.exists(candidatePath)) {
            candidate = System.currentTimeMillis() + "_" + UUID.randomUUID() + "_" + safeName;
            candidatePath = UPLOAD_DIR.resolve(candidate);
        }
        return candidate;
    }

    private Food findFoodById(Long id) {
        for (Food food : FOODS) {
            if (food.getId().equals(id)) {
                return food;
            }
        }
        return null;
    }

    private void fillCommonData(Model model) {
        model.addAttribute("categories", CATEGORIES);
        model.addAttribute("foods", FOODS);
        model.addAttribute("totalFoods", FOODS.size());
    }
}
