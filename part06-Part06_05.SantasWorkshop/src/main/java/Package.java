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

public class Package {
    
    private ArrayList<Gift> gifts;
    
    public Package() {
        this.gifts = new ArrayList<>();//initalizes list for Package
    }
    
    public void addGift(Gift gift) {
        this.gifts.add(gift);//proper syntax for adding to list.
    }
    
    public int totalWeight() {
        int tot = 0;
        for (Gift items : gifts) {
            int weight = items.getWeight();
            tot += weight;
        }
        return tot;
    }
}
