package com.tulparmc.api;

import java.io.Serial;

/**
 * Thrown by {@link TulparApi#get(Class)} (and every {@code XxxApi.get()}) when the plugin that offers an API is not
 * installed, not enabled yet, or has the module behind the API turned off.
 */
public final class ApiUnavailableException extends IllegalStateException {

    @Serial
    private static final long serialVersionUID = 1L;

    private final transient Class<?> apiType;

    public ApiUnavailableException(Class<?> apiType) {
        super(apiType.getName() + " is not available: its Tulpar plugin is missing, disabled or has that module turned off");
        this.apiType = apiType;
    }

    /** The API that was asked for. */
    public Class<?> apiType() {
        return apiType;
    }
}
