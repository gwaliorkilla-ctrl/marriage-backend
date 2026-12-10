package com.nic.service;

import com.nic.model.MVillage;
import com.nic.repository.VillageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VillageService {

    @Autowired
    private VillageRepository villageRepository;

    public List<MVillage> getAllVillages() {
        return villageRepository.findAll();
    }

    public Optional<MVillage> getVillageById(Integer villageCode) {
        return villageRepository.findById(villageCode);
    }

    public List<MVillage> getVillagesByTehsil(Integer tehsilCode) {
        return villageRepository.findByTehsilCode(tehsilCode);
    }

    public MVillage saveVillage(MVillage village) {
        return villageRepository.save(village);
    }

    public MVillage updateVillage(Integer villageCode, MVillage villageDetails) {
        MVillage village = villageRepository.findById(villageCode)
                .orElseThrow(() -> new RuntimeException("Village not found with code: " + villageCode));

        village.setStateCode(villageDetails.getStateCode());
        village.setDistrictCode(villageDetails.getDistrictCode());
        village.setTehsilCode(villageDetails.getTehsilCode());
        village.setVillageName(villageDetails.getVillageName());

        return villageRepository.save(village);
    }

    public void deleteVillage(Integer villageCode) {
        villageRepository.deleteById(villageCode);
    }
}