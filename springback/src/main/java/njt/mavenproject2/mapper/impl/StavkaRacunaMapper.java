package njt.mavenproject2.mapper.impl;

import njt.mavenproject2.dto.impl.StavkaRacunaDto;
import njt.mavenproject2.entity.impl.StavkaRacuna;
import njt.mavenproject2.entity.impl.SolarniPanel;
import njt.mavenproject2.mapper.DtoEntityMapper;
import org.springframework.stereotype.Component;

@Component
public class StavkaRacunaMapper implements DtoEntityMapper<StavkaRacunaDto, StavkaRacuna> {

    @Override
    public StavkaRacunaDto toDto(StavkaRacuna e) {
        return new StavkaRacunaDto(
                e.getId(),
                e.getSolarniPanel().getId(),
                e.getKolicina(),
                e.getCenaPoKomadu()
        );
    }

    @Override
    public StavkaRacuna toEntity(StavkaRacunaDto t) {
        StavkaRacuna s = new StavkaRacuna();
        s.setId(t.getId());
        // referenca samo sa ID-em, bez dodatnog SELECT-a
        s.setSolarniPanel(new SolarniPanel(t.getSolarniPanelId()));
        s.setKolicina(t.getKolicina());
        s.setCenaPoKomadu(t.getCenaPoKomadu());
        return s;
    }
}
