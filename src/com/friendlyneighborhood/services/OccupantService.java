
package com.friendlyneighborhood.services;

import com.friendlyneighborhood.data.models.Occupant;
import com.friendlyneighborhood.data.repositories.OccupantRepository;
import com.friendlyneighborhood.dtos.requests.CreateOccupantRequest;
import com.friendlyneighborhood.dtos.responses.OccupantResponse;
import com.friendlyneighborhood.exceptions.DuplicateOccupantException;
import com.friendlyneighborhood.exceptions.OccupantNotFoundException;

import java.util.ArrayList;

public class OccupantService {

    private final OccupantRepository occupantRepository;

    public OccupantService(OccupantRepository occupantRepository) {
        this.occupantRepository = occupantRepository;
    }

    public OccupantResponse createOccupant(CreateOccupantRequest request) {

        if (occupantRepository.findById(request.getId()) != null) {
            throw new DuplicateOccupantException("Occupant ID already exists.");
        }

        if (occupantRepository.findByUsername(request.getUsername()) != null) {
            throw new DuplicateOccupantException("Username already exists.");
        }

        Occupant occupant = new Occupant(
                request.getId(),
                request.getName(),
                request.getUsername(),
                request.getPassword()
        );

        if (!occupantRepository.addOccupant(occupant)) {
            throw new IllegalStateException("Maximum number of active occupants reached.");
        }

        return convertToResponse(occupant);
    }

    public OccupantResponse getOccupantById(int id) {

        Occupant occupant = occupantRepository.findById(id);

        if (occupant == null) {
            throw new OccupantNotFoundException("Occupant not found.");
        }

        return convertToResponse(occupant);
    }

    public ArrayList<OccupantResponse> getAllOccupants() {

        ArrayList<OccupantResponse> responses = new ArrayList<>();

        for (Occupant occupant : occupantRepository.getAllOccupants()) {
            responses.add(convertToResponse(occupant));
        }

        return responses;
    }

    public ArrayList<OccupantResponse> getActiveOccupants() {

        ArrayList<OccupantResponse> responses = new ArrayList<>();

        for (Occupant occupant : occupantRepository.getActiveOccupants()) {
            responses.add(convertToResponse(occupant));
        }

        return responses;
    }

    public void deactivateOccupant(int id) {

        boolean deactivated = occupantRepository.deactivateOccupant(id);

        if (!deactivated) {
            throw new OccupantNotFoundException(
                    "Occupant not found or already inactive."
            );
        }
    }

    private OccupantResponse convertToResponse(Occupant occupant) {

        return new OccupantResponse(
                occupant.getId(),
                occupant.getName(),
                occupant.getUsername(),
                occupant.isActive()
        );
    }

    public OccupantResponse login(String username, String password) {

        Occupant occupant = occupantRepository.findByUsername(username);

        if (occupant == null || !occupant.isActive()) {
            throw new OccupantNotFoundException(
                    "Invalid username or inactive account."
            );
        }

        if (!occupant.getPassword().equals(password)) {
            throw new IllegalArgumentException("Incorrect password.");
        }

        return convertToResponse(occupant);
    }
}
