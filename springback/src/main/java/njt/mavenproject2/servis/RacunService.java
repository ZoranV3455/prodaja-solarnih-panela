package njt.mavenproject2.servis;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.stream.Collectors;

import njt.mavenproject2.dto.impl.RacunDto;
import njt.mavenproject2.dto.impl.StavkaRacunaDto;
import njt.mavenproject2.entity.impl.*;
import njt.mavenproject2.mapper.impl.RacunMapper;
import njt.mavenproject2.repository.impl.RacunRepository;
import org.springframework.stereotype.Service;

@Service
public class RacunService {

    private final RacunRepository racuni;
    private final RacunMapper mapper;

    @PersistenceContext
    private EntityManager em;

    public RacunService(RacunRepository racuni, RacunMapper mapper) {
        this.racuni = racuni;
        this.mapper = mapper;
    }

    public List<RacunDto> findAll() {
        return racuni.findAll().stream().map(mapper::toDto).collect(Collectors.toList());
    }

    public RacunDto findById(Long id) throws Exception {
        return mapper.toDto(racuni.findById(id));
    }

    /** Kreira racun i sve stavke u jednoj transakciji */
    @Transactional
    public RacunDto create(RacunDto dto) throws Exception {
        // 1) Napravi Racun
        Racun racun = new Racun();
        racun.setStatus(dto.getStatus() != null ? dto.getStatus() : RacunStatus.KREIRAN);
        racun.setNapomena(dto.getNapomena());

        // 2) Poveži korisnika
        if (dto.getKorisnikId() == null) {
            throw new Exception("korisnikId is required");
        }
        racun.setKorisnik(em.getReference(Korisnik.class, dto.getKorisnikId()));

        // 3) Napravi stavke
        if (dto.getStavke() == null || dto.getStavke().isEmpty()) {
            throw new Exception("Racun mora sadržati bar jednu stavku");
        }

        for (StavkaRacunaDto s : dto.getStavke()) {
            StavkaRacuna sr = new StavkaRacuna();
            // referenca na SolarniPanel
            SolarniPanel sp = em.getReference(SolarniPanel.class, s.getSolarniPanelId());
            sr.setSolarniPanel(sp);
            sr.setKolicina(s.getKolicina());

            // cena po komadu
            double cena = s.getCenaPoKomadu() > 0 ? s.getCenaPoKomadu() : sp.getCena();
            sr.setCenaPoKomadu(cena);

            racun.addStavka(sr);
        }

        // 4) Sačuvaj sve
        racuni.save(racun);

        // 5) Vrati DTO
        return mapper.toDto(racun);
    }

    /** Promena statusa racuna */
    @Transactional
    public RacunDto updateStatus(Long id, RacunStatus status) throws Exception {
        Racun r = racuni.findById(id);
        r.setStatus(status);
        racuni.save(r);
        return mapper.toDto(r);
    }

    /** Brisanje racuna i svih stavki */
    @Transactional
    public void deleteById(Long id) {
        racuni.deleteById(id);
    }
}
