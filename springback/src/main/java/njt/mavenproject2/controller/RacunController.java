// njt.mavenproject2.controller.RacunController.java
package njt.mavenproject2.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.util.List;

import njt.mavenproject2.dto.impl.RacunDto;
import njt.mavenproject2.entity.impl.RacunStatus;
import njt.mavenproject2.servis.RacunService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/racun")
@Tag(name = "Racuni")
public class RacunController {

    private final RacunService service;

    public RacunController(RacunService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<RacunDto>> all() {
        return new ResponseEntity<>(service.findAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<RacunDto> byId(@PathVariable Long id) {
        try {
            return new ResponseEntity<>(service.findById(id), HttpStatus.OK);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
        }
    }

    @PostMapping
    @Operation(summary = "Kreira racun sa svim stavkama u jednoj transakciji")
    public ResponseEntity<RacunDto> create(@Valid @RequestBody @NotNull RacunDto dto) {
        try {
            RacunDto saved = service.create(dto);
            return new ResponseEntity<>(saved, HttpStatus.CREATED);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Kreiranje racuna neuspesno: " + e.getMessage());
        }
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<RacunDto> updateStatus(@PathVariable Long id, @RequestParam RacunStatus status) {
        try {
            return new ResponseEntity<>(service.updateStatus(id, status), HttpStatus.OK);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        service.deleteById(id);
        return new ResponseEntity<>("Racun obrisan", HttpStatus.OK);
    }
}
