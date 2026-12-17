package com.remindme.model;

import java.time.Instant;

public record CreateReminder(
    String title,
    String type,
    String description,
    Instant time
) {

}
