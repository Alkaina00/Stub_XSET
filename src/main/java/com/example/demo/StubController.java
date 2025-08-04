package com.example.demo;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;

@RestController
@RequestMapping("/app/v1")
public class StubController {

    @GetMapping("/getRequest")
    public ResponseEntity<?> handleGetRequest(
            @RequestParam int id,
            @RequestParam String name) {

        // Проверка условий
        if (id <= 10) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("InternalServerError: id must be greater than 10");
        }

        if (name.length() <= 5) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("InternalServerError: name length must be greater than 5");
        }

        // Задержка в зависимости от id
        try {
            if (id > 10 && id < 50) {
                TimeUnit.MILLISECONDS.sleep(1000);
            } else {
                TimeUnit.MILLISECONDS.sleep(500);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // Формирование ответа из шаблона
        Map<String, Object> person1 = new HashMap<>();
        person1.put("id", id);
        person1.put("name", name);

        Map<String, Object> response = new HashMap<>();
        response.put("Person1", person1);

        return ResponseEntity.ok(response);
    }

    @PostMapping("/postRequest")
    public ResponseEntity<?> handlePostRequest(
            @RequestBody Map<String, Object> requestBody) {

        // Проверка на пустые поля
        if (requestBody.get("name") == null || requestBody.get("name").toString().isEmpty() ||
                requestBody.get("surname") == null || requestBody.get("surname").toString().isEmpty() ||
                requestBody.get("age") == null) {

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("InternalServerError: name, surname and age must not be empty");
        }

        // Извлечение параметров
        String name = requestBody.get("name").toString();
        String surname = requestBody.get("surname").toString();
        int age;

        try {
            age = Integer.parseInt(requestBody.get("age").toString());
        } catch (NumberFormatException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("InternalServerError: age must be a number");
        }

        // Формирование ответа из шаблона
        Map<String, Object> person1 = new HashMap<>();
        person1.put("name", name);
        person1.put("surname", surname);
        person1.put("age", age);

        Map<String, Object> person2 = new HashMap<>();
        person2.put("name", surname);
        person2.put("surname", name);
        person2.put("age", age * 2);

        Map<String, Object> response = new HashMap<>();
        response.put("Person1", person1);
        response.put("Person2", person2);

        return ResponseEntity.ok(response);
    }
}
