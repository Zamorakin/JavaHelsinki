/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

public class Archive {

    private String name;
    private String ID;

    public Archive(String name, String ID) {
        this.name = name;
        this.ID = ID;
    }

    public String getName(String name) {
        return this.name;
    }

    public String getID(String ID) {
        return this.ID;
    }


    public boolean equals(Object compared) {
        if (this == compared) {
            return true;
        }

        if (!(compared instanceof Archive)) {
            return false;
        }

        Archive compare = (Archive) compared;
        if (this.name.equals(compare.name) && !this.ID.equals(compare.ID)) {
            return false;
        }
        if (!this.name.equals(compare.name) && this.ID.equals(compare.ID)) {
            return true;
        }
        if (this.name.equals(compare.name) && (this.ID.equals(compare.ID))) {
            return true;
        }
        return false;
    }

    @Override 
   public String toString() {
        return this.ID + ": " + this.name;
    }
}
