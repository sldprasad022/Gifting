package com.techpixe.dto;

import jakarta.validation.constraints.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class CreateEventRequestDTO 
{

    @NotBlank(message = "Event name is required")
    @Size(max = 255)
    private String eventName;

    @NotBlank(message = "Event type is required")
    private String eventType;

    @NotNull(message = "Event date is required")
    private LocalDate eventDate;

    @NotNull(message = "Event time is required")
    private LocalTime eventTime;

    @NotBlank(message = "Location is required")
    private String location;

    @NotBlank(message = "Host name is required")
    private String hostName;

    @NotBlank
    @Email
    private String contactEmail;

    @NotBlank
    @Pattern(regexp = "^\\+?[0-9]{10,15}$", message = "Invalid phone number")
    private String contactNumber;

    private String description;
}