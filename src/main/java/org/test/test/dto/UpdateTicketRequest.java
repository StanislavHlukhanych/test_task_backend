package org.test.test.dto;

import lombok.Getter;
import lombok.Setter;
import org.test.test.entity.TicketPriority;
import org.test.test.entity.TicketStatus;

@Getter
@Setter
public class UpdateTicketRequest {

    private TicketStatus status;
    private TicketPriority priority;
}
