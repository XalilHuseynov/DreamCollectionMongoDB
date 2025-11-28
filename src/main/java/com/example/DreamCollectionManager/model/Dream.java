package com.example.DreamCollectionManager.model;


import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Document(collection = "dreams")
public class Dream {
    @Id
    private String id;

    private String title;
    private LocalDate dreamDate;
    private String type;
    private Integer intensity;
    private Emotion emotion;


    public String getId() {
        return id;
    }

    public void setId(String id) {
        id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public LocalDate getDreamDate() {
        return dreamDate;
    }

    public void setDreamDate(LocalDate dreamDate) {
        this.dreamDate = dreamDate;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Integer getIntensity() {
        return intensity;
    }

    public void setIntensity(Integer intensity) {
        this.intensity = intensity;
    }

    public Emotion getEmotion() {
        return emotion;
    }

    public void setEmotion(Emotion emotion) {
        this.emotion = emotion;
    }

    public Dream(String id, String title, LocalDate dreamDate, String type, Integer intensity, Emotion emotion) {
        id = id;
        this.title = title;
        this.dreamDate = dreamDate;
        this.type = type;
        this.intensity = intensity;
        this.emotion = emotion;
    }

    public Dream() {
    }
}
