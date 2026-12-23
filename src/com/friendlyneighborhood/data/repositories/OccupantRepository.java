
package com.friendlyneighborhood.data.repositories;

import com.friendlyneighborhood.data.models.Occupant;
import java.util.ArrayList;

public class OccupantRepository {

    private final ArrayList<Occupant> occupants = new ArrayList<>();

    private static final int MAX_OCCUPANTS = 10;

    public boolean addOccupant(Occupant occupant) {

        if (getActiveOccupantCount() >= MAX_OCCUPANTS) {
            return false;
        }

        if (findById(occupant.getId()) != null) {
            return false;
        }

        if (findByUsername(occupant.getUsername()) != null) {
            return false;
        }

        occupants.add(occupant);
        return true;
    }

    public Occupant findById(int id) {

        for (Occupant occupant : occupants) {
            if (occupant.getId() == id) {
                return occupant;
            }
        }

        return null;
    }

    public Occupant findByUsername(String username) {

        for (Occupant occupant : occupants) {
            if (occupant.getUsername().equalsIgnoreCase(username)) {
                return occupant;
            }
        }

        return null;
    }

    public ArrayList<Occupant> getAllOccupants() {
        return new ArrayList<>(occupants);
    }

    public ArrayList<Occupant> getActiveOccupants() {

        ArrayList<Occupant> activeOccupants = new ArrayList<>();

        for (Occupant occupant : occupants) {
            if (occupant.isActive()) {
                activeOccupants.add(occupant);
            }
        }

        return activeOccupants;
    }

    public boolean deactivateOccupant(int id) {

        Occupant occupant = findById(id);

        if (occupant == null || !occupant.isActive()) {
            return false;
        }

        occupant.deactivate();
        return true;
    }

    public int getActiveOccupantCount() {
        return getActiveOccupants().size();
    }

}
