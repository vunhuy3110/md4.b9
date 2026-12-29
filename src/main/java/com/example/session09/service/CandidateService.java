package com.example.session09.service;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.example.session09.model.dto.CandidateApplyDTO;
import com.example.session09.model.entity.Candidate;
import com.example.session09.repository.CandidateRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Service
public class CandidateService {
    @Autowired
    private CandidateRepository candidateRepository;
    @Autowired
    private Cloudinary cloudinary;

    @Transactional(rollbackFor = Exception.class)
    public Candidate add(CandidateApplyDTO candidateApplyDTO){
        Map<String,Object> map = null;
        try {
            map = cloudinary.uploader().upload(candidateApplyDTO.getCvUrl().getBytes(), ObjectUtils.emptyMap());

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        Candidate candidate = new Candidate();
        candidate.setCvUrl(map.get("secure_url").toString());
        candidate.setEmail(candidateApplyDTO.getEmail());
        candidate.setFullName(candidateApplyDTO.getFullName());
        return candidateRepository.save(candidate);
    }
}
