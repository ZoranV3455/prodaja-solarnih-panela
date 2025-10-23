package njt.mavenproject2.dto.impl;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import njt.mavenproject2.dto.Dto;

public class ProizvodjacDto implements Dto {
    private Long id;

    @NotEmpty(message = "Naziv proizvođača je obavezan.")
    private String naziv;

    @NotBlank(message = "Adresa je obavezna.")
    @Size(max = 200, message = "Adresa ne može biti duža od 200 karaktera.")
    private String adresa;

    public ProizvodjacDto() {
    }

    public ProizvodjacDto(Long id, String naziv, String adresa) {
        this.id = id;
        this.naziv = naziv;
        this.adresa = adresa;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNaziv() { return naziv; }
    public void setNaziv(String naziv) { this.naziv = naziv; }

    public String getAdresa() { return adresa; }
    public void setAdresa(String adresa) { this.adresa = adresa; }
}
