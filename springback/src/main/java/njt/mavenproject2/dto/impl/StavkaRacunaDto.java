package njt.mavenproject2.dto.impl;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import njt.mavenproject2.dto.Dto;

public class StavkaRacunaDto implements Dto {
    private Long id;

    @NotNull(message = "ID solarnog panela je obavezan.")
    private Long solarniPanelId;

    @Min(value = 1, message = "Količina mora biti najmanje 1.")
    private int kolicina;

    // Cuvamo cenu po komadu u trenutku kreiranja računa
    private double cenaPoKomadu;

    public StavkaRacunaDto() {}

    public StavkaRacunaDto(Long id, Long solarniPanelId, int kolicina, double cenaPoKomadu) {
        this.id = id;
        this.solarniPanelId = solarniPanelId;
        this.kolicina = kolicina;
        this.cenaPoKomadu = cenaPoKomadu;

        // Debug print za konstruktor
        System.out.println("[StavkaRacunaDto.CONSTRUCTOR] id=" + id +
                           ", solarniPanelId=" + solarniPanelId +
                           ", kolicina=" + kolicina +
                           ", cenaPoKomadu=" + cenaPoKomadu);
    }

    public Long getId() { 
        System.out.println("[StavkaRacunaDto.getId] id=" + id);
        return id; 
    }
    public void setId(Long id) { 
        this.id = id; 
        System.out.println("[StavkaRacunaDto.setId] id=" + id);
    }

    public Long getSolarniPanelId() { 
        System.out.println("[StavkaRacunaDto.getSolarniPanelId] solarniPanelId=" + solarniPanelId);
        return solarniPanelId; 
    }
    public void setSolarniPanelId(Long solarniPanelId) { 
        this.solarniPanelId = solarniPanelId; 
        System.out.println("[StavkaRacunaDto.setSolarniPanelId] solarniPanelId=" + solarniPanelId);
    }

    public int getKolicina() { 
        System.out.println("[StavkaRacunaDto.getKolicina] kolicina=" + kolicina);
        return kolicina; 
    }
    public void setKolicina(int kolicina) { 
        this.kolicina = kolicina; 
        System.out.println("[StavkaRacunaDto.setKolicina] kolicina=" + kolicina);
    }

    public double getCenaPoKomadu() { 
        System.out.println("[StavkaRacunaDto.getCenaPoKomadu] cenaPoKomadu=" + cenaPoKomadu);
        return cenaPoKomadu; 
    }
    public void setCenaPoKomadu(double cenaPoKomadu) { 
        this.cenaPoKomadu = cenaPoKomadu; 
        System.out.println("[StavkaRacunaDto.setCenaPoKomadu] cenaPoKomadu=" + cenaPoKomadu);
    }
}
