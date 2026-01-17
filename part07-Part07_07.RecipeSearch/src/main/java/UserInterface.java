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
import java.util.Scanner;

public class UserInterface {

    private Scanner scanner;
    private Recipe recipe;

    public UserInterface(Scanner scanner, Recipe recipe) {
        this.scanner = scanner;
        this.recipe = recipe;
    }

    public void start() {
        command();
    }

    public void command() {
        System.out.println("File to read: ");
        String file = scanner.nextLine();

        System.out.println("Commands:");
        System.out.println("list - lists the recipes");
        System.out.println("stop - stops the program");
        System.out.println("find name - searches recipes by name");
        System.out.println("find cooking time - searched recipes by cooking time");
        
        while (true) {

            String command = scanner.nextLine();
            String searchedItem = "";
            String commandL = command.toLowerCase();
            
            
            if (commandL.equals("list")) {
                recipe.recipeList(file, command, searchedItem);
               
            }

            if (commandL.equals("find name")) {
                String item = scanner.nextLine();
                recipe.recipeList(file, command, item);
              
            } 
            if (commandL.equals("find cooking time")) {
                System.out.println("Max cooking time: ");
                String val = scanner.nextLine();
                recipe.recipeList(file, command, val);
            }
            
            if (commandL.equals("find ingredient")) {
                System.out.println("Ingredient: ");
                String ingredient = scanner.nextLine();
                recipe.recipeList(file, command, ingredient);
            }

            if (command.equalsIgnoreCase("stop")) {
                break;
            } 
        }
    }
}
