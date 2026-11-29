package com.qhathia.mobile.staff.core.domain.usecase

import com.qhathia.mobile.staff.core.domain.model.FeatureFlag
import com.qhathia.mobile.staff.core.domain.repository.FeatureFlagRepository
import kotlinx.coroutines.flow.first
import javax.inject.Inject

/** The current value of [FeatureFlag], for work that is not a screen (pushes, token registration). */
class IsFeatureEnabledUseCase @Inject constructor(
    private val repository: FeatureFlagRepository,
) {
    suspend operator fun invoke(flag: FeatureFlag): Boolean = repository.observe(flag).first()
}
