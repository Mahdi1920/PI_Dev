package tn.esprit.excercisepfe.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import tn.esprit.excercisepfe.entity.Exercise;
import tn.esprit.excercisepfe.repository.ExerciseRepository;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

@Service
public class ExerciseService {

    @Autowired
    private ExerciseRepository exerciseRepository;

    public List<Exercise> getAllExercises() {
        return exerciseRepository.findAll();
    }

    public Optional<Exercise> getExerciseById(Long id) {
        return exerciseRepository.findById(id);
    }

    public Exercise createExercise(Exercise exercise, MultipartFile file) throws IOException {
        if (file != null && !file.isEmpty()) {
            exercise.setImageData(file.getBytes());
        }
        return exerciseRepository.save(exercise);
    }

    public Exercise updateExercise(Long id, Exercise updatedData, MultipartFile file) throws IOException {
        return exerciseRepository.findById(id).map(existing -> {
            existing.setName(updatedData.getName());
            existing.setDescription(updatedData.getDescription());

            if (file != null && !file.isEmpty()) {
                try {
                    existing.setImageData(file.getBytes());
                } catch (IOException e) {
                    throw new RuntimeException("Failed to update image", e);
                }
            }

            return exerciseRepository.save(existing);
        }).orElse(null);
    }

    public void deleteExercise(Long id) {
        exerciseRepository.deleteById(id);
    }
}
