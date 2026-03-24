package com.saksh.foodtracker;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/food")
public class FoodItemController {

    private final FoodItemRepository repository;
    private final AiService aiService;

    public FoodItemController(FoodItemRepository repository,
            AiService aiService) {
        this.repository = repository;
        this.aiService = aiService;
    }

    //DASHBOARD
    @GetMapping
    public String dashboard(@RequestParam(required = false) String keyword,
            HttpSession session,
            Model model) {

        Long userId = (Long) session.getAttribute("userId");

        if (userId == null)
            return "redirect:/login";

        List<FoodItem> items;

        if (keyword != null && !keyword.isBlank()) {
            items = repository
                    .findByUserIdAndNameContainingIgnoreCaseOrderByExpiryDateAsc(userId, keyword);
        } else {
            items = repository
                    .findByUserIdOrderByExpiryDateAsc(userId);
        }

        model.addAttribute("items", items);
        model.addAttribute("keyword", keyword);

        long total = items.size();
        long wasted = items.stream().filter(FoodItem::isWasted).count();
        long expired = items.stream()
                .filter(i -> i.getDaysLeft() < 0 && !i.isWasted())
                .count();

        model.addAttribute("total", total);
        model.addAttribute("wastedCount", wasted);
        model.addAttribute("expiredCount", expired);

        return "index";
    }

    //ADD FOOD + AI
    @PostMapping("/add")
    public String addFood(@RequestParam String name,
            @RequestParam String expiryDate,
            HttpSession session) {

        Long userId = (Long) session.getAttribute("userId");
        if (userId == null)
            return "redirect:/login";

        User user = new User();
        user.setId(userId);

        FoodItem item = new FoodItem();
        item.setName(name);
        item.setExpiryDate(LocalDate.parse(expiryDate));
        item.setWasted(false);
        item.setUser(user);

        //AI RISK
        item.setRisk(aiService.predictRisk(name));

        repository.save(item);

        return "redirect:/food";
    }

    //DELETE
    @GetMapping("/delete")
    public String deleteFood(@RequestParam Long id,
            HttpSession session) {

        Long userId = (Long) session.getAttribute("userId");
        if (userId == null)
            return "redirect:/login";

        repository.findById(id).ifPresent(item -> {
            if (item.getUser() != null &&
                    item.getUser().getId().equals(userId)) {

                repository.delete(item);
            }
        });

        return "redirect:/food";
    }

    // MARK WASTEddddddddddd
    @GetMapping("/waste")
    public String wasteFood(@RequestParam Long id,
            HttpSession session) {

        Long userId = (Long) session.getAttribute("userId");
        if (userId == null)
            return "redirect:/login";

        repository.findById(id).ifPresent(item -> {
            if (item.getUser() != null &&
                    item.getUser().getId().equals(userId)) {

                item.setWasted(true);
                repository.save(item);
            }
        });

        return "redirect:/food";
    }
}