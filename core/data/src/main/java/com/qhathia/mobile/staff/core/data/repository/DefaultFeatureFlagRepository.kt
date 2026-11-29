package com.qhathia.mobile.staff.core.data.repository

import com.qhathia.mobile.staff.core.domain.model.FeatureFlag
import com.qhathia.mobile.staff.core.domain.repository.FeatureFlagRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import javax.inject.Inject

/**
 * Serves each flag's local default until the backend provides flag values. When that source exists
 * it replaces this binding in `DataModule`, falling back to the same defaults; no consumer changes.
 */
class DefaultFeatureFlagRepository @Inject constructor() : FeatureFlagRepository {
    override fun observe(flag: FeatureFlag): Flow<Boolean> = flowOf(flag.defaultEnabled)
}
