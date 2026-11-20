package com.basespringboot.service;

import com.basespringboot.dto.NationRequest;
import com.basespringboot.dto.NationResponse;
import java.util.List;

public interface NationService {
    List<NationResponse> findAll();
    NationResponse findById(Long id);
    NationResponse create(NationRequest request);
    NationResponse update(Long id, NationRequest request);
    void delete(Long id);
}
