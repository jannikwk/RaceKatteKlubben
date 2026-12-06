package org.example.racekatteklubben.models;

import org.example.racekatteklubben.models.enums.Gender;
import org.example.racekatteklubben.models.enums.Race;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;

public class Cat {
    private int id;
    private String images;
    private String catName;
    private Race race;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate birthDate;

    private Gender gender;
    private List<String> awards;
    private int ownerId;

    public Cat() {}

    public Cat(String images, String catName, Race race, LocalDate birthDate, Gender gender, int ownerId) {
        this.images = images;
        this.catName = catName;
        this.race = race;
        this.birthDate = birthDate;
        this.gender = gender;
        this.ownerId = ownerId;
    }

    public Cat(int id, String images, String catName, Race race, LocalDate birthDate, Gender gender, int ownerId) {
        this.id = id;
        this.images = images;
        this.catName = catName;
        this.race = race;
        this.birthDate = birthDate;
        this.gender = gender;
        this.ownerId = ownerId;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getImages() {
        return images;
    }

    public void setImages(String images) {
        this.images = images;
    }

    public String getCatName() {
        return catName;
    }

    public void setCatName(String catName) {
        this.catName = catName;
    }

    public Race getRace() {
        return race;
    }

    public void setRace(Race race) {
        this.race = race;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public String getAgeText() {
        if (birthDate == null) {
            return "";
        }

        Period age = calculateAge();

        String monthText = age.getMonths() == 1 ? " måned" : " måneder";
        if (age.getYears() > 0 && age.getMonths() > 0) {
            return age.getYears() + " år " + age.getMonths() + monthText;
        }

        if (age.getMonths() > 0) {
            return age.getMonths() + monthText;
        }

        return age.getDays() == 0 ? "Under 1 måned" : age.getDays() + (age.getDays() == 1 ? " dag" : " dage");
    }

    private Period calculateAge() {
        return Period.between(birthDate, LocalDate.now());
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public List<String> getAwards() {
        return awards;
    }

    public void setAwards(List<String> awards) {
        this.awards = awards;
    }

    public int getOwnerId() {
         return ownerId;
    }

    public void setOwnerId(int ownerId) {
         this.ownerId = ownerId;
    }
}
