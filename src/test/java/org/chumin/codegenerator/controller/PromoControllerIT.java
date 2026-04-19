package org.chumin.codegenerator.controller;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Интеграционные тесты {@link PromoController} на полном приложении.
 * <p>
 * Поднимается полноценный Spring Boot контекст (реальный {@code PromoService},
 * Thymeleaf и все конфиги), а взаимодействие происходит через {@link MockMvc}.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
class PromoControllerIT {

    @Autowired
    private MockMvc mvc;

    @Test
    @DisplayName("GET / — отдаёт view 'index' и пустой code в модели")
    void index_returnsIndexWithEmptyCode() throws Exception {
        mvc.perform(get("/"))
           .andExpect(status().isOk())
           .andExpect(view().name("index"))
           .andExpect(model().attribute("code", equalTo("")));
    }

    @Test
    @DisplayName("POST /generate — генерит реальный код формата [0-9A-Z]{8} и возвращает view 'index'")
    void generate_returnsIndexWithRealGeneratedCode() throws Exception {
        mvc.perform(post("/generate"))
           .andExpect(status().isOk())
           .andExpect(view().name("index"))
           // в модели должен лежать код из 8 символов base36 upper-case
           .andExpect(model().attribute("code", allOf(
                   notNullValue(),
                   matchesPattern("[0-9A-Z]{8}")
           )))
           // и сам HTML содержит этот код (проверяем, что шаблон отрендерился)
           .andExpect(content().string(containsString("class=\"code\"")));
    }
}
