package com.netology;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Главный класс приложения для парсинга JSON файла и преобразования в объекты Java
 */
public class Main {
    /**
     * Точка входа в приложение
     * 
     * @param args аргументы командной строки
     */
    public static void main(String[] args) {
        // Чтение JSON из файла
        String json = readString("new_data.json");
        
        // Преобразование JSON строки в список объектов Employee
        List<Employee> list = jsonToList(json);
        
        // Вывод содержимого списка в консоль
        if (list != null) {
            for (Employee employee : list) {
                System.out.println(employee);
            }
        }
    }

    /**
     * Метод для чтения JSON строки из файла
     * 
     * @param fileName имя файла для чтения
     * @return JSON строка
     */
    private static String readString(String fileName) {
        StringBuilder json = new StringBuilder();
        
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            // Чтение файла построчно
            while ((line = reader.readLine()) != null) {
                json.append(line);
            }
        } catch (IOException e) {
            System.err.println("Ошибка при чтении файла: " + e.getMessage());
            e.printStackTrace();
        }
        
        return json.toString();
    }

    /**
     * Метод для преобразования JSON строки в список объектов Employee
     * 
     * @param json JSON строка
     * @return список объектов Employee
     */
    private static List<Employee> jsonToList(String json) {
        List<Employee> employees = new ArrayList<>();
        
        try {
            // Создание парсера JSON
            JSONParser parser = new JSONParser();
            
            // Парсинг JSON строки и получение массива
            JSONArray jsonArray = (JSONArray) parser.parse(json);
            
            // Создание экземпляра Gson для преобразования JSON объектов в Java объекты
            GsonBuilder builder = new GsonBuilder();
            Gson gson = builder.create();
            
            // Проход по всем элементам массива
            for (Object obj : jsonArray) {
                JSONObject jsonObject = (JSONObject) obj;
                
                // Преобразование JSON объекта в объект Employee
                Employee employee = gson.fromJson(jsonObject.toJSONString(), Employee.class);
                employees.add(employee);
            }
        } catch (ParseException e) {
            System.err.println("Ошибка при парсинге JSON: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
        
        return employees;
    }
}

