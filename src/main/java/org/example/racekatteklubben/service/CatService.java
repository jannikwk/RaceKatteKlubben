package org.example.racekatteklubben.service;

import org.example.racekatteklubben.models.interfaces.ICatRepository;
import org.example.racekatteklubben.models.Cat;
import org.example.racekatteklubben.models.enums.Gender;
import org.example.racekatteklubben.models.enums.Race;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.Period;
import java.util.List;

@Service
public class CatService {
    private final ICatRepository catRepository;
    private final String uploadPlace = "upload/images/";

    public CatService(ICatRepository catRepository) {
        this.catRepository = catRepository;
    }

    public int addCat(String imageUrl, String catName, Race race, LocalDate birthDate, Gender gender, int memberId, MultipartFile file)throws IOException {
        validateCat(catName, race, birthDate, gender);

        String fileName = null;
        if (file != null && !file.isEmpty()) {
            fileName = file.getOriginalFilename();
            Path path = Paths.get(uploadPlace + fileName);
            Files.createDirectories(path.getParent());
            Files.write(path, file.getBytes());
        }

        Cat cat = new Cat(imageUrl, catName, race, birthDate, gender, memberId);

        if (fileName != null) {
            cat.setImages(fileName);
        }

        return catRepository.createCat(cat);
    }

    public List<Cat> findCatsByMemberId(int memberId) {
        if (memberId <= 0) {
            throw new IllegalArgumentException("Invalid memberId");
        }

        return catRepository.findAllCatsByMemberId(memberId);
    }

    public Cat findCatById(int catId) {
        if (catId <= 0) {
            throw new IllegalArgumentException("Invalid catId");
        }

        return catRepository.findCatById(catId).orElseThrow(() ->
                new IllegalArgumentException("Kat med id " + catId + " blev ikke fundet"));
    }

    public void updateCat(int id, String imageUrl, String catName, Race race, LocalDate birthDate, Gender gender, int memberId) {
        Cat existingCat = findCatById(id);

        if (existingCat == null) {
            throw new IllegalArgumentException("Cat with id " + id + " does not exist");
        }

        validateCat(catName, race, birthDate, gender);

        Cat cat = new Cat(id, imageUrl, catName, race, birthDate, gender, memberId);
        catRepository.updateCat(cat);
    }

    public List<Cat> seachForCat(String keyword) {
        return catRepository.searchForCat( keyword);
    }



    public void removeCat(int catId) throws IOException {
        Cat cat = findCatById(catId);

        if (cat.getImages() != null && !cat.getImages().isBlank()) {
            Path path = Paths.get(uploadPlace + cat.getImages());
            Files.deleteIfExists(path);
        }

        catRepository.deleteCat(catId);
    }

    public void removeCatByMemberId(int memberId) {catRepository.deleteCatByMemberId(memberId);}



    private void validateCat(String catName, Race race, LocalDate birthDate, Gender gender) {
        if (catName == null || catName.isEmpty()) {
            throw new IllegalArgumentException("Du skal give en kat et navn");
        }

        if (race == null) {
            throw new IllegalArgumentException("Du skal vælge en race");
        }

        if (birthDate != null) {
            if (birthDate.isAfter(LocalDate.now())) {
                throw new IllegalArgumentException("Fødselsdatoen kan ikke være i fremtiden");
            }

            int age = Period.between(birthDate, LocalDate.now()).getYears();

            if ( age < 0 || age > 18 ) {
                throw new IllegalArgumentException("Du skal angive en alder mellem 0 og 18");
            }
        }
        if (birthDate == null) {
            throw new IllegalArgumentException("Du skal angive en fødselsdato");
        }

        if (gender == null) {
            throw new IllegalArgumentException("Du skal angive et køn");
        }
    }
}
