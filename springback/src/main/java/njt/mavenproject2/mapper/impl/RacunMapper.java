package njt.mavenproject2.mapper.impl;

import java.util.List;
import java.util.stream.Collectors;
import njt.mavenproject2.dto.impl.RacunDto;
import njt.mavenproject2.entity.impl.Racun;
import njt.mavenproject2.entity.impl.Korisnik;
import njt.mavenproject2.mapper.DtoEntityMapper;
import org.springframework.stereotype.Component;

@Component
public class RacunMapper implements DtoEntityMapper<RacunDto, Racun> {

    private final StavkaRacunaMapper stavkaMapper;

    public RacunMapper(StavkaRacunaMapper stavkaMapper) {
        this.stavkaMapper = stavkaMapper;
    }

    @Override
    public RacunDto toDto(Racun e) {
        List stavke = e.getStavke()
                .stream()
                .map(stavkaMapper::toDto)
                .collect(Collectors.toList());

        return new RacunDto(
                e.getId(),
                e.getStatus(),
                e.getDatumVreme(),
                e.getNapomena(),
                e.getKorisnik().getId(),
                stavke
        );
    }

    @Override
    public Racun toEntity(RacunDto t) {
        Racun r = new Racun();
        r.setId(t.getId());
        if (t.getStatus() != null) r.setStatus(t.getStatus());
        r.setNapomena(t.getNapomena());

        if (t.getKorisnikId() != null) {
            r.setKorisnik(new Korisnik(t.getKorisnikId())); //referenca samo sa ID-em
        }

        if (t.getStavke() != null) {
            t.getStavke().forEach(d -> r.addStavka(stavkaMapper.toEntity(d)));
        }

        return r;
    }
}
