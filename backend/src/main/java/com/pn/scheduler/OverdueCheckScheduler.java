package com.pn.scheduler;
import com.pn.repository.ProposalRepository;
import com.pn.service.NotificationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
@Component @RequiredArgsConstructor @Slf4j
public class OverdueCheckScheduler {
    private final ProposalRepository repo;
    private final NotificationService notif;
    @Scheduled(cron="0 0 8 * * *")
    @Transactional
    public void markOverdue(){
        repo.findOverdue(LocalDate.now()).forEach(p->{
            if(!p.getIsOverdue()){ p.setIsOverdue(true); repo.save(p); notif.notifyOverdue(p); log.info("Marked overdue: {}",p.getProposalNumber()); }
        });
    }
    @Scheduled(cron="0 0 9 * * *")
    @Transactional(readOnly=true)
    public void sendDeadlineReminders(){
        repo.findByDeadlineDate(LocalDate.now().plusDays(3)).forEach(p->notif.notifyDeadlineApproaching(p,3));
        repo.findByDeadlineDate(LocalDate.now().plusDays(1)).forEach(p->notif.notifyDeadlineApproaching(p,1));
    }
}
