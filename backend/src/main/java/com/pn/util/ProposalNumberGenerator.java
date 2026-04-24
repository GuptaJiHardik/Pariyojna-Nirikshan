package com.pn.util;
import com.pn.repository.ProposalRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import java.time.LocalDate;
import java.util.concurrent.atomic.AtomicLong;
@Component @RequiredArgsConstructor
public class ProposalNumberGenerator {
    private final ProposalRepository repo;
    public String generate(){
        long count = repo.count()+1;
        return String.format("PN-%d-%05d", LocalDate.now().getYear(), count);
    }
}
