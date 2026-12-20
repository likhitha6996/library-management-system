package com.library.repository;

import com.library.model.Patron;

import java.util.*;

public class PatronRepository {

    private HashMap<String, Patron>  patronsById= new HashMap<>();

    public void save(Patron patron){
        Objects.requireNonNull(patron, "patron must not be null");
        patronsById.put(patron.getPatronID(),patron);
    }

    public Optional<Patron> findById(String patronId){
        if(patronsById == null || patronsById.isEmpty()){
            return Optional.empty();
        }
        return Optional.ofNullable(patronsById.get(patronId.trim()));
    }

    public boolean existsById(String patronId){
       return findById(patronId).isPresent();
        }

    public List<Patron> findAll() {
        return Collections.unmodifiableList(new ArrayList<>(patronsById.values()));
    }

    public boolean removeById(String patronId) {
        if (patronId == null || patronId.isBlank()) {
            return false;
        }
        return patronsById.remove(patronId.trim()) != null;
    }



}
