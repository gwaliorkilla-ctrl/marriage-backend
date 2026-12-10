package com.nic.service;

import com.nic.model.MTehsil;
import com.nic.repository.TehsilRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TehsilService {

    @Autowired
    private TehsilRepository tehsilRepository;

    public List<MTehsil> getAllTehsils() {
        return tehsilRepository.findAll();
    }

    public Optional<MTehsil> getTehsilById(Integer tehsilCode) {
        return tehsilRepository.findById(tehsilCode);
    }

    public List<MTehsil> getTehsilsByDistrict(Integer districtCode) {
        return tehsilRepository.findByDistrictCode(districtCode);
    }

    public List<MTehsil> getTehsilsByState(Integer stateCode) {
        return tehsilRepository.findByStateCode(stateCode);
    }

    public MTehsil saveTehsil(MTehsil tehsil) {
        return tehsilRepository.save(tehsil);
    }

    public MTehsil updateTehsil(Integer tehsilCode, MTehsil tehsilDetails) {
        MTehsil tehsil = tehsilRepository.findById(tehsilCode)
                .orElseThrow(() -> new RuntimeException("Tehsil not found with code: " + tehsilCode));

        tehsil.setStateCode(tehsilDetails.getStateCode());
        tehsil.setDistrictCode(tehsilDetails.getDistrictCode());
        tehsil.setTehsilName(tehsilDetails.getTehsilName());
        tehsil.setTehsilHqName(tehsilDetails.getTehsilHqName());
        tehsil.setNoofvillages(tehsilDetails.getNoofvillages());
        tehsil.setNoofpanchayats(tehsilDetails.getNoofpanchayats());

        return tehsilRepository.save(tehsil);
    }

    public void deleteTehsil(Integer tehsilCode) {
        tehsilRepository.deleteById(tehsilCode);
    }
}