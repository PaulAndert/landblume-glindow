package de.landblume_glindow.website.store.adapter;

import de.landblume_glindow.website.domain.model.Time;
import de.landblume_glindow.website.domain.port.output.TimeOutputPort;
import de.landblume_glindow.website.store.mapper.TimeEntityMapper;
import de.landblume_glindow.website.store.repository.TimeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TimeOutputAdapter implements TimeOutputPort {
    private final TimeRepository timeRepository;
    private final TimeEntityMapper timeEntityMapper;

    @Override
    public List<Time> loadMatchingTimes() {
        return timeRepository.loadMatchingTimes().stream().map(timeEntityMapper::toDomain).toList();
    }
}
