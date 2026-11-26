package week5.ingredient;

import java.util.Scanner;
public class Main {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("How many ingredients? ");
        int N = sc.nextInt();
        Ingredient [] ingredients= new Ingredient[N];
        for (int i = 0; i<N; i++){
            System.out.println("Enter name "+(i+1)+":");
            String name = sc.next();

            System.out.println("Enter measurement unit "+(i+1)+":");
            String meaUnit = sc.next();

            ingredients[i] = new Ingredient(name, meaUnit);
        }
        displayIngredients (ingredients);
        sc.close();

    }
    public static void displayIngredients (Ingredient [] ingredients ){
        for (int i = 0 ; i < ingredients.length; i++){
            System.out.println("Ingredient " + (i+1));
            System.out.println("Name: "+ ingredients[i].getName());
            System.out.println("Measurement Unit: " + ingredients[i].getMeasurementUnit());
        }
    }
}
