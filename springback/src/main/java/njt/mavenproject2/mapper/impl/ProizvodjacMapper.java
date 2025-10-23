package njt.mavenproject2.mapper.impl;

import njt.mavenproject2.dto.impl.ProizvodjacDto;
import njt.mavenproject2.entity.impl.Proizvodjac;
import njt.mavenproject2.mapper.DtoEntityMapper;
import org.springframework.stereotype.Component;

@Component
public class ProizvodjacMapper implements DtoEntityMapper<ProizvodjacDto, Proizvodjac> {

    @Override
    public ProizvodjacDto toDto(Proizvodjac e) {
        return new ProizvodjacDto(
                e.getId(),
                e.getNaziv(),
                e.getAdresa()
        );
    }

    @Override
    public Proizvodjac toEntity(ProizvodjacDto t) {
        Proizvodjac p = new Proizvodjac();
        p.setId(t.getId());
        p.setNaziv(t.getNaziv());
        p.setAdresa(t.getAdresa());
        return p;
    }
}
