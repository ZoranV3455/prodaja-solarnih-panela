package njt.mavenproject2.mapper.impl;

import njt.mavenproject2.dto.impl.KorisnikDto;
import njt.mavenproject2.entity.impl.Korisnik;
import njt.mavenproject2.entity.impl.Uloga;
import njt.mavenproject2.mapper.DtoEntityMapper;
import org.springframework.stereotype.Component;

@Component
public class KorisnikMapper implements DtoEntityMapper<KorisnikDto, Korisnik> {

    @Override
    public KorisnikDto toDto(Korisnik e) {
        if (e == null) return null;
        return new KorisnikDto(
                e.getId(),
                e.getKorisnickoIme(),
                e.getEmail(),
                e.getUloga()
        );
    }

    @Override
    public Korisnik toEntity(KorisnikDto t) {
        if (t == null) return null;
        Korisnik k = new Korisnik();
        k.setId(t.getId());
        k.setKorisnickoIme(t.getKorisnickoIme());
        k.setEmail(t.getEmail());
        k.setUloga(t.getUloga());
        return k;
    }
}
