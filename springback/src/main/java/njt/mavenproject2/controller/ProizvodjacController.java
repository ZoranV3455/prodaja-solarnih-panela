package njt.mavenproject2.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.util.List;

import njt.mavenproject2.dto.impl.ProizvodjacDto;
import njt.mavenproject2.servis.ProizvodjacServis;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/proizvodjaci")
public class ProizvodjacController {

    private final ProizvodjacServis proizvodjacServis;

    public ProizvodjacController(ProizvodjacServis proizvodjacServis) {
        this.proizvodjacServis = proizvodjacServis;
    }

    @GetMapping
    @Operation(summary = "Vraca sve proizvodjace.")
    @ApiResponse(responseCode = "200", content = {
            @Content(schema = @Schema(implementation = ProizvodjacDto.class), mediaType = "application/json")
    })
    public ResponseEntity<List<ProizvodjacDto>> getAll() {
        return new ResponseEntity<>(proizvodjacServis.findAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Vraca proizvodjaca po ID-u.")
    public ResponseEntity<ProizvodjacDto> getById(
            @NotNull(message = "ID ne sme biti prazan.")
            @PathVariable(value = "id") Long id) {
        try {
            return new ResponseEntity<>(proizvodjacServis.findById(id), HttpStatus.OK);
        } catch (Exception ex) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Greška prilikom dohvatanja proizvodjaca: " + ex.getMessage());
        }
    }

    @PostMapping
    @Operation(summary = "Kreira novog proizvodjaca.")
    @ApiResponse(responseCode = "201", content = {
            @Content(schema = @Schema(implementation = ProizvodjacDto.class), mediaType = "application/json")
    })
    public ResponseEntity<ProizvodjacDto> addProizvodjac(
            @Valid @RequestBody @NotNull ProizvodjacDto proizvodjacDto) {
        try {
            ProizvodjacDto saved = proizvodjacServis.create(proizvodjacDto);
            return new ResponseEntity<>(saved, HttpStatus.CREATED);
        } catch (Exception ex) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Greška prilikom čuvanja proizvodjaca: " + ex.getMessage());
        }
    }

    @PutMapping("/{id}")
    @Operation(summary = "Ažurira postojeceg proizvodjaca.")
    @ApiResponse(responseCode = "200", content = {
            @Content(schema = @Schema(implementation = ProizvodjacDto.class), mediaType = "application/json")
    })
    public ResponseEntity<ProizvodjacDto> updateProizvodjac(
            @PathVariable Long id,
            @Valid @RequestBody ProizvodjacDto proizvodjacDto) {
        try {
            proizvodjacDto.setId(id);
            ProizvodjacDto updated = proizvodjacServis.update(proizvodjacDto);
            return new ResponseEntity<>(updated, HttpStatus.OK);
        } catch (Exception ex) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Greška prilikom ažuriranja proizvodjaca: " + ex.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Briše proizvodjaca po ID-u.")
    public ResponseEntity<String> delete(@PathVariable(value = "id") Long id) {
        try {
            proizvodjacServis.deleteById(id);
            return new ResponseEntity<>("Proizvodjac uspešno obrisan.", HttpStatus.OK);
        } catch (Exception ex) {
            return new ResponseEntity<>("Proizvodjac ne postoji: " + id, HttpStatus.NOT_FOUND);
        }
    }
}
