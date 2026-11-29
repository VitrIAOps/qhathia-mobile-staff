package com.qhathia.mobile.staff.core.domain.repository

import com.qhathia.mobile.staff.core.domain.model.FeatureFlag
import kotlinx.coroutines.flow.Flow

/**
 * The single source of feature-flag values. A value can change while the app runs (once the backend
 * serves flags), so each flag is a stream and consumers react to every new value.
 */
interface FeatureFlagRepository {
    fun observe(flag: FeatureFlag): Flow<Boolean>
}
