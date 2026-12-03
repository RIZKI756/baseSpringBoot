package com.basespringboot.service;

import com.basespringboot.dto.NationRequest;
import com.basespringboot.dto.NationResponse;
import com.basespringboot.entity.NationEntity;
import com.basespringboot.repository.NationRepository;

import lombok.RequiredArgsConstructor;

import java.util.List;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor 
public class NationServiceImpl implements NationService {
    private final NationRepository nations;

    public NationServiceImpl(NationRepository nations) {
        this.nations = nations;
    }

    @Override
    public List<NationResponse> findAll() {
        return nations.findAll().stream().map(this::toResponse).toList();
    }

    @Override
    public NationResponse findById(Long id) {
        return toResponse(getNation(id));
    }

    @Override
    @Transactional
    public NationResponse create(NationRequest request) {
        return save(new NationEntity(), request);
    }

    @Override
    @Transactional
    public NationResponse update(Long id, NationRequest request) {
        return save(getNation(id), request);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        NationEntity nation = getNation(id);
        try {
            nations.delete(nation);
            nations.flush();
        } catch (DataIntegrityViolationException ex) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Cette nation est encore utilisée.", ex);
        }
    }

    private NationEntity getNation(Long id) {
        return nations.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Nation introuvable."));
    }

    private NationResponse save(NationEntity nation, NationRequest request) {
        nation.setName(request.name().strip());
        nation.setFlagCode(request.flagCode());
        try {
            return toResponse(nations.saveAndFlush(nation));
        } catch (DataIntegrityViolationException ex) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ce nom de nation existe déjà.", ex);
        }
    }

    private NationResponse toResponse(NationEntity nation) {
        return new NationResponse(nation.getId(), nation.getName(), nation.getFlagCode());
    }
}
