package com.friendlyNeighbors.data.repositories;

import com.friendlyNeighbors.data.models.Resident;

public interface ResidentRepository {
    Resident save(Resident resident);

    void delete(String residentId);

    int count();

}
