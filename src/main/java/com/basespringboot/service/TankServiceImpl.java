package com.basespringboot.service;

import com.basespringboot.dto.TankRequest;
import com.basespringboot.dto.TankResponse;
import com.basespringboot.entity.NationEntity;
import com.basespringboot.entity.TankEntity;
import com.basespringboot.repository.NationRepository;
import com.basespringboot.repository.TankRepository;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional
public class TankServiceImpl implements TankService {

    private final TankRepository tankRepository;
    private final NationRepository nationRepository;

    public TankServiceImpl(TankRepository tankRepository, NationRepository nationRepository) {
        this.tankRepository = tankRepository;
        this.nationRepository = nationRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<TankResponse> findAll() {
        return tankRepository.findAll().stream().map(this::toResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public TankResponse findById(Long id) {
        return toResponse(getTankOrThrow(id));
    }

    @Override
    public TankResponse create(TankRequest request) {
        TankEntity tank = new TankEntity();
        applyRequest(request, tank);
        return toResponse(tankRepository.save(tank));
    }

    @Override
    public TankResponse update(Long id, TankRequest request) {
        TankEntity tank = getTankOrThrow(id);
        applyRequest(request, tank);
        return toResponse(tankRepository.save(tank));
    }

    @Override
    public void delete(Long id) {
        tankRepository.delete(getTankOrThrow(id));
    }

    private TankEntity getTankOrThrow(Long id) {
        return tankRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Char introuvable : " + id));
    }

    private void applyRequest(TankRequest req, TankEntity tank) {
        NationEntity nation = nationRepository.findById(req.nationId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Nation introuvable : " + req.nationId()));
        tank.setName(req.name());
        tank.setTier(req.tier());
        tank.setType(req.type());
        tank.setBaseHp(req.baseHp());
        tank.setBaseArmor(req.baseArmor());
        tank.setBaseViewRange(req.baseViewRange());
        tank.setBaseSpeed(req.baseSpeed());
        tank.setNation(nation);
    }

    private TankResponse toResponse(TankEntity tank) {
        return new TankResponse(
                tank.getId(),
                tank.getName(),
                tank.getTier(),
                tank.getType(),
                tank.getBaseHp(),
                tank.getBaseArmor(),
                tank.getBaseViewRange(),
                tank.getBaseSpeed(),
                tank.getNation().getId(),
                tank.getNation().getName()
        );
    }
}