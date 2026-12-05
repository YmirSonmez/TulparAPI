package com.tulparmc.api.clan;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

/**
 * A clan, as it was when you asked for it.
 *
 * @param id              the clan's id; stable for the clan's whole life, never reused
 * @param publicId        an id that is safe to show or send to another system (web, Discord); stable
 * @param name            the display name
 * @param tag             the short tag shown in chat and above heads
 * @param leaderId        the leader's player id
 * @param description     the description players set; empty when none
 * @param openRecruitment whether anyone may join without an invite
 * @param friendlyFire    whether members can hurt each other
 * @param memberCount     how many members it has, the leader included
 * @param createdAt       when it was founded
 */
public record Clan(long id, UUID publicId, String name, String tag, UUID leaderId, String description,
                   boolean openRecruitment, boolean friendlyFire, int memberCount, Instant createdAt) {

    public Clan {
        Objects.requireNonNull(publicId, "publicId");
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(tag, "tag");
        Objects.requireNonNull(leaderId, "leaderId");
        description = description == null ? "" : description;
        Objects.requireNonNull(createdAt, "createdAt");
    }
}
