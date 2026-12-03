package com.basespringboot.repository;

import com.basespringboot.entity.TankEntity;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TankRepository extends JpaRepository<TankEntity, Long> {
    List<TankEntity> findByNationId(Long nationId);
}