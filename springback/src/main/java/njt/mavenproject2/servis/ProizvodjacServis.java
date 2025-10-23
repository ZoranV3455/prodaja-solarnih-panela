package njt.mavenproject2.servis;

import java.util.List;
import java.util.stream.Collectors;
import njt.mavenproject2.dto.impl.ProizvodjacDto;
import njt.mavenproject2.entity.impl.Proizvodjac;
import njt.mavenproject2.mapper.impl.ProizvodjacMapper;
import njt.mavenproject2.repository.impl.ProizvodjacRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProizvodjacServis {

    private final ProizvodjacRepository proizvodjacRepository;
    private final ProizvodjacMapper proizvodjacMapper;

    @Autowired
    public ProizvodjacServis(ProizvodjacRepository proizvodjacRepository, ProizvodjacMapper proizvodjacMapper) {
        this.proizvodjacRepository = proizvodjacRepository;
        this.proizvodjacMapper = proizvodjacMapper;
    }

    public List<ProizvodjacDto> findAll() {
        return proizvodjacRepository.findAll()
                .stream()
                .map(proizvodjacMapper::toDto)
                .collect(Collectors.toList());
    }

    public ProizvodjacDto findById(Long id) throws Exception {
        return proizvodjacMapper.toDto(proizvodjacRepository.findById(id));
    }

    public ProizvodjacDto create(ProizvodjacDto dto) {
        Proizvodjac proizvodjac = proizvodjacMapper.toEntity(dto);
        proizvodjacRepository.save(proizvodjac);
        return proizvodjacMapper.toDto(proizvodjac);
    }

    public void deleteById(Long id) {
        proizvodjacRepository.deleteById(id);
    }

    public ProizvodjacDto update(ProizvodjacDto dto) {
        Proizvodjac updated = proizvodjacMapper.toEntity(dto);
        proizvodjacRepository.save(updated);
        return proizvodjacMapper.toDto(updated);
    }
}
