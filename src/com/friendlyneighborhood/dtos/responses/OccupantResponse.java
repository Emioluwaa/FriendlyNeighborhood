
package com.friendlyneighborhood.dtos.responses;

public class OccupantResponse {

    private int id;
    private String name;
    private String username;
    private boolean active;

    public OccupantResponse(int id, String name, String username, boolean active) {
        this.id = id;
        this.name = name;
        this.username = username;
        this.active = active;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getUsername() {
        return username;
    }

    public boolean isActive() {
        return active;
    }

}
