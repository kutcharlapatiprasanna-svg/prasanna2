
package com.example.mapping.service;

import com.example.mapping.dto.StudentProfileRequest;
import com.example.mapping.entity.Student;
import com.example.mapping.entity.StudentProfile;
import com.example.mapping.repository.StudentProfileRepository;
import com.example.mapping.repository.StudentRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
public class StudentProfileService {
    private final StudentRepository studentRepository;
    private final StudentProfileRepository profileRepository;

    @Transactional
    public StudentProfile createProfile(StudentProfileRequest request) {
        // Step 1: Find existing student
        Student student = studentRepository.findById(request.getStudentId()).orElseThrow(() -> new RuntimeException("Student not found"));

        // Step 2: Create profile object
        StudentProfile profile = new StudentProfile();

        profile.setAddress(request.getAddress());
        profile.setPhoneNumber(request.getPhoneNumber());
        profile.setQualification(request.getQualification());

        // Step 3: Connect profile with student
        profile.setStudent(student);
        System.out.println("hello");

        // Step 4: Save profile
        return profileRepository.save(profile);
    }
}
