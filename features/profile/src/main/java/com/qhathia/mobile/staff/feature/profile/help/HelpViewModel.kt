package com.qhathia.mobile.staff.feature.profile.help

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.qhathia.mobile.staff.core.domain.model.FeatureFlag
import com.qhathia.mobile.staff.core.domain.usecase.ObserveFeatureFlagUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

/**
 * Ayuda's only dynamic input: whether Dispositivos is on. The tablet FAQs and the tablet guide are
 * listed only while it is, so the merchant is never sent to a section that is hidden.
 */
@HiltViewModel
class HelpViewModel @Inject constructor(
    observeFeatureFlag: ObserveFeatureFlagUseCase,
) : ViewModel() {

    /** Starts off: the tablet help is not listed until the flag is known to be on. */
    val devicesEnabled: StateFlow<Boolean> = observeFeatureFlag(FeatureFlag.DEVICES)
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.Eagerly,
            initialValue = false,
        )
}
