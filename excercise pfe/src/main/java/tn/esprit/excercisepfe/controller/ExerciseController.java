package tn.esprit.excercisepfe.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import tn.esprit.excercisepfe.entity.Exercise;
import tn.esprit.excercisepfe.repository.ExerciseRepository;
import tn.esprit.excercisepfe.service.ExerciseService;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/exercises")
public class ExerciseController {

    @Autowired
    private ExerciseService exerciseService;
    @Autowired
    private ExerciseRepository exerciceRepository;

    @GetMapping
    public List<Exercise> getAllExercises() {
        return exerciseService.getAllExercises();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Exercise> getExerciseById(@PathVariable Long id) {
        return exerciseService.getExerciseById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Exercise> createExercise(
            @RequestPart("exercise") Exercise exercise,
            @RequestPart(value = "file", required = false) MultipartFile file) throws IOException {

        Exercise created = exerciseService.createExercise(exercise, file);
        return ResponseEntity.ok(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Exercise> updateExercise(
            @PathVariable Long id,
            @RequestPart("exercise") Exercise exercise,
            @RequestPart(value = "file", required = false) MultipartFile file) throws IOException {

        Exercise updated = exerciseService.updateExercise(id, exercise, file);
        if (updated != null) {
            return ResponseEntity.ok(updated);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteExercise(@PathVariable Long id) {
        exerciseService.deleteExercise(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/Getimage")
    public ResponseEntity<byte[]> getExerciseImage(@PathVariable Long id) {
        return exerciseService.getExerciseById(id)
                .map(exercise -> ResponseEntity.ok()
                        .header("Content-Type", "image/jpeg") // or "image/png"
                        .body(exercise.getImageData()))
                .orElse(ResponseEntity.notFound().build());
    }


}

