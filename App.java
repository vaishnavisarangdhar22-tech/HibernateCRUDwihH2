package com.example.CRUDH;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.List;
import java.util.Scanner;

public class App {

    private static SessionFactory factory;

    public static void main(String[] args) {

        // Setup Hibernate SessionFactory once
        Configuration cfg = new Configuration();
        cfg.setProperty("hibernate.connection.driver_class", "org.h2.Driver");
        cfg.setProperty("hibernate.connection.url", "jdbc:h2:mem:testdb");
        cfg.setProperty("hibernate.connection.username", "sa");
        cfg.setProperty("hibernate.connection.password", "");
        cfg.setProperty("hibernate.dialect", "org.hibernate.dialect.H2Dialect");
        cfg.setProperty("hibernate.hbm2ddl.auto", "update");
        cfg.setProperty("hibernate.show_sql", "true");
        cfg.addAnnotatedClass(Employee.class);

        factory = cfg.buildSessionFactory();

        Scanner sc = new Scanner(System.in);
        App app = new App();

        while (true) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Insert Data");
            System.out.println("2. Edit Data");
            System.out.println("3. Delete Data");
            System.out.println("4. View All Data");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            // Classic switch-case (works on all Java versions)
            switch (choice) {
                case 1:
                    app.insertData(sc);
                    break;
                case 2:
                    app.editData(sc);
                    break;
                case 3:
                    app.deleteData(sc);
                    break;
                case 4:
                    app.viewData();
                    break;
                case 5:
                    factory.close();
                    sc.close();
                    System.out.println("Exiting...");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice!");
                    break;
            }
        }
    }

    // ---------------- INSERT ----------------
    public void insertData(Scanner sc) {
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter City: ");
        String city = sc.nextLine();
        System.out.print("Enter Salary: ");
        int salary = sc.nextInt();
        sc.nextLine(); // consume newline

        Employee e = new Employee(name, city, salary);
        session.save(e);
        tx.commit();
        session.close();
        System.out.println("Employee added successfully!");
    }

    // ---------------- EDIT ----------------
    public void editData(Scanner sc) {
        System.out.print("Enter Employee ID to edit: ");
        int id = sc.nextInt();
        sc.nextLine();

        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        Employee e = session.get(Employee.class, id);
        if (e != null) {
            System.out.print("Enter New Name: ");
            String name = sc.nextLine();
            System.out.print("Enter New City: ");
            String city = sc.nextLine();
            System.out.print("Enter New Salary: ");
            int salary = sc.nextInt();
            sc.nextLine();

            e.setName(name);
            e.setCity(city);
            e.setSalary(salary);

            session.update(e);
            tx.commit();
            System.out.println("Employee updated successfully!");
        } else {
            System.out.println("Employee not found!");
            tx.rollback();
        }
        session.close();
    }

    // ---------------- DELETE ----------------
    public void deleteData(Scanner sc) {
        System.out.print("Enter Employee ID to delete: ");
        int id = sc.nextInt();
        sc.nextLine();

        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        Employee e = session.get(Employee.class, id);
        if (e != null) {
            session.delete(e);
            tx.commit();
            System.out.println("Employee deleted successfully!");
        } else {
            System.out.println("Employee not found!");
            tx.rollback();
        }
        session.close();
    }

    // ---------------- VIEW ----------------
    public void viewData() {
        Session session = factory.openSession();
        List<Employee> list = session.createQuery("from Employee", Employee.class).list();
        System.out.println("--- All Employees ---");
        for (Employee e : list) {
            System.out.println(e);
        }
        session.close();
    }
}