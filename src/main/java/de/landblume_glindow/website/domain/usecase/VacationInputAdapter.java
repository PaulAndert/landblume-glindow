package de.landblume_glindow.website.domain.usecase;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

import de.landblume_glindow.website.domain.model.AdminResponse;
import de.landblume_glindow.website.domain.model.Vacation;
import de.landblume_glindow.website.domain.port.input.VacationInputPort;
import de.landblume_glindow.website.domain.port.output.VacationOutputPort;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class VacationInputAdapter implements VacationInputPort {
    private static final DateTimeFormatter DATE_WITHOUT_YEAR_FORMATTER =
            DateTimeFormatter.ofPattern("EEEE, dd.MM.", Locale.GERMAN);
    private static final DateTimeFormatter DATE_WITH_YEAR_FORMATTER =
            DateTimeFormatter.ofPattern("EEEE, dd.MM.yyyy", Locale.GERMAN);

    private final VacationOutputPort vacationOutputPort;

    @Override
    public List<Vacation> loadMatchingVacations() {
        return vacationOutputPort.loadMatchingVacations();
    }

    @Override
    public AdminResponse saveDefaultVacation(LocalDate from, LocalDate until) {
        if (from == null) {
            return AdminResponse.builder()
                    .success(false)
                    .message("Das Start-Datum ist leer.")
                    .build();
        }
        if (until == null) {
            return AdminResponse.builder()
                    .success(false)
                    .message("Das End-Datum ist leer.")
                    .build();
        }

        if (until.isBefore(from)) {
            return AdminResponse.builder()
                    .success(false)
                    .message("Das End-Datum darf nicht vor dem Start-Datum sein.")
                    .build();
        }

        DateTimeFormatter dateFormatter = from.getYear() == until.getYear()
                ? DATE_WITHOUT_YEAR_FORMATTER
                : DATE_WITH_YEAR_FORMATTER;

        String description = from.equals(until)
            ? String.format(
                "Die Landblume bleibt am %s geschlossen.",
                from.format(dateFormatter))
            : String.format(
                "Die Landblume bleibt von %s bis einschließlich %s geschlossen.",
                from.format(dateFormatter),
                until.format(dateFormatter));

        vacationOutputPort.saveVacation(Vacation.builder()
                .title("Abweichende Öffnungszeiten")
                .description(description)
                .activFrom(from)
                .activUntil(until)
                .build());

        return AdminResponse.builder()
                .success(true)
                .message("Urlaub wurde erfolgreich gespeichert.")
                .build();
    }
}
