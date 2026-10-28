package com.nic.service;

import com.nic.model.MOfficer;
import com.nic.repository.OfficerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OfficerService {

    @Autowired
    private OfficerRepository officerRepository;

    public List<MOfficer> getAllOfficers() {
        return officerRepository.findAll();
    }

    public Optional<MOfficer> getOfficerById(String officerCode) {
        return officerRepository.findById(officerCode);
    }

    public List<MOfficer> getOfficersByDepartment(String department) {
        return officerRepository.findByDepartment(department);
    }

    public MOfficer saveOfficer(MOfficer officer) {
        return officerRepository.save(officer);
    }

    public MOfficer updateOfficer(String officerCode, MOfficer officerDetails) {
        MOfficer officer = officerRepository.findById(officerCode)
                .orElseThrow(() -> new RuntimeException("Officer not found with code: " + officerCode));

        officer.setOfficerName(officerDetails.getOfficerName());
        officer.setDesigCode(officerDetails.getDesigCode());
        officer.setCurrentYn(officerDetails.getCurrentYn());
        officer.setMdate(officerDetails.getMdate());
        officer.setMtime(officerDetails.getMtime());
        officer.setMuser(officerDetails.getMuser());
        officer.setDepartment(officerDetails.getDepartment());
        officer.setSamCentreCd(officerDetails.getSamCentreCd());
        officer.setPriority(officerDetails.getPriority());
        officer.setFromDate(officerDetails.getFromDate());
        officer.setToDate(officerDetails.getToDate());
        officer.setAppRecvd(officerDetails.getAppRecvd());
        officer.setAppDisposed(officerDetails.getAppDisposed());
        officer.setAppRejected(officerDetails.getAppRejected());
        officer.setPendingDueDateCross(officerDetails.getPendingDueDateCross());
        officer.setPendingDueDateNotCross(officerDetails.getPendingDueDateNotCross());

        return officerRepository.save(officer);
    }

    public void deleteOfficer(String officerCode) {
        officerRepository.deleteById(officerCode);
    }
}