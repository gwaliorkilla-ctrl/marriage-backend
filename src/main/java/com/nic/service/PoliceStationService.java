package com.nic.service;

import com.nic.model.MPoliceStation;
import com.nic.repository.PoliceStationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PoliceStationService {

    @Autowired
    private PoliceStationRepository policeStationRepository;

    public List<MPoliceStation> getAllPoliceStations() {
        return policeStationRepository.findAll();
    }

    public Optional<MPoliceStation> getPoliceStationById(Integer psCode) {
        return policeStationRepository.findById(psCode);
    }

    public List<MPoliceStation> getPoliceStationsByDistrict(String distcd) {
        return policeStationRepository.findByDistcd(distcd);
    }

    public List<MPoliceStation> getPoliceStationsByState(String statecd) {
        return policeStationRepository.findByStatecd(statecd);
    }

    public MPoliceStation savePoliceStation(MPoliceStation policeStation) {
        return policeStationRepository.save(policeStation);
    }

    public MPoliceStation updatePoliceStation(Integer psCode, MPoliceStation details) {
        MPoliceStation ps = policeStationRepository.findById(psCode)
                .orElseThrow(() -> new RuntimeException("Police station not found with code: " + psCode));

        ps.setStatecd(details.getStatecd());
        ps.setDistcd(details.getDistcd());
        ps.setPscd(details.getPscd());
        ps.setPsNa(details.getPsNa());
        ps.setPsHindi(details.getPsHindi());
        ps.setOic1(details.getOic1());
        ps.setOic2(details.getOic2());
        ps.setOic3(details.getOic3());
        ps.setMdate(details.getMdate());
        ps.setMtime(details.getMtime());
        ps.setMuser(details.getMuser());
        ps.setFromDate(details.getFromDate());
        ps.setToDate(details.getToDate());
        ps.setAppRecvd(details.getAppRecvd());
        ps.setAppDisposed(details.getAppDisposed());
        ps.setAppRejected(details.getAppRejected());
        ps.setPendingDueDateCross(details.getPendingDueDateCross());
        ps.setPendingDueDateNotCross(details.getPendingDueDateNotCross());
        ps.setSdmDesc(details.getSdmDesc());
        ps.setSubDivCd(details.getSubDivCd());

        return policeStationRepository.save(ps);
    }

    public void deletePoliceStation(Integer psCode) {
        policeStationRepository.deleteById(psCode);
    }
}