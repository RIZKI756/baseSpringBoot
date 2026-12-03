package com.basespringboot.service;

import com.basespringboot.dto.TankRequest;
import com.basespringboot.dto.TankResponse;
import java.util.List;

public interface TankService {
    List<TankResponse> findAll();
    TankResponse findById(Long id);
    TankResponse create(TankRequest request);
    TankResponse update(Long id, TankRequest request);
    void delete(Long id);
}