package com.example.DreamCollectionManager.repository;

import com.example.DreamCollectionManager.model.Dream;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.time.LocalDate;
import java.util.List;

public interface DreamRepository extends MongoRepository<Dream,String> {
    List<Dream> findByDreamDateAfter(LocalDate localDate);
    List<Dream> findByTypeAndIntensityGreaterThan(String type,Integer level);
    List<Dream> findByTitleStartingWith(String prefix);

}
