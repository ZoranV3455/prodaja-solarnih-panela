package njt.mavenproject2.dto.impl;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import njt.mavenproject2.dto.Dto;
import org.hibernate.validator.constraints.URL;

public class SolarniPanelDto implements Dto {
    private Long id;

    @NotEmpty(message = "Naziv je obavezan.")
    @Size(min = 2, max = 100, message = "Naziv mora imati između 2 i 100 karaktera.")
    private String naziv;

    @Size(max = 500, message = "Opis može imati najviše 500 karaktera.")
    private String opis;

    @NotNull(message = "Cena je obavezna.")
    @Positive(message = "Cena mora biti veća od nule.")
    private Double cena;

    @URL(message = "URL slike mora biti ispravan.")
    private String slikaUrl;

    @NotNull(message = "Proizvođač je obavezan.")
    private Long proizvodjacId;

    public SolarniPanelDto() {
    }

    public SolarniPanelDto(Long id, String naziv, String opis, Double cena, String slikaUrl) {
        this.id = id;
        this.naziv = naziv;
        this.opis = opis;
        this.cena = cena;
        this.slikaUrl = slikaUrl;
    }

    public SolarniPanelDto(Long id, String naziv, String opis, Double cena, String slikaUrl, Long proizvodjacId) {
        this.id = id;
        this.naziv = naziv;
        this.opis = opis;
        this.cena = cena;
        this.slikaUrl = slikaUrl;
        this.proizvodjacId = proizvodjacId;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNaziv() { return naziv; }
    public void setNaziv(String naziv) { this.naziv = naziv; }

    public String getOpis() { return opis; }
    public void setOpis(String opis) { this.opis = opis; }

    public Double getCena() { return cena; }
    public void setCena(Double cena) { this.cena = cena; }

    public String getSlikaUrl() { return slikaUrl; }
    public void setSlikaUrl(String slikaUrl) { this.slikaUrl = slikaUrl; }

    public Long getProizvodjacId() { return proizvodjacId; }
    public void setProizvodjacId(Long proizvodjacId) { this.proizvodjacId = proizvodjacId; }
}
