package de.landblume_glindow.website.store.adapter;

import java.util.List;

import org.springframework.stereotype.Service;

import de.landblume_glindow.website.domain.model.Vacation;
import de.landblume_glindow.website.domain.port.output.VacationOutputPort;
import de.landblume_glindow.website.store.mapper.VacationEntityMapper;
import de.landblume_glindow.website.store.repository.VacationRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class VacationOutputAdapter implements VacationOutputPort {
    private final VacationRepository vacationRepository;
    private final VacationEntityMapper vacationEntityMapper;

    @Override
    public List<Vacation> loadMatchingVacations() {
        return vacationRepository.loadMatchingVacations().stream().map(vacationEntityMapper::toDomain).toList();
    }

    @Override
    public void saveVacation(Vacation vacation) {
        vacationRepository.save(vacationEntityMapper.toEntity(vacation));
    }
}
