package com.ddugky.powerDashboard;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "candidate_batch_mapping")
public class PowerDasboardEntity {

    @Id
    private Long candidate_id;

}
