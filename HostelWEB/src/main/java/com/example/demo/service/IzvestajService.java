package com.example.demo.service;

import com.example.demo.dto.IzvestajStavkaDTO;
import com.example.demo.repository.RezervacijaRepository;
import model.Rezervacija;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.InputStream;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class IzvestajService {

    private static final String[] MESECI = {
        "", "Januar", "Februar", "Mart", "April", "Maj", "Juni",
        "Juli", "Avgust", "Septembar", "Oktobar", "Novembar", "Decembar"
    };

    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    private final RezervacijaRepository rezervacijaRepository;

    public IzvestajService(RezervacijaRepository rezervacijaRepository) {
        this.rezervacijaRepository = rezervacijaRepository;
    }

    @Transactional(readOnly = true)
    public byte[] generisiMesecniIzvestaj(int mesec, int godina) throws Exception {
        List<Rezervacija> rezervacije = rezervacijaRepository.findPotvrdjeneZaMesec(mesec, godina);

        List<IzvestajStavkaDTO> stavke = rezervacije.stream()
                .map(this::toStavka)
                .collect(Collectors.toList());

        InputStream jrxmlStream = getClass().getResourceAsStream("/reports/mesecni-izvestaj.jrxml");
        JasperReport jasperReport = JasperCompileManager.compileReport(jrxmlStream);

        Map<String, Object> params = new HashMap<>();
        params.put("NAZIV_MESECA", MESECI[mesec] + " " + godina);

        JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(stavke);
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, dataSource);

        return JasperExportManager.exportReportToPdf(jasperPrint);
    }

    private IzvestajStavkaDTO toStavka(Rezervacija r) {
        LocalDate od  = new java.sql.Date(r.getDatumOd().getTime()).toLocalDate();
        LocalDate doo = new java.sql.Date(r.getDatumDo().getTime()).toLocalDate();
        long brNoci   = ChronoUnit.DAYS.between(od, doo);

        return new IzvestajStavkaDTO(
                r.getSoba().getBrojSobe(),
                r.getKorisnik().getIme(),
                r.getKorisnik().getPrezime(),
                od.format(FMT),
                doo.format(FMT),
                brNoci,
                r.getUkupnaCena()
        );
    }
}
