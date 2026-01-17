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
import java.util.List;

public class Database {

    private List<Species> speciesList;

    public Database() {
        this.speciesList = new ArrayList<>();
    }

    public void add(String commonName, String latinName, int observations) {
        for (Species species : speciesList) {
            if (species.getCommonName().equalsIgnoreCase(commonName) || species.getLatinName().equalsIgnoreCase(latinName)) {
                System.out.println("That species has already been added.");
                return;
            }
        }
        speciesList.add(new Species(commonName, latinName, observations));
    }

    public List<Species> getAllSpecies() {
        return speciesList;
    }

    public void printSpecies() {
        speciesList.forEach(System.out::println);
    }

    public void one(String name) {
        for (Species species : speciesList) {
            if (species.getCommonName().equalsIgnoreCase(name)) {
                System.out.println(species);
            }
        }
    }
    
    public void observ(String obv) { 
       for (Species species : speciesList) {
            if (species.getCommonName().equalsIgnoreCase(obv)) {
                int add1 = species.getObservations()+1;
                species.setObservations(add1);
                
            }
        }
    }
}
