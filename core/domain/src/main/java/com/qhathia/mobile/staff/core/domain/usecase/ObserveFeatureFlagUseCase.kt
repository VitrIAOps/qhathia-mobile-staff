package com.qhathia.mobile.staff.core.domain.usecase

import com.qhathia.mobile.staff.core.domain.model.FeatureFlag
import com.qhathia.mobile.staff.core.domain.repository.FeatureFlagRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

/** Streams whether [FeatureFlag] is on. Screens use it to show or hide their section. */
class ObserveFeatureFlagUseCase @Inject constructor(
    private val repository: FeatureFlagRepository,
) {
    operator fun invoke(flag: FeatureFlag): Flow<Boolean> = repository.observe(flag)
}
