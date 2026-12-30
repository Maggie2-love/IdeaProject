package com.friendlyNeighbors.data.repositories;

import com.friendlyNeighbors.data.models.Resident;

import java.util.ArrayList;
import java.util.List;

public class ResidentRepositoryImpl implements ResidentRepository {
    private int count;
    private List<Resident> residents = new ArrayList<Resident>();


    @Override
    public Resident save(Resident resident) {
        count++;
        residents.add(resident);
        return resident;
    }

    @Override
    public void delete(String residentId) {

    }

    @Override
    public int count() {
        return 0;
    }
}
