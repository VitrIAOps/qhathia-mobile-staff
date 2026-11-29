package com.qhathia.mobile.staff.core.testing

import com.qhathia.mobile.staff.core.domain.model.FeatureFlag
import com.qhathia.mobile.staff.core.domain.repository.FeatureFlagRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map

/**
 * Controllable [FeatureFlagRepository] for tests. Every flag starts at its default; [set] changes a
 * flag and the streams emit the new value.
 */
class FakeFeatureFlagRepository(
    initial: Map<FeatureFlag, Boolean> = emptyMap(),
) : FeatureFlagRepository {

    private val values = MutableStateFlow(
        FeatureFlag.entries.associateWith { initial[it] ?: it.defaultEnabled },
    )

    fun set(flag: FeatureFlag, enabled: Boolean) {
        values.value = values.value + (flag to enabled)
    }

    override fun observe(flag: FeatureFlag): Flow<Boolean> = values.map { it.getValue(flag) }
}
