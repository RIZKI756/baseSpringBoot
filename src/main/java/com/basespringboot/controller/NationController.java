package com.basespringboot.controller;

import com.basespringboot.dto.NationRequest;
import com.basespringboot.dto.NationResponse;
import com.basespringboot.service.NationService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/nations")
public class NationController {
    private final NationService service;

    public NationController(NationService service) {
        this.service = service;
    }

    @GetMapping
    public List<NationResponse> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public NationResponse findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public ResponseEntity<NationResponse> create(@Valid @RequestBody NationRequest request) {
        NationResponse nation = service.create(request);
        return ResponseEntity.created(URI.create("/nations/" + nation.id())).body(nation);
    }

    @PutMapping("/{id}")
    public NationResponse update(@PathVariable Long id, @Valid @RequestBody NationRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
