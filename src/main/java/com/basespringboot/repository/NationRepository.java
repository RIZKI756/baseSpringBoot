package com.basespringboot.repository;

import com.basespringboot.entity.NationEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NationRepository extends JpaRepository<NationEntity, Long> {
}
