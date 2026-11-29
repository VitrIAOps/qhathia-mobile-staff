package com.qhathia.mobile.staff.core.domain.model

/**
 * A feature that can be switched on or off without a new build. [defaultEnabled] applies while no
 * other value is known; both Solicitudes and Dispositivos ship off (see `staff/feature-flags`).
 */
enum class FeatureFlag(val defaultEnabled: Boolean) {
    /** Solicitudes: the order-requests tab, the bells, order notifications and their pushes. */
    ORDER_REQUESTS(defaultEnabled = false),

    /** Dispositivos: tablet management from Mi perfil, the Tablet notifications and tablet help. */
    DEVICES(defaultEnabled = false),
}
