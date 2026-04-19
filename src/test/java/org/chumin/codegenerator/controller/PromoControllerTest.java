package org.chumin.codegenerator.controller;

import org.chumin.codegenerator.service.PromoService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.equalTo;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Тесты MVC-контроллера {@link PromoController}.
 * <p>
 * Здесь мы поднимаем только web-слой через {@link WebMvcTest},
 * мокая {@link PromoService}, чтобы изолировать поведение контроллера.
 * <p>
 * Проверяем:
 * <ul>
 *     <li>GET / возвращает view "index" с пустым кодом в модели</li>
 *     <li>POST /generate вызывает сервис и кладёт код в модель</li>
 * </ul>
 */
@WebMvcTest(PromoController.class)
class PromoControllerTest {

    @Autowired
    private MockMvc mvc;

    /** Мокаем сервис, чтобы тестировать только логику контроллера */
    @MockBean
    private PromoService promoService;

    @Test
    @DisplayName("GET / должен вернуть view 'index' и пустое значение code")
    void index_shouldReturnIndexViewWithEmptyCode() throws Exception {
        mvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("index"))
                .andExpect(model().attribute("code", equalTo("")));
    }

    @Test
    @DisplayName("POST /generate должен вызвать сервис и положить код в модель")
    void generate_shouldReturnIndexViewWithGeneratedCode() throws Exception {
        // Arrange: подготавливаем моку возврат кода
        given(promoService.generateCode()).willReturn("ABC123XY");

        // Act & Assert
        mvc.perform(post("/generate"))
                .andExpect(status().isOk())
                .andExpect(view().name("index"))
                .andExpect(model().attribute("code", equalTo("ABC123XY")));
    }
}
