package org.example;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
        BaseGen bot = new BaseGen();
        Scanner sc = new Scanner(System.in);

        System.out.println("\n🚀 Welcome to BaseGen — Spring Boot Project Generator\n");

        // === Project Configuration ===
        System.out.print("Enter Project Name: ");
        String projectName = sc.nextLine().trim();
        if (projectName.isEmpty()) projectName = "MySpringBootApp";

        System.out.print("Enter Base Package (default: org.example): ");
        String basePackage = sc.nextLine().trim();
        if (basePackage.isEmpty()) basePackage = "org.example";

        String basePath = "workspace/" + projectName;

        // === Dependency Selection ===
        System.out.println("\n✅ Select dependencies (y/n):");
        boolean includeWeb = bot.ask(sc, "Include Spring Web?");
        boolean includeJPA = bot.ask(sc, "Include Spring Data JPA?");
        boolean includeSecurity = bot.ask(sc, "Include Spring Security?");
        boolean includeLombok = bot.ask(sc, "Include Lombok?");
        boolean includeDevTools = bot.ask(sc, "Include DevTools?");
        boolean includeMySQL = bot.ask(sc, "Include MySQL Driver?");
        boolean includeH2 = bot.ask(sc, "Include H2 Database?");

        // === Build Project ===
        System.out.println("\n⚙️ Generating your Spring Boot project...");
        bot.createBaseStructure(basePath, projectName, basePackage, includeWeb, includeJPA, includeSecurity,
                includeLombok, includeDevTools, includeMySQL, includeH2);

        System.out.println("\n✅ Project created successfully at: " + basePath);
        System.out.println("➡ Open the folder in IntelliJ / VS Code, or run:");
        System.out.println("   cd " + basePath);
        System.out.println("   mvn spring-boot:run");
    }

}