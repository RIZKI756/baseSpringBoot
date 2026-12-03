package com.basespringboot.controller;

import com.basespringboot.dto.TankRequest;
import com.basespringboot.dto.TankResponse;
import com.basespringboot.service.TankService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/tanks")
public class TankController {

    private final TankService service;

    public TankController(TankService service) {
        this.service = service;
    }

    @GetMapping
    public List<TankResponse> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public TankResponse findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public ResponseEntity<TankResponse> create(@Valid @RequestBody TankRequest request) {
        TankResponse tank = service.create(request);
        return ResponseEntity.created(URI.create("/tanks/" + tank.id())).body(tank);
    }

    @PutMapping("/{id}")
    public TankResponse update(@PathVariable Long id, @Valid @RequestBody TankRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}