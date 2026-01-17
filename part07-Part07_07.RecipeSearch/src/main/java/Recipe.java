/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author 13198
 */
import java.util.ArrayList;
import java.nio.file.Paths;
import java.io.File;
import java.util.Scanner;

import java.util.*;
import java.nio.file.*;
import java.io.*;

public class Recipe {
    private List<String[]> recipes;

    public Recipe() {
        this.recipes = new ArrayList<>();
    }

    public void loadRecipes(String file) {
        try (Scanner scanner = new Scanner(Paths.get(file))) {
            while (scanner.hasNextLine()) {
                String name = scanner.nextLine();
                int time = Integer.parseInt(scanner.nextLine());
                List<String> ingredients = new ArrayList<>();

                while (scanner.hasNextLine()) {
                    String line = scanner.nextLine();
                    if (line.trim().isEmpty()) {
                        break;
                    }
                    ingredients.add(line);
                }

                String[] recipe = {name, String.valueOf(time), String.join(", ", ingredients)};
                recipes.add(recipe);
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void recipeList(String file, String command, String searchedItem) {
        if (recipes.isEmpty()) {
            loadRecipes(file);
        }

        switch (command) {
            case "list":
                for (String[] recipe : recipes) {
                    System.out.println(recipe[0] + ", cooking time: " + recipe[1]);
                }
                break;
            
            case "find name":
                for (String[] recipe : recipes) {
                    if (recipe[0].toLowerCase().contains(searchedItem.toLowerCase())) {
                        System.out.println(recipe[0] + ", cooking time: " + recipe[1]);
                    }
                }
                break;

            case "find cooking time":
                int maxTime = Integer.parseInt(searchedItem);
                for (String[] recipe : recipes) {
                    if (Integer.parseInt(recipe[1]) <= maxTime) {
                        System.out.println(recipe[0] + ", cooking time: " + recipe[1]);
                    }
                }
                break;

            case "find ingredient":
                for (String[] recipe : recipes) {
                    if (recipe[2].toLowerCase().contains(searchedItem.toLowerCase())) {
                        System.out.println(recipe[0] + ", cooking time: " + recipe[1]);
                    }
                }
                break;

            default:
                System.out.println("Unknown command.");
        }
    }
}