package com.ddugky.powerDashboard;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PowerDashboardService {

	@Autowired
    private PowerDashboardRepository repository;

    public List<PowerDashboardDTO> getDashboardData() {

        List<Object[]> rows = repository.getDashboardData();
        List<PowerDashboardDTO> list = new ArrayList<>();

        for (Object[] r : rows) {

        	PowerDashboardDTO dto = new PowerDashboardDTO();

        	dto.setCandidateId((String) r[0]);
        	dto.setInstituteId((Integer) r[1]);   // Integer
        	dto.setBatchId((Integer) r[2]);       // Integer
        	dto.setCandidateName((String) r[3]);
        	dto.setOrgId((String) r[4]);
        	dto.setRollNo((Integer) r[5]);        // Integer
        	dto.setCbmPovertyStatus((String) r[6]);
        	dto.setResidentialStatus((String) r[7]);

        	dto.setLoginId((String) r[8]);
        	dto.setDateOfBirth(r[9] != null ? ((java.sql.Date) r[9]).toLocalDate() : null);
        	dto.setGender((String) r[10]);
        	dto.setStateCode((String) r[11]);
        	dto.setIsFaceRegistered((String) r[12]);
        	dto.setRegisteredFrom((String) r[13]);

        	dto.setIsMinority((String) r[14]);
        	dto.setIntrestedTrade((String) r[15]);
        	dto.setMaritalStatus((String) r[16]);
        	dto.setCupPovertyStatus((String) r[17]);

        	list.add(dto);
        }

        return list;
    }
}
