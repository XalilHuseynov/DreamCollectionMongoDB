package com.example.DreamCollectionManager.service;


import com.example.DreamCollectionManager.model.Dream;
import com.example.DreamCollectionManager.repository.DreamRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class DreamService {
    @Autowired
    private DreamRepository dreamRepository;

    public List<Dream> getAll(){
        return dreamRepository.findAll();
    }

    public Optional<Dream> getById(String Id){
        return dreamRepository.findById(Id);
    }

    public List<Dream> filterByDate(LocalDate localDate){
        return dreamRepository.findByDreamDateAfter(localDate);
    }

    public List<Dream> filterByPrefix(String prefix){
        return dreamRepository.findByTitleStartingWith(prefix);
    }

    public List<Dream> filterTypeAndIntensity(String type,Integer level){
        return dreamRepository.findByTypeAndIntensityGreaterThan(type,level);
    }

    public void delete(String Id){
        dreamRepository.deleteById(Id);
    }

    public Dream create(Dream dream){
        dreamRepository.save(dream);
        return dream;
    }

    public Dream update(String Id, Dream dream){
        Dream existing = dreamRepository.findById(Id).orElseThrow(()->new RuntimeException("Dream not found !"));
        existing.setEmotion(dream.getEmotion());
        existing.setType(dream.getType());
        existing.setTitle(dream.getTitle());
        existing.setDreamDate(dream.getDreamDate());
        dreamRepository.save(existing);
        return existing;
    }

    }