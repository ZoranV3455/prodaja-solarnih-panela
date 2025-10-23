package njt.mavenproject2.servis;

import java.util.List;
import java.util.stream.Collectors;
import njt.mavenproject2.dto.impl.SolarniPanelDto;
import njt.mavenproject2.entity.impl.SolarniPanel;
import njt.mavenproject2.entity.impl.Proizvodjac;
import njt.mavenproject2.mapper.impl.SolarniPanelMapper;
import njt.mavenproject2.repository.impl.SolarniPanelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SolarniPanelServis {

    private final SolarniPanelRepository solarniPanelRepository;
    private final SolarniPanelMapper solarniPanelMapper;

    @Autowired
    public SolarniPanelServis(SolarniPanelRepository solarniPanelRepository, SolarniPanelMapper solarniPanelMapper) {
        this.solarniPanelRepository = solarniPanelRepository;
        this.solarniPanelMapper = solarniPanelMapper;
    }

    public List<SolarniPanelDto> findAll() {
        return solarniPanelRepository.findAll()
                .stream()
                .map(solarniPanelMapper::toDto)
                .collect(Collectors.toList());
    }

    public SolarniPanelDto create(SolarniPanelDto dto) {
        SolarniPanel panel = solarniPanelMapper.toEntity(dto);
        solarniPanelRepository.save(panel);
        return solarniPanelMapper.toDto(panel);
    }

    public void deleteById(Long id) {
        solarniPanelRepository.deleteById(id);
    }

    public SolarniPanelDto update(SolarniPanelDto dto) {
        SolarniPanel updated = solarniPanelMapper.toEntity(dto);
        solarniPanelRepository.save(updated);
        return solarniPanelMapper.toDto(updated);
    }

    public List<SolarniPanelDto> findByProizvodjac(Long proizvodjacId) {
        return solarniPanelRepository.findByProizvodjac(proizvodjacId)
                .stream()
                .map(solarniPanelMapper::toDto)
                .collect(Collectors.toList());
    }
}
