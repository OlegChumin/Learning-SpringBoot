package org.chumin.codegenerator;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Главный класс приложения Code Generator.
 * <p>
 * Точка входа в Spring Boot приложение, отвечающее за генерацию промокодов.
 */
@SpringBootApplication
public class CodeGeneratorApplication {

    /**
     * Точка входа в приложение.
     *
     * @param args аргументы командной строки
     */
    public static void main(String[] args) {
        SpringApplication.run(CodeGeneratorApplication.class, args);
    }
}

