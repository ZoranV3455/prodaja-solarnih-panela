package njt.mavenproject2.mapper.impl;

import njt.mavenproject2.dto.impl.SolarniPanelDto;
import njt.mavenproject2.entity.impl.SolarniPanel;
import njt.mavenproject2.entity.impl.Proizvodjac;
import njt.mavenproject2.mapper.DtoEntityMapper;
import org.springframework.stereotype.Component;

@Component
public class SolarniPanelMapper implements DtoEntityMapper<SolarniPanelDto, SolarniPanel> {

    @Override
    public SolarniPanelDto toDto(SolarniPanel e) {
        Long proizvodjacId = e.getProizvodjac() != null ? e.getProizvodjac().getId() : null;

        return new SolarniPanelDto(
                e.getId(),
                e.getNaziv(),
                e.getOpis(),
                e.getCena(),
                e.getSlikaUrl(),
                proizvodjacId
        );
    }

    @Override
    public SolarniPanel toEntity(SolarniPanelDto t) {
        Proizvodjac proizvodjac = t.getProizvodjacId() != null ? new Proizvodjac(t.getProizvodjacId()) : null;

        return new SolarniPanel(
                t.getId(),
                t.getNaziv(),
                t.getOpis(),
                t.getCena(),
                t.getSlikaUrl(),
                proizvodjac
        );
    }
}
