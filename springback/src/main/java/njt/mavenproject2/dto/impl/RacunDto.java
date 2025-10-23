package njt.mavenproject2.dto.impl;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.List;
import njt.mavenproject2.dto.Dto;
import njt.mavenproject2.entity.impl.RacunStatus;

public class RacunDto implements Dto {

    private Long id;

    private RacunStatus status;

    private LocalDateTime datumKreiranja; // read-only iz entiteta

    private String napomena;

    @NotNull(message = "korisnikId je obavezan")
    private Long korisnikId;

    @Valid
    @NotEmpty(message = "Racun mora sadrzati bar jednu stavku")
    private List<StavkaRacunaDto> stavke;

    public RacunDto() {}

    public RacunDto(Long id, RacunStatus status, LocalDateTime datumKreiranja, String napomena, Long korisnikId, List<StavkaRacunaDto> stavke) {
        this.id = id;
        this.status = status;
        this.datumKreiranja = datumKreiranja;
        this.napomena = napomena;
        this.korisnikId = korisnikId;
        this.stavke = stavke;

        // Debug print
        System.out.println("[RacunDto.CONSTRUCTOR] id=" + id + ", status=" + status + ", korisnikId=" + korisnikId);
        if (stavke != null) {
            System.out.println("[RacunDto.CONSTRUCTOR] Stavke count=" + stavke.size());
            for (StavkaRacunaDto s : stavke) {
                System.out.println("  Stavka: id=" + s.getId() + ", solarniPanelId=" + s.getSolarniPanelId() + ", kolicina=" + s.getKolicina());
            }
        } else {
            System.out.println("[RacunDto.CONSTRUCTOR] Stavke=null");
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { 
        this.id = id; 
        System.out.println("[RacunDto.setId] id=" + id);
    }

    public RacunStatus getStatus() { return status; }
    public void setStatus(RacunStatus status) { 
        this.status = status; 
        System.out.println("[RacunDto.setStatus] status=" + status);
    }

    public LocalDateTime getDatumKreiranja() { return datumKreiranja; }
    public void setDatumKreiranja(LocalDateTime datumKreiranja) { 
        this.datumKreiranja = datumKreiranja; 
        System.out.println("[RacunDto.setDatumKreiranja] datum=" + datumKreiranja);
    }

    public String getNapomena() { return napomena; }
    public void setNapomena(String napomena) { 
        this.napomena = napomena; 
        System.out.println("[RacunDto.setNapomena] napomena=" + napomena);
    }

    public Long getKorisnikId() { return korisnikId; }
    public void setKorisnikId(Long korisnikId) {
    this.korisnikId = korisnikId;
    System.out.println("[RacunDto.setKorisnikId] korisnikId = " + korisnikId);
}

    public List<StavkaRacunaDto> getStavke() { 
        System.out.println("[RacunDto.getStavke] stavke=" + stavke);
        return stavke; 
    }
    public void setStavke(List<StavkaRacunaDto> stavke) {
    this.stavke = stavke;
    System.out.println("[RacunDto.setStavke] stavke = " + stavke);
    if (stavke != null) {
        for (StavkaRacunaDto s : stavke) {
            System.out.println("  Stavka: id=" + s.getId() + ", solarniPanelId=" + s.getSolarniPanelId() +
                               ", kolicina=" + s.getKolicina() + ", cena=" + s.getCenaPoKomadu());
        }
    }
}
}
