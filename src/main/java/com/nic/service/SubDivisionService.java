package com.nic.service;

import com.nic.model.SubDivision;
import com.nic.repository.SubDivisionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class SubDivisionService {

    @Autowired
    private SubDivisionRepository subdivisionRepository;

    public List<SubDivision> getAllSubdivisions() {
        return subdivisionRepository.findAll();
    }

    public Optional<SubDivision> getSubdivisionByCode(Integer subdivisionCd) {
        return subdivisionRepository.findById(subdivisionCd);
    }

    public SubDivision saveSubdivision(SubDivision subdivision) {
        return subdivisionRepository.save(subdivision);
    }

    public SubDivision updateSubdivision(Integer subdivisionCd, SubDivision subdivisionDetails) {
        Optional<SubDivision> optionalSubdivision = subdivisionRepository.findById(subdivisionCd);
        if (optionalSubdivision.isPresent()) {
            SubDivision subdivision = optionalSubdivision.get();
            subdivision.setSubdivisionName(subdivisionDetails.getSubdivisionName());
            return subdivisionRepository.save(subdivision);
        }
        return null;
    }

    public boolean deleteSubdivision(Integer subdivisionCd) {
        if (subdivisionRepository.existsById(subdivisionCd)) {
            subdivisionRepository.deleteById(subdivisionCd);
            return true;
        }
        return false;
    }
}