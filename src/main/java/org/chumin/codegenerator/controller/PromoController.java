package org.chumin.codegenerator.controller;

import lombok.RequiredArgsConstructor;
import org.chumin.codegenerator.service.PromoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * MVC-контроллер для генерации промокодов.
 * <p>
 * Использует {@link PromoService} для создания кода
 * и отображает результат на Thymeleaf-шаблоне index.html.
 * <p>
 * Маршруты:
 * <ul>
 *   <li><b>GET /</b> — показывает стартовую страницу с пустым полем для кода.</li>
 *   <li><b>POST /generate</b> — генерирует новый промокод и передаёт его в шаблон.</li>
 * </ul>
 */
@Controller
@RequiredArgsConstructor
public class PromoController {

    /** Сервис генерации промокодов */
    private final PromoService promoService;

    /**
     * Отображает главную страницу с пустым полем кода.
     *
     * @param model модель для передачи данных в шаблон
     * @return имя Thymeleaf-шаблона ("index")
     */
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("code", "");
        return "index";
    }

    /**
     * Генерирует новый промокод и передаёт его в шаблон.
     *
     * @param model модель для передачи данных в шаблон
     * @return имя Thymeleaf-шаблона ("index") с результатом
     */
    @PostMapping("/generate")
    public String generate(Model model) {
        String code = promoService.generateCode();
        model.addAttribute("code", code);
        return "index";
    }
}
