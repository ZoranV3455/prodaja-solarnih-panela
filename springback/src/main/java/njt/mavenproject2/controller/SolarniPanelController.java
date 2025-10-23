package njt.mavenproject2.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import java.util.List;

import njt.mavenproject2.dto.impl.SolarniPanelDto;
import njt.mavenproject2.servis.SolarniPanelServis;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/paneli")
public class SolarniPanelController {

    private final SolarniPanelServis panelServis;

    public SolarniPanelController(SolarniPanelServis panelServis) {
        this.panelServis = panelServis;
    }

    @GetMapping
    @Operation(summary = "Vraca sve solarne panele.")
    public ResponseEntity<List<SolarniPanelDto>> getAll() {
        return new ResponseEntity<>(panelServis.findAll(), HttpStatus.OK);
    }

    @PostMapping
    @Operation(summary = "Kreira novi solarni panel.")
    public ResponseEntity<SolarniPanelDto> addPanel(
            @Valid @RequestBody SolarniPanelDto dto) {
        try {
            SolarniPanelDto saved = panelServis.create(dto);
            return new ResponseEntity<>(saved, HttpStatus.CREATED);
        } catch (Exception ex) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Greška prilikom čuvanja solarnog panela: " + ex.getMessage());
        }
    }

    @PutMapping("/{id}")
    @Operation(summary = "Ažurira postojeći solarni panel.")
    @ApiResponse(responseCode = "200", content = {
            @Content(schema = @Schema(implementation = SolarniPanelDto.class), mediaType = "application/json")
    })
    public ResponseEntity<SolarniPanelDto> updatePanel(
            @PathVariable Long id,
            @Valid @RequestBody SolarniPanelDto dto) {
        try {
            dto.setId(id);
            SolarniPanelDto updated = panelServis.update(dto);
            return new ResponseEntity<>(updated, HttpStatus.OK);
        } catch (Exception ex) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Greška prilikom ažuriranja solarnog panela: " + ex.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Briše solarni panel po ID-u.")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        try {
            panelServis.deleteById(id);
            return new ResponseEntity<>("Solarni panel uspešno obrisan.", HttpStatus.OK);
        } catch (Exception ex) {
            return new ResponseEntity<>("Solarni panel ne postoji: " + id, HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/proizvodjac/{proizvodjacId}")
    @Operation(summary = "Vraca sve solarne panele za datog proizvodjaca.")
    public ResponseEntity<List<SolarniPanelDto>> getByProizvodjac(@PathVariable Long proizvodjacId) {
        List<SolarniPanelDto> paneli = panelServis.findByProizvodjac(proizvodjacId);
        return new ResponseEntity<>(paneli, HttpStatus.OK);
    }
}
