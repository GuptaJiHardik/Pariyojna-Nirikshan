package com.pn.exception;
import com.pn.domain.enums.ProposalStatus;
public class InvalidStatusTransitionException extends RuntimeException {
    public InvalidStatusTransitionException(ProposalStatus from, ProposalStatus to){
        super("Cannot transition proposal from "+from.getDisplay()+" to "+to.getDisplay());
    }
}
