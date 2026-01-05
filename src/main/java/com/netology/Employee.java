package com.netology;

/**
 * Класс для представления информации о сотруднике
 */
public class Employee {
    public long id;
    public String firstName;
    public String lastName;
    public String country;
    public int age;

    /**
     * Пустой конструктор, необходимый для парсинга CSV файлов
     */
    public Employee() {
        // Пустой конструктор
    }

    /**
     * Конструктор с параметрами для создания объекта сотрудника
     * 
     * @param id идентификатор сотрудника
     * @param firstName имя сотрудника
     * @param lastName фамилия сотрудника
     * @param country страна
     * @param age возраст
     */
    public Employee(long id, String firstName, String lastName, String country, int age) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.country = country;
        this.age = age;
    }

    /**
     * Переопределение метода toString для красивого вывода информации о сотруднике
     * 
     * @return строковое представление объекта Employee
     */
    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", country='" + country + '\'' +
                ", age=" + age +
                '}';
    }
}

