package com.techpixe.dto;

import com.techpixe.entity.EventCreater;
import com.techpixe.enums.Role;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EventCreatorListResponse
{

    private Long eventCreatorId;
    private String mobileNumber;
    private boolean isMoblieNumberVerified;
    private boolean isProfileCompleted;
    private Role role;
    private boolean isActiveEventCreatorStatus;
    private Long revenue;

    public static EventCreatorListResponse fromEntity(EventCreater e, Long revenue) 
    {
        return new EventCreatorListResponse(
                e.getEventCreatorId(),
                e.getMobileNumber(),
                e.isMoblieNumberVerified(),
                e.isProfileCompleted(),
                e.getRole(),
                e.isActiveEventCreatorStatus(),
                revenue
        );
    }
}
