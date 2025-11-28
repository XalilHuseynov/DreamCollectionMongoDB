package com.example.DreamCollectionManager.controller;

import com.example.DreamCollectionManager.model.Dream;
import com.example.DreamCollectionManager.service.DreamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/dreams")
public class DreamController {

    @Autowired
    private DreamService dreamService;

    @GetMapping()
    public ResponseEntity<List<Dream>> getAll(){
        return ResponseEntity.ok(dreamService.getAll());
    }

    @GetMapping("/{Id}")
    public ResponseEntity<Optional<Dream>> getById(@PathVariable String Id){
        return ResponseEntity.ok(dreamService.getById(Id));
    }

    @GetMapping("/date")
    public ResponseEntity<List<Dream>> filterDate(
            @RequestParam(name = "localDate")LocalDate localDate
            ){
        return ResponseEntity.ok(dreamService.filterByDate(localDate));
    }

    @GetMapping("/prefix")
    public ResponseEntity<List<Dream>> filterPrefix(@RequestParam (name = "prefix") String prefix){
        return ResponseEntity.ok(dreamService.filterByPrefix(prefix));
    }

    @GetMapping("/type")
    public ResponseEntity<List<Dream>> filterTypeAndIntensity(@RequestParam (name = "type") String type,@RequestParam(name = "intensity") Integer intensity){
        return ResponseEntity.ok(dreamService.filterTypeAndIntensity(type,intensity));
    }


    @DeleteMapping("/{Id}")
    public ResponseEntity<Void> delete(@PathVariable String Id){
        dreamService.delete(Id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{Id}")
    public ResponseEntity<Dream> update(@PathVariable String Id,@RequestBody Dream dream){
        return ResponseEntity.ok(dreamService.update(Id,dream));
    }

    @PostMapping()
    public ResponseEntity<Dream> create(@RequestBody Dream dream){
        return ResponseEntity.status(HttpStatus.CREATED).body(dreamService.create(dream));
    }

}
