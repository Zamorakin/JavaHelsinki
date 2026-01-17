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

public class Species {

    private String commonName;
    private String latinName;
    private int observations;

    public Species(String commonName, String latinName, int observations) {
        this.commonName = commonName;
        this.latinName = latinName;
        this.observations = observations;
    }

    public String getCommonName() {
        return commonName;
    }

    public String getLatinName() {
        return latinName;
    }

    public int getObservations() {
        return observations;
    }

    public void setObservations(int observations) {
        this.observations = observations;
    }

    @Override
    public String toString() {
        return commonName + " (" + latinName + ") - Observations: " + observations;
    }
}
